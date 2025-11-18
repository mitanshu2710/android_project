package com.example.ship__smile

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class OrderActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.order_activity)

        // Get data from Home/CartActivity
        val username = intent.getStringExtra("username")
        val email = intent.getStringExtra("user_email")
        val coffeeName = intent.getStringExtra("coffee_name")
        val coffeeDesc = intent.getStringExtra("coffee_desc")
        val coffeeImage = intent.getIntExtra("coffee_image", -1)
        val coffeePrice = intent.getIntExtra("coffee_price", -1)
        val quantity = intent.getIntExtra("coffee_quantity", -1)

        // ✅ If no product selected → redirect to Cart and show message
        if (coffeeName == null || coffeePrice == -1 || quantity == -1) {
            Toast.makeText(this, "No product selected! Please add items first.", Toast.LENGTH_LONG).show()
            val redirectIntent = Intent(this, CartActivity::class.java).apply {
                putExtra("username", username)
                putExtra("user_email", email)
            }
            startActivity(redirectIntent)
            finish()
            return
        }

        val subtotal = coffeePrice * quantity
        val taxes = (subtotal * 0.05).toInt()
        val total = subtotal + taxes

        // Bind views
        val ivOrderCoffeeImage = findViewById<ImageView>(R.id.ivOrderCoffeeImage)
        val tvOrderCoffeeName = findViewById<TextView>(R.id.tvOrderCoffeeName)
        val tvOrderCoffeeDesc = findViewById<TextView>(R.id.tvOrderCoffeeDesc)
        val tvOrderQuantity = findViewById<TextView>(R.id.tvOrderQuantity)
        val tvOrderPrice = findViewById<TextView>(R.id.tvOrderPrice)

        val tvSubtotal = findViewById<TextView>(R.id.tvSubtotal)
        val tvTaxes = findViewById<TextView>(R.id.tvTaxes)
        val tvTotal = findViewById<TextView>(R.id.tvTotal)

        // Set values
        if (coffeeImage != -1) ivOrderCoffeeImage.setImageResource(coffeeImage)

        tvOrderCoffeeName.text = coffeeName
        tvOrderCoffeeDesc.text = coffeeDesc
        tvOrderQuantity.text = "Quantity: $quantity"
        tvOrderPrice.text = "Price: ₹ ${coffeePrice * quantity}"
        tvSubtotal.text = "₹ $subtotal"
        tvTaxes.text = "₹ $taxes"
        tvTotal.text = "₹ $total"

        // Back button action
        findViewById<ImageView>(R.id.btn_back).setOnClickListener { finish() }

        // Checkout → PaymentActivity
        findViewById<Button>(R.id.btn_checkout).setOnClickListener {
            val intent = Intent(this, PaymentActivity::class.java)
            intent.putExtra("username", username)
            intent.putExtra("user_email", email)
            intent.putExtra("subtotal", subtotal)
            intent.putExtra("taxes", taxes)
            intent.putExtra("total", total)
            startActivity(intent)
        }

        setupBottomNavigation(username, email)
    }

    private fun setupBottomNavigation(username: String?, email: String?) {

        findViewById<TextView>(R.id.nav_home).setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java).apply {
                putExtra("username", username)
                putExtra("user_email", email)
            })
            finish()
        }

        findViewById<TextView>(R.id.nav_about).setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java).apply {
                putExtra("username", username)
                putExtra("user_email", email)
            })
            finish()
        }

        findViewById<TextView>(R.id.nav_profile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java).apply {
                putExtra("username", username)
                putExtra("user_email", email)
            })
            finish()
        }

        findViewById<TextView>(R.id.nav_order).setOnClickListener {
            Toast.makeText(this, "Already on Order Page", Toast.LENGTH_SHORT).show()
        }

        findViewById<TextView>(R.id.nav_cart).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java).apply {
                putExtra("username", username)
                putExtra("user_email", email)
            })
            finish()
        }
    }
}
