package com.therishideveloper.smartbera

import android.app.Application

class SmartBeraApp : Application() {
    override fun onCreate() {
        super.onCreate()
        SettingsPrefs.applySavedSettings(this)
    }
}
