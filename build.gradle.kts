plugins {
    id("java")
    id("io.qameta.allure") version "2.12.0" // Опционально, для отчётов
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("com.codeborne:selenide:7.7.3")
    testImplementation("com.codeborne:selenide-appium:7.7.3")
    testImplementation("io.appium:java-client:9.2.3")
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
    testImplementation("org.slf4j:slf4j-simple:2.0.9")
}

tasks.test {
    useJUnitPlatform()
    testLogging {
        events("passed", "skipped", "failed")
        showStandardStreams = true
    }
}