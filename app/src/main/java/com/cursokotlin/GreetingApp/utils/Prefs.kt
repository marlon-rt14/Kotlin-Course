package com.cursokotlin.GreetingApp.utils

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

class Prefs(context: Context) {
    companion object {
        private const val PREFS_NAME = "com.cursokotlin.greetingapp"
        private const val KEY_NAME = "shared_name"
    }

    private val prefs: SharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    var name: String
        get() = prefs.getString(KEY_NAME, "") ?: ""
        set(value) = prefs.edit { putString(KEY_NAME, value) }

    fun clear() {
        prefs.edit { clear() }
    }
}