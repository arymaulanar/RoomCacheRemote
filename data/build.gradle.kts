plugins {
    id("my.android.library")
    id("my.android.hilt")
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.paopeye.data"
}

dependencies {
    implementation(project(":kit"))
    implementation(project(":domain"))
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.retrofit.core)
    implementation(libs.paging.runtime)
    api(libs.paging.common)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}
