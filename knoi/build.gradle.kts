import org.gradle.api.publish.PublishingExtension

plugins {
    id("com.android.application").version("8.13.0").apply(false)
    id("com.android.library").version("8.13.0").apply(false)
    kotlin("multiplatform").version("2.4.21-KBA-010").apply(false)
    id("com.google.devtools.ksp") version "2.3.15" apply false
    alias(libs.plugins.jetbrainsKotlinAndroid) apply false
}

tasks.register("clean", Delete::class) {
    delete(rootProject.layout.buildDirectory)
}

allprojects {
    if (project != rootProject && !project.path.contains("example")) {
        apply(from = file(rootProject.file("gradle/publishing.gradle")))
    }

    // Publish to XMind's AWS CodeArtifact. Token comes from the `codeartifactToken`
    // gradle property (or -PcodeartifactToken="$T") or the CODEARTIFACT_AUTH_TOKEN env var.
    plugins.withId("maven-publish") {
        extensions.configure<PublishingExtension> {
            repositories {
                maven {
                    name = "CodeArtifact"
                    url = uri("https://supermind-688567292074.d.codeartifact.ap-northeast-1.amazonaws.com/maven/main/")
                    credentials {
                        username = "aws"
                        password = providers.gradleProperty("codeartifactToken").orNull
                            ?: System.getenv("CODEARTIFACT_AUTH_TOKEN")
                            ?: ""
                    }
                }
            }
        }
    }
}