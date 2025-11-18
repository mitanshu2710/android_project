package com.example.ship__smile

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val logo: ImageView = findViewById(R.id.logo)
        val btnGetStarted: Button = findViewById(R.id.btn_get_started)

        // Delay 2 seconds then show logo with animation
        Handler(Looper.getMainLooper()).postDelayed({
            logo.visibility = ImageView.VISIBLE
            val animation = AnimationUtils.loadAnimation(this, R.anim.zoom_in)
            logo.startAnimation(animation)
        }, 1000)

        // Button click to move to LoginActivity
        btnGetStarted.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
    }
}
