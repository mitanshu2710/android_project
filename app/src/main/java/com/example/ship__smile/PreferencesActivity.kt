package com.example.ship__smile

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class PreferencesActivity : AppCompatActivity() {

    private lateinit var switchNotifications: Switch
    private lateinit var switchDarkMode: Switch
    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_preferences)


        val username = intent.getStringExtra("username") ?: "User"


        val tvGreeting = findViewById<TextView>(R.id.tvPrefGreeting)
        tvGreeting.text = "Hello, $username!\n\nCustomize your app preferences below."


        prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE)


        switchNotifications = findViewById(R.id.switchNotifications)



        switchNotifications.isChecked = prefs.getBoolean("notifications", true)



        switchNotifications.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean("notifications", isChecked).apply()
        }


    }
}
