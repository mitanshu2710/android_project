package com.example.ship__smile

import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class PaymentMethodsActivity : AppCompatActivity() {

    private val TAG = "PaymentMethodsActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment_methods)

        val back: ImageView = findViewById(R.id.btn_back)
        back.setOnClickListener { finish() }

        val listPayments: ListView = findViewById(R.id.listPayments)

        try {
            val db = DatabaseHelper(this)
            val payments = db.getAllPayments()

            if (payments.isEmpty()) {
                listPayments.adapter = ArrayAdapter(
                    this,
                    android.R.layout.simple_list_item_1,
                    listOf("⚠ No Payment History Found")
                )
                return
            }

            val paymentList = payments.map { m ->
                val method = m["method"] ?: "Unknown"
                val card = m["card_number"] ?: "----"


                "💳 $method\nCard: $card\nExpiry "
            }

            listPayments.adapter = ArrayAdapter(
                this,
                android.R.layout.simple_list_item_1,
                paymentList
            )

        } catch (ex: Exception) {
            Log.e(TAG, "Error loading payments", ex)
            Toast.makeText(this, "Failed: ${ex.message}", Toast.LENGTH_LONG).show()
        }
    }
}
