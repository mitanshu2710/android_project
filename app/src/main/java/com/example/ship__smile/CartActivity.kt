package com.example.ship__smile

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CartActivity : AppCompatActivity() {
    private var quantity = 1
    private var coffeePrice = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.cart)

        // Get username and email from intent
        val username = intent.getStringExtra("username") ?: "User"
        val email = intent.getStringExtra("user_email") ?: "No Email"
        val coffeeName = intent.getStringExtra("coffee_name") ?: "Coffee"
        val coffeeDesc = intent.getStringExtra("coffee_desc") ?: ""
        coffeePrice = intent.getIntExtra("coffee_price", 0)
        val coffeeImage = intent.getIntExtra("coffee_image", R.drawable.about_image)

        val tvCoffeeName = findViewById<TextView>(R.id.tvCoffeeName)
        val tvCoffeePrice = findViewById<TextView>(R.id.tvCoffeePrice)
        val tvCoffeeQty = findViewById<TextView>(R.id.tvCoffeeQty)
        val ivCoffeeImage = findViewById<ImageView>(R.id.ivCoffeeImage)
        val tvQuantity = findViewById<TextView>(R.id.tvQuantity)
        val btnIncrease = findViewById<ImageView>(R.id.btnIncrease)
        val btnDecrease = findViewById<ImageView>(R.id.btnDecrease)
        val btnProcessOrder = findViewById<Button>(R.id.btn_process_order)

        tvCoffeeName.text = coffeeName
        tvCoffeeQty.text = coffeeDesc
        tvCoffeePrice.text = "₹ ${coffeePrice * quantity}"
        ivCoffeeImage.setImageResource(coffeeImage)
        tvQuantity.text = quantity.toString()

        // Increase quantity
        btnIncrease.setOnClickListener {
            if (quantity < 10) {
                quantity++
                tvQuantity.text = quantity.toString()
                tvCoffeePrice.text = "₹ ${coffeePrice * quantity}"
            } else {
                Toast.makeText(this, "Maximum 10 items allowed", Toast.LENGTH_SHORT).show()
            }
        }

        // Decrease quantity
        btnDecrease.setOnClickListener {
            if (quantity > 1) {
                quantity--
                tvQuantity.text = quantity.toString()
                tvCoffeePrice.text = "₹ ${coffeePrice * quantity}"
            } else {
                Toast.makeText(this, "Minimum 1 item required", Toast.LENGTH_SHORT).show()
            }
        }

        // Process to Order → Redirect to OrderActivity
        btnProcessOrder.setOnClickListener {
            if (coffeePrice == 0) {

                Toast.makeText(this, "Please select a coffee first! At Home", Toast.LENGTH_SHORT).show()
            } else {
                // ✅ Proceed with order
                val subtotal = coffeePrice * quantity
                val taxes = (subtotal * 0.18).toInt()
                val total = subtotal + taxes

                val intent = Intent(this, OrderActivity::class.java)
                intent.putExtra("username", username)
                intent.putExtra("user_email", email)
                intent.putExtra("coffee_name", coffeeName)
                intent.putExtra("coffee_desc", coffeeDesc)
                intent.putExtra("coffee_price", coffeePrice)
                intent.putExtra("coffee_image", coffeeImage)
                intent.putExtra("coffee_quantity", quantity)
                intent.putExtra("subtotal", subtotal)
                intent.putExtra("taxes", taxes)
                intent.putExtra("total", total)
                startActivity(intent)
            }
        }

        // Back arrow
        val btnBack = findViewById<ImageView>(R.id.btn_back)
        btnBack.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            intent.putExtra("username", username)
            intent.putExtra("user_email", email)
            startActivity(intent)
            finish()
        }

        // Bottom navigation
        val bottomNav = findViewById<LinearLayout>(R.id.bottom_nav)
        val navHome = bottomNav.getChildAt(0) as TextView
        val navAbout = bottomNav.getChildAt(1) as TextView
        val navProfile = bottomNav.getChildAt(2) as TextView
        val navCart = bottomNav.getChildAt(4) as TextView

        navHome.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            intent.putExtra("username", username)
            intent.putExtra("user_email", email)
            startActivity(intent)
            finish()
        }

        navAbout.setOnClickListener {
            val intent = Intent(this, AboutActivity::class.java)
            intent.putExtra("username", username)
            intent.putExtra("user_email", email)
            startActivity(intent)
            finish()
        }

        navProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("username", username)
            intent.putExtra("user_email", email)
            startActivity(intent)
            finish()
        }

        navCart.setOnClickListener {
            Toast.makeText(this, "Already in Cart", Toast.LENGTH_SHORT).show()
        }
    }
}
