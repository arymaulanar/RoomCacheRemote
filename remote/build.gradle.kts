plugins {
    id("my.android.library")
    id("my.android.hilt")
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.paopeye.remote"
}

dependencies {
    implementation(project(":data"))
    implementation(project(":kit"))
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.retrofit.core)
    implementation(libs.retrofit.gson)
    implementation(libs.okhttp)
    implementation(libs.okhttp.logging)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}
