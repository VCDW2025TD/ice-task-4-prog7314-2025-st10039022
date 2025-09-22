// Top-level build.gradle.kts
plugins {
    kotlin("jvm") version "1.9.10" apply false
    id("com.android.application") version "8.3.0" apply false
}

buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        classpath("com.google.gms:google-services:4.3.15")
    }
}

allprojects {
    repositories {
        google()
        mavenCentral()
    }
}
