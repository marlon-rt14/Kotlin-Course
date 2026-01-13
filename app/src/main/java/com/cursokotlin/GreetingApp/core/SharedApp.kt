package com.cursokotlin.GreetingApp.core

import android.app.Application
import com.cursokotlin.GreetingApp.utils.Prefs

class SharedApp: Application() {
    companion object {
        lateinit var prefs: Prefs
            private set
    }

    override fun onCreate() {
        super.onCreate()
        prefs = Prefs(applicationContext)
    }
}