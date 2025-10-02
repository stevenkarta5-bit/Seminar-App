package com.example.seminarapp.utils

import android.content.Context
import android.content.SharedPreferences

class PrefHelper(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)

    fun saveProfile(name: String, email: String, remember: Boolean) {
        prefs.edit()
            .putString("NAME", name)
            .putString("EMAIL", email)
            .putBoolean("REMEMBER_ME", remember)
            .apply()
    }

    fun getName(): String? = prefs.getString("NAME", "")
    fun getEmail(): String? = prefs.getString("EMAIL", "")
    fun getRemember(): Boolean = prefs.getBoolean("REMEMBER_ME", false)
}
