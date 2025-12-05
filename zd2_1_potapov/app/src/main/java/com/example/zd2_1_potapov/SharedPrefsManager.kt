package com.example.zd2_1_potapov

import android.content.Context
import com.google.gson.Gson

class SharedPrefsManager(private val context: Context) {
    private val prefs = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)

    fun saveUser(user: User) {
        val json = Gson().toJson(user)
        prefs.edit().putString("user", json).apply()
    }

    fun getUser(): User? {
        val json = prefs.getString("user", null) ?: return null
        return Gson().fromJson(json, User::class.java)
    }

    fun isUserLoggedIn(): Boolean = prefs.contains("user")

    fun clearUser() {
        prefs.edit().clear().apply()
    }
}