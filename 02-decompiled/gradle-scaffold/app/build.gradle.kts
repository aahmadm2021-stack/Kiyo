            plugins {
                id("com.android.application")
                id("org.jetbrains.kotlin.android")
                id("org.jetbrains.kotlin.plugin.compose")
}

            android {
                namespace = "com.kiyo.mobile"
                compileSdk = 35

                defaultConfig {
                    applicationId = "com.kiyo.mobile"
                    minSdk = 24
                    targetSdk = 35
                    versionCode = 1020801
                    versionName = "1.2.8.1"
                    multiDexEnabled = true
                }

                buildFeatures {
                    viewBinding = true
                    dataBinding = true
                    compose = true
                }

                packaging {
                    resources {
                        excludes += listOf("/META-INF/{AL2.0,LGPL2.1}")
                    }
                }

                sourceSets {
                    getByName("main") {
                        jniLibs.srcDirs("src/main/jniLibs")
                    }
                }

                compileOptions {
                    sourceCompatibility = JavaVersion.VERSION_17
                    targetCompatibility = JavaVersion.VERSION_17
                }
                kotlinOptions {
                    jvmTarget = "17"
                }
            }

            dependencies {
                implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.1")
    implementation("com.google.android.material:material:1.6.1")
    implementation(platform("androidx.compose:compose-bom:2024.12.01"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.constraintlayout:constraintlayout:2.2.0-alpha13")
    implementation("androidx.recyclerview:recyclerview:1.4.0")
    implementation("androidx.viewpager2:viewpager2:1.1.0-beta02")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.9.4")
    implementation("androidx.room:room-runtime:2.7.0")
    implementation("androidx.work:work-runtime-ktx:2.11.2")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.google.code.gson:gson:2.11.0")
    implementation("com.airbnb.android:lottie:6.6.0")
    implementation("com.tencent:mmkv:1.3.9")
    implementation(platform("com.google.firebase:firebase-bom:33.7.0"))
    implementation("com.google.firebase:firebase-analytics")
    implementation("androidx.multidex:multidex:2.0.1")
            }

            tasks.register("unpackFullResourcesIfPresent") {
                val archive = file("src/main/full-resources-archive.zip")
                if (archive.exists()) {
                    doLast {
                        copy {
                            from(zipTree(archive))
                            into(file("src/main"))
                        }
                    }
                }
            }
            tasks.named("preBuild") { dependsOn("unpackFullResourcesIfPresent") }
