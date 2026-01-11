plugins {
    kotlin("jvm")
    application
}

group = "org.example"
version = "1.0"

repositories {
    mavenCentral()
}

dependencies {
    implementation(kotlin("stdlib"))
    implementation("org.xerial:sqlite-jdbc:3.45.1.0")
}

kotlin {
    jvmToolchain(21)
}

application {
    mainClass.set("org.example.habittracker.AppKt")
}
