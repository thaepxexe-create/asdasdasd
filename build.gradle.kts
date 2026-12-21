buildscript {
    val agp_version by extra("8.7.3")
    val agp_version1 by extra("8.9.0")
    val agp_version2 by extra("8.9.0")
    val agp_version3 by extra("9.5.3")
}
plugins {
    id("com.android.application") version "9.5.3" apply false
    id("org.jetbrains.kotlin.android") version "2.0.21" apply false
}
