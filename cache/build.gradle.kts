plugins {
    id("my.android.library")
    id("my.android.hilt")
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.paopeye.cache"

    defaultConfig {
//        //noinspection WrongGradleMethod
//        ksp {
//            arg("room.schemaLocation", "$projectDir/schemas")
//        }
    }

//    sourceSets.getByName("test") {
//        assets.srcDir(files("$projectDir/schemas"))
//    }
}

dependencies {
    implementation(project(":data"))
    implementation(project(":kit"))
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.room.ktx)
    implementation(libs.room.paging)
    implementation(libs.room.runtime)
    ksp(libs.room.compiler)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}
