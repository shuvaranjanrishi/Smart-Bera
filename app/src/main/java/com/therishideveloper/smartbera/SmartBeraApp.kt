package com.therishideveloper.smartbera

import android.app.Application
import android.content.Context

class SmartBeraApp : Application() {
    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(SettingsPrefs.wrapContext(base))
    }

    override fun onCreate() {
        super.onCreate()
        SettingsPrefs.applyTheme(SettingsPrefs.isDarkMode(this))
    }
}
