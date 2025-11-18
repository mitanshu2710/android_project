package com.example.ship__smile

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.payment_activity)

        // Get data from OrderActivity
        val username = intent.getStringExtra("username")
        val email = intent.getStringExtra("user_email")
        val subtotal = intent.getIntExtra("subtotal", 0)
        val taxes = intent.getIntExtra("taxes", 0)
        val total = intent.getIntExtra("total", 0)

        // Bind views
        val tvSubtotal = findViewById<TextView>(R.id.tvSubtotal)
        val tvTaxes = findViewById<TextView>(R.id.tvTaxes)
        val tvTotal = findViewById<TextView>(R.id.tvTotal)
        val btnPay = findViewById<Button>(R.id.btn_pay)
        val btnBack = findViewById<ImageView>(R.id.btn_back)
        val radioGroup = findViewById<RadioGroup>(R.id.radiobutton)

        // Set data
        tvSubtotal.text = "₹ $subtotal"
        tvTaxes.text = "₹ $taxes"
        tvTotal.text = "₹ $total"
        btnPay.text = "Pay ₹ $total"

        // Back button
        btnBack.setOnClickListener { finish() }

        // Pay button logic
        btnPay.setOnClickListener {
            val selectedId = radioGroup.checkedRadioButtonId
            if (selectedId == -1) {
                Toast.makeText(this, "Please select a payment method", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedMethod = findViewById<RadioButton>(selectedId).text.toString()

            when (selectedMethod) {
                "Credit Card", "Paypal" -> {
                    // Go to confirm payment screen
                    val intent = Intent(this, confromPaymentActivity::class.java)
                    intent.putExtra("username", username)
                    intent.putExtra("user_email", email)
                    intent.putExtra("subtotal", subtotal)
                    intent.putExtra("taxes", taxes)
                    intent.putExtra("total", total)
                    intent.putExtra("payment_method", selectedMethod)
                    startActivity(intent)
                    finish()
                }
                "Cash" -> {
                    // Go directly to complete screen
                    val orderNumber = "#${(100000..999999).random()}"
                    val deliveryTime = listOf("30 min", "40 min", "45 min", "50 min", "1 hour").random()

                    val intent = Intent(this, completeActivity::class.java)
                    intent.putExtra("ORDER_NO", orderNumber)
                    intent.putExtra("TOTAL_AMOUNT", "₹$total")
                    intent.putExtra("DELIVERY_TIME", deliveryTime)
                    startActivity(intent)
                    finish()
                }
                else -> {
                    Toast.makeText(this, "Invalid payment method", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
