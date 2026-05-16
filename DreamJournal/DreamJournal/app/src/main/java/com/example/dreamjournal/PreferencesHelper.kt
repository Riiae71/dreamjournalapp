package com.example.dreamjournal

import android.content.Context

class PreferencesHelper(context: Context) {

    private val prefs = context.getSharedPreferences("DreamJournalPrefs", Context.MODE_PRIVATE)

    companion object {
        const val KEY_USERNAME   = "username"
        const val KEY_DARK_MODE  = "dark_mode"
        const val KEY_NOTIF_TIME = "notif_time"
        const val KEY_FIRST_OPEN = "first_open"
    }

    fun saveUsername(name: String) {
        prefs.edit().putString(KEY_USERNAME, name).apply()
    }

    fun getUsername(): String {
        return prefs.getString(KEY_USERNAME, "Dreamer") ?: "Dreamer"
    }

    fun saveDarkMode(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_DARK_MODE, enabled).apply()
    }

    fun isDarkMode(): Boolean {
        return prefs.getBoolean(KEY_DARK_MODE, true)
    }

    fun saveNotifTime(time: String) {
        prefs.edit().putString(KEY_NOTIF_TIME, time).apply()
    }

    fun getNotifTime(): String {
        return prefs.getString(KEY_NOTIF_TIME, "Morning") ?: "Morning"
    }

    fun isFirstOpen(): Boolean {
        return prefs.getBoolean(KEY_FIRST_OPEN, true)
    }

    fun setFirstOpenDone() {
        prefs.edit().putBoolean(KEY_FIRST_OPEN, false).apply()
    }
}