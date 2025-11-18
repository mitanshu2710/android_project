package com.example.ship__smile

import android.content.ContentValues.TAG
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class completeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.final_complete_payment)

        val db = DatabaseHelper(this)

        val orderNumber = intent.getStringExtra("ORDER_NO") ?: "ORD-${System.currentTimeMillis()}"
        val totalAmount = intent.getStringExtra("TOTAL_AMOUNT") ?: "0"
        val deliveryTime = intent.getStringExtra("DELIVERY_TIME") ?: "30 mins"

        val tvOrderNo: TextView = findViewById(R.id.tvOrderNo)
        val tvTotal: TextView = findViewById(R.id.tvTotalAmount)
        val tvDelivery: TextView = findViewById(R.id.tvDeliveryTime)
        val btnHome: Button = findViewById(R.id.btnHome)
        val backBtn: ImageView = findViewById(R.id.btn_back)
        val completeImage: ImageView = findViewById(R.id.completeImageView)

        tvOrderNo.text = orderNumber
        tvTotal.text = totalAmount
        tvDelivery.text = deliveryTime


        db.insertOrder(orderNumber, totalAmount, deliveryTime)


        val animation = AnimationUtils.loadAnimation(this, R.anim.check_animation)
        completeImage.startAnimation(animation)

        backBtn.setOnClickListener {
            val username = intent.getStringExtra("username")
            val email = intent.getStringExtra("user_email")

            val intent = Intent(this, HomeActivity::class.java)
            intent.putExtra("username", username)
            intent.putExtra("user_email", email)
            Log.d(TAG, "on back button clicked Username: $username")
            Log.d(TAG, "on back button clicked Email: $email")
            startActivity(intent)
            finish()
        }


        btnHome.setOnClickListener {
            val username = intent.getStringExtra("username")
            val email = intent.getStringExtra("user_email")

            val intent = Intent(this, HomeActivity::class.java)
            intent.putExtra("username", username)
            intent.putExtra("user_email", email)

            Log.d(TAG, "on button clicked Username: $username")
            Log.d(TAG, "on button clicked Email: $email")

            startActivity(intent)
            finish()
        }

    }
}
