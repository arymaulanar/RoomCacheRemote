plugins {
    id("my.jvm.library")
    id("my.android.hilt")
}

dependencies {
    implementation(project(":kit"))
    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.paging.common)
    testImplementation(libs.junit)
}
