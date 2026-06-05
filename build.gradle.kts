plugins {
    java
    id("fabric-loom") version "1.9.2"
}

val minecraftGameVersion = "1.21"
val yarnMappingsVersion = "1.21+build.9"
val fabricApiVersion = "0.99.5+1.21"

group = "com.voltclient"
version = "1.0.0"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
    withSourcesJar()
    withJavadocJar()
}

repositories {
    mavenCentral()
    maven("https://maven.fabricmc.net/")
}

dependencies {
    minecraft("com.mojang:minecraft:$minecraftGameVersion")
    mappings("net.fabricmc:yarn:$yarnMappingsVersion:v2")
    modImplementation("net.fabricmc.fabric-api:fabric-api:$fabricApiVersion")
    modImplementation("net.fabricmc:sponge-mixin:0.12.5+mixin.0.8.5")
}

loom {
    runs {
        named("client") {
            client()
            runDir("run")
            property("fabric.log.level", "info")
        }
    }
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
    options.release.set(21)
}

tasks.processResources {
    inputs.property("version", version)
    filesMatching("fabric.mod.json") {
        expand("version" to version)
    }
}
