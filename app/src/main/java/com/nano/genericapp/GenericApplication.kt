package com.nano.genericapp

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
    An Android app requires multiple libraries (or dependencies) to function.
    Managing these libraries and using them in the code can at times be a hassle.
    We therefor use a dependency injection framework called Hilt which makes our life a lot easier.
    Hilt requires this Application class for it to work.
 */

@HiltAndroidApp
class GenericApplication: Application() {

    override fun onCreate() {
        super.onCreate()
        println("STARTING APP")
    }
}