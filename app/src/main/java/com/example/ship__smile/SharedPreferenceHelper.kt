package com.example.ship__smile
import android.content.Context
import android.content.SharedPreferences

class SharedPreferenceHelper(context: Context) {

    private val PREF_NAME = "UserSession"
    private val KEY_USER_LOGGED_IN = "isLoggedIn"
    private val KEY_USER_NAME = "username"
    private val KEY_USER_EMAIL = "user_email"

    private val pref: SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    private val editor: SharedPreferences.Editor = pref.edit()

    // ===== Save Login Data =====
    fun saveUserSession(username: String, email: String) {
        editor.putBoolean(KEY_USER_LOGGED_IN, true)
        editor.putString(KEY_USER_NAME, username)
        editor.putString(KEY_USER_EMAIL, email)
        editor.apply()
    }

    // ===== Get User Data =====
    fun getUserName(): String? = pref.getString(KEY_USER_NAME, null)
    fun getUserEmail(): String? = pref.getString(KEY_USER_EMAIL, null)

    // ===== Check Login =====
    fun isLoggedIn(): Boolean = pref.getBoolean(KEY_USER_LOGGED_IN, false)

    // ===== Logout (Clear Session) =====
    fun logoutUser() {
        editor.clear()
        editor.apply()
    }
}
