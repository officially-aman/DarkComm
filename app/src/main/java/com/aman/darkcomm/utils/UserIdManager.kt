package com.aman.darkcomm.utils

import android.content.Context
import java.util.UUID

object UserIdManager {
    private const val PREFS_NAME = "darkcomm_prefs"
    private const val KEY_USER_ID = "unique_user_id"

    fun getOrCreateUserId(context: Context): String {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_USER_ID, null) ?: run {
            val newId = UUID.randomUUID().toString()
            prefs.edit().putString(KEY_USER_ID, newId).apply()
            newId
        }
    }
}
