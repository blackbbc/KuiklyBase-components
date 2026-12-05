pluginManagement {
    repositories {
        val codeartifactToken: String? = providers.gradleProperty("codeartifactToken").orNull
            ?: System.getenv("CODEARTIFACT_AUTH_TOKEN")
        if (!codeartifactToken.isNullOrBlank()) {
            maven("https://supermind-688567292074.d.codeartifact.ap-northeast-1.amazonaws.com/maven/main/") {
                credentials {
                    username = "aws"
                    password = codeartifactToken
                }
            }
        }
        maven("https://mirrors.tencent.com/nexus/repository/maven-tencent/")
        maven("https://mirrors.tencent.com/nexus/repository/maven-public/")
        google()
        gradlePluginPortal()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositories {
        val codeartifactToken: String? = providers.gradleProperty("codeartifactToken").orNull
            ?: System.getenv("CODEARTIFACT_AUTH_TOKEN")
        if (!codeartifactToken.isNullOrBlank()) {
            maven("https://supermind-688567292074.d.codeartifact.ap-northeast-1.amazonaws.com/maven/main/") {
                credentials {
                    username = "aws"
                    password = codeartifactToken
                }
            }
        }
        maven("https://mirrors.tencent.com/nexus/repository/maven-tencent/")
        maven("https://mirrors.tencent.com/nexus/repository/maven-public/")
        google()
        mavenCentral()
    }
}

rootProject.name = "knoi"
include(":knoi-annotation")
include(":knoi")
include(":knoi-processor")
include(":knoi-gradle-plugin")
// Example modules kept out of default library build
// include(":example:sample")
// include(":example:sample-api")
// include(":example:lib1")
// include(":example:lib2")
// include(":example:empty")
// include(":example:knoiapp")
