package com.example.ngangkringlow.utils

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {

    private val pref: SharedPreferences =
        context.getSharedPreferences("session_pref", Context.MODE_PRIVATE)

    fun saveLogin(username: String, role: String) {
        pref.edit()
            .putBoolean("is_login", true)
            .putString("username", username)
            .putString("role", role)
            .apply()
    }

    fun isLogin(): Boolean = pref.getBoolean("is_login", false)

    fun getRole(): String? = pref.getString("role", null)

    fun logout() {
        pref.edit().clear().apply()
    }
}
