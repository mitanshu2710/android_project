package com.example.ship__smile

import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class OrderHistoryActivity : AppCompatActivity() {

    private val TAG = "OrderHistoryActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Use the XML filename you have: order_history.xml
        setContentView(R.layout.activity_order_history)

        // Safe findViewById usage (guard if view missing)
        val back: ImageView? = findViewById(R.id.btn_back)
        back?.setOnClickListener { finish() }

        val listOrders: ListView? = findViewById(R.id.listOrders)
        if (listOrders == null) {
            Log.e(TAG, "listOrders ListView not found in layout (id: listOrders).")
            Toast.makeText(this, "UI error: orders list missing", Toast.LENGTH_LONG).show()
            return
        }

        try {
            val db = DatabaseHelper(this)
            // Should return List<Map<String,String>> or empty list
            val orders = db.getAllOrders()

            val orderList = if (orders.isEmpty()) {
                listOf("No orders yet.")
            } else {
                orders.map { m ->
                    val no = m["order_number"] ?: "N/A"
                    val amt = m["total_amount"] ?: "0"
                    val dt = m["delivery_time"] ?: "-"
                    "Order: $no\nAmount: $amt\nDelivery: $dt"
                }
            }

            listOrders.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, orderList)
        } catch (ex: Exception) {
            Log.e(TAG, "Error loading orders", ex)
            Toast.makeText(this, "Failed to load orders: ${ex.message}", Toast.LENGTH_LONG).show()
        }
    }
}
