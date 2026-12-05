import org.jetbrains.kotlin.gradle.dsl.JvmTarget

val kspVersion: String by project
plugins {
    kotlin("multiplatform")
}

java {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
}

kotlin {
    jvm {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_1_8)
        }
    }
    sourceSets {

        commonMain.dependencies {
            api(project(":knoi-annotation"))
        }
        val jvmMain by getting {
            dependencies {
                implementation("com.squareup:kotlinpoet-ksp:1.16.0")
                implementation("com.google.devtools.ksp:symbol-processing-api:$kspVersion")
            }
            kotlin.srcDir("src/main/kotlin")
            resources.srcDirs("src/main/resources", layout.buildDirectory.dir("version"))
        }

    }

}

tasks.withType<Jar>().configureEach {
    manifest {
        attributes(
            "Implementation-Title" to "knoi-processor",
            "Implementation-Version" to project.version,
        )
    }
}