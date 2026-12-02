/*
 * Copyright 2026 Proify, Tomakino
 * Licensed under the Apache License, Version 2.0
 * http://www.apache.org/licenses/LICENSE-2.0
 */

plugins {
    id("lyricon.android.application")
    id("lyricon.yukihook")
}

android {
    namespace = "io.github.proify.lyricon.cmprovider"

    defaultConfig {
        applicationId = "com.naivety.lyricon.cmprovider"
        minSdk = 28
        versionCode = 11
        versionName = "1.20.1"
    }
}

dependencies {
    implementation(project(":common:base:dexkit"))
    implementation(project(":common:base:extensions-kt"))
    implementation(project(":common:codec:lrckit"))
    implementation(project(":common:codec:yrckit"))
    implementation(libs.dexkit)
}
