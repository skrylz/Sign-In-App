buildscript {
    dependencies {
        classpath(libs.hiltGradlePlugin)
        classpath(libs.kotlinGradlePlugin)
        classpath(libs.androidJunit5Plugin)
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlinJvm) apply false
    alias(libs.plugins.hilt) apply false
    alias(libs.plugins.ksp) apply false
}

