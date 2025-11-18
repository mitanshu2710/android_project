package com.example.ship__smile

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AboutActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.about)

        // Get username & email from intent
        val username = intent.getStringExtra("username") ?: "User"
        val email = intent.getStringExtra("user_email") ?: "No Email"

        // Back button
        findViewById<ImageView>(R.id.btn_back).setOnClickListener {
            finish()
        }


        val bottomNav = findViewById<LinearLayout>(R.id.bottom_nav)

        // Home
        findViewById<TextView>(R.id.nav_home).setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            intent.putExtra("username", username)
            intent.putExtra("user_email", email)
            startActivity(intent)
            finish()
        }

        // Profile
        findViewById<TextView>(R.id.nav_profile).setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("username", username)
            intent.putExtra("user_email", email)
            startActivity(intent)
            finish()
        }

        // Cart
        findViewById<TextView>(R.id.nav_cart).setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            intent.putExtra("username", username)
            intent.putExtra("user_email", email)
            startActivity(intent)
            finish()
        }
    }
}
