package com.example.fitpro

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class InstaMedsApplication : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}

