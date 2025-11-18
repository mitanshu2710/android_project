package com.example.ship__smile

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {
    private lateinit var sharedPref: SharedPreferenceHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile)

        sharedPref = SharedPreferenceHelper(this)

        val userName = sharedPref.getUserName() ?: "User"
        val userEmail = sharedPref.getUserEmail() ?: "No Email"

        findViewById<TextView>(R.id.profile_name).text = userName
        findViewById<TextView>(R.id.profile_email).text = userEmail

        findViewById<ImageView>(R.id.btn_back).setOnClickListener {
            finish()
        }

        findViewById<LinearLayout>(R.id.logout_layout).setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            sharedPref.logoutUser()
            startActivity(intent)
            finish()
        }

        findViewById<LinearLayout>(R.id.app_pref_layout).setOnClickListener {
            val intent = Intent(this, PreferencesActivity::class.java)

            startActivity(intent)
        }

        // ✅ FIX 1 — Correct navigation with data
        findViewById<LinearLayout>(R.id.order_history_layout).setOnClickListener {
            val intent = Intent(this, OrderHistoryActivity::class.java)

            startActivity(intent)
        }

        // ✅ FIX 2 — Correct payment method navigation
        findViewById<LinearLayout>(R.id.payment_methods_layout).setOnClickListener {
            val intent = Intent(this, PaymentMethodsActivity::class.java)
            startActivity(intent)
        }

        // ✅ Bottom Navigation
        findViewById<TextView>(R.id.nav_home).setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish()
        }

        findViewById<TextView>(R.id.nav_about).setOnClickListener {
            val intent = Intent(this, AboutActivity::class.java)
            startActivity(intent)
            finish()
        }

        findViewById<TextView>(R.id.nav_profile).setOnClickListener {
            // Already in ProfileActivity, do nothing or reload
        }

        findViewById<TextView>(R.id.nav_cart).setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
