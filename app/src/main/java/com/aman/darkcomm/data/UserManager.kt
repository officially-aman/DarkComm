package com.aman.darkcomm.data

import android.content.Context
import android.content.SharedPreferences
import com.aman.darkcomm.data.models.User
import java.util.UUID

object UserManager {
    private const val PREF_NAME = "darkcomm_prefs"
    private const val KEY_USER_ID = "user_id"
    private const val KEY_USERNAME = "username"

    fun getUser(context: Context): User {
        val prefs: SharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val userId = prefs.getString(KEY_USER_ID, null) ?: UUID.randomUUID().toString()
        val username = prefs.getString(KEY_USERNAME, "User_${userId.takeLast(5)}") ?: "Anonymous"

        if (prefs.getString(KEY_USER_ID, null) == null) {
            prefs.edit().putString(KEY_USER_ID, userId).apply()
        }
        return User(userId, username)
    }

    fun setUsername(context: Context, username: String) {
        val prefs: SharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_USERNAME, username).apply()
    }
}
