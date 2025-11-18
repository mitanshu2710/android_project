package com.example.ship__smile

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var sharedPref: SharedPreferenceHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        dbHelper = DatabaseHelper(this)
        sharedPref = SharedPreferenceHelper(this)

        // ✅ Auto Login Check
        if (sharedPref.isLoggedIn()) {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
            return
        }

        val etEmail = findViewById<EditText>(R.id.et_email)
        val etPassword = findViewById<EditText>(R.id.et_password)
        val btnLogin = findViewById<Button>(R.id.btn_login1)
        val tvSignUp = findViewById<TextView>(R.id.tv_sign_up1)
        val tvForgotPassword = findViewById<TextView>(R.id.tv_forgot_password)

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            // ✅ Use correct method from DatabaseHelper
            if (dbHelper.checkUser(email, password)) {
                val userName = dbHelper.getUserName(email) // fetch logged in user's name
                // ✅ Save login data to shared preference
                sharedPref.saveUserSession(userName ?: "User", email)
                Toast.makeText(this, "Login Successful ✅", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, HomeActivity::class.java)
                intent.putExtra("username", userName)
                intent.putExtra("user_email", email)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Invalid email or password ❌", Toast.LENGTH_SHORT).show()
            }
        }

        tvSignUp.setOnClickListener {
            startActivity(Intent(this, SignUpActivity::class.java))
        }

        tvForgotPassword.setOnClickListener {
            val email = etEmail.text.toString().trim()
            if (email.isEmpty()) {
                Toast.makeText(this, "Please enter your email first", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, ResetPasswordActivity::class.java)
                intent.putExtra("email", email)
                startActivity(intent)
            }
        }
    }
}
