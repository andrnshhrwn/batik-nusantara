package com.pab.batik_nusantara.auth

import android.content.Context
import com.pab.batik_nusantara.data.models.UserEntity

class SessionManager(context: Context) {
    private val prefs = context.getSharedPreferences("user_session", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_ID = "user_id"
        private const val KEY_NAME = "user_name"
        private const val KEY_EMAIL = "user_email"
        private const val KEY_IMAGE = "user_image"
        private const val IS_LOGGED_IN = "is_logged_in"
    }

    fun saveSession(user: UserEntity) {
        val editor = prefs.edit()
        editor.putInt(KEY_ID, user.id)
        editor.putString(KEY_NAME, user.fullname)
        editor.putString(KEY_EMAIL, user.email)
        editor.putString(KEY_IMAGE, user.imagePath)
        editor.putBoolean(IS_LOGGED_IN, true)
        editor.apply()
    }

    fun updateUser(user: UserEntity) {
        val editor = prefs.edit()
        editor.putString(KEY_NAME, user.fullname)
        editor.putString(KEY_EMAIL, user.email)
        if (user.imagePath != null) {
            editor.putString(KEY_IMAGE, user.imagePath)
        }
        editor.apply()
    }

    fun getUserId(): Int = prefs.getInt(KEY_ID, -1)

    fun isLoggedIn(): Boolean = prefs.getBoolean(IS_LOGGED_IN, false)

    fun getUserName(): String? = prefs.getString(KEY_NAME, "")

    fun getUserEmail(): String? = prefs.getString(KEY_EMAIL, "")

    fun getProfileImage(): String? = prefs.getString(KEY_IMAGE, null)

    fun logout() {
        prefs.edit().clear().apply()
    }
}