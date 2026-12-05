
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

val kspVersion: String by project

plugins {
    kotlin("jvm")
    `java-gradle-plugin`
}

val versionDir = layout.buildDirectory.dir("version")

sourceSets {
    main {
        resources {
            srcDir(versionDir)
        }
    }
}

dependencies {
    //implementation(kotlin("stdlib"))
    compileOnly("org.jetbrains.kotlin:kotlin-gradle-plugin:2.4.21-KBA-010")
    compileOnly("com.google.devtools.ksp:com.google.devtools.ksp.gradle.plugin:$kspVersion")
    implementation(gradleApi())
}

java {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_11)
    }
}

gradlePlugin {
    plugins {
        create(property("ID").toString()) {
            id = property("ID").toString()
            implementationClass = property("IMPLEMENTATION_CLASS").toString()
            version = project.version
            description = property("DESCRIPTION").toString()
            displayName = property("DISPLAY_NAME").toString()
        }
    }
}

// 生成 version.txt，用于注入版本
val genVersionFile = tasks.register("genVersionFile") {
    val outputFile = versionDir.map { it.file("version.txt") }
    val versionStr = project.version.toString()
    inputs.property("version", versionStr)
    outputs.file(outputFile)
    doLast {
        val file = outputFile.get().asFile
        file.parentFile.mkdirs()
        file.writeText(versionStr)
    }
}

tasks.named("processResources") {
    dependsOn(genVersionFile)
}