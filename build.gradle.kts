plugins {
    kotlin("jvm") version "2.1.0"
}

group = "team.kdhkgb"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation("org.springframework:spring-core:6.2.10")
    implementation("org.springframework.boot:spring-boot-autoconfigure:3.5.5")
}

tasks.test {
    useJUnitPlatform()
}

java {
    withSourcesJar()
}

kotlin {
    jvmToolchain(21)
}