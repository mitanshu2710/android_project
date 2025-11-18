package com.example.ship__smile

import android.content.ContentValues.TAG
import android.content.Intent
import android.nfc.Tag
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.chip.Chip
import kotlin.math.log

class HomeActivity : AppCompatActivity() {

    private lateinit var cappuccinoCard: CardView
    private lateinit var latteCard: CardView
    private lateinit var americanoCard: CardView
    private lateinit var espressoCard: CardView

    private lateinit var chipCappuccino: Chip
    private lateinit var chipLatte: Chip
    private lateinit var chipAmericano: Chip
    private lateinit var chipEspresso: Chip

    private lateinit var searchBar: EditText
    private lateinit var navCart: TextView

    private var selectedCategory: String? = null
    private var lastSelectedCoffee: Coffee? = null

    data class Coffee(val name: String, val desc: String, val price: Int, val image: Int)
    private lateinit var sharedPref: SharedPreferenceHelper
    private lateinit var userName: String
    private lateinit var userEmail: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.home)

        sharedPref = SharedPreferenceHelper(this)

        // ✅ Fetching user data from SharedPreferences
        userName = sharedPref.getUserName() ?: "User"
        userEmail = sharedPref.getUserEmail() ?: "No Email"


        Log.d(TAG, "on button Username: $userName")
        Log.d(TAG, "on button Email: $userEmail")

        findViewById<TextView>(R.id.tvGreeting).text = "Hey $userName,"


        // Bottom nav click listeners
        findViewById<TextView>(R.id.nav_about).setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }

        findViewById<TextView>(R.id.profile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        findViewById<TextView>(R.id.nav_order).setOnClickListener {
            startActivity(Intent(this, OrderActivity::class.java))
        }

        findViewById<ImageView>(R.id.profile_icon).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        // Coffee cards
        cappuccinoCard = findViewById(R.id.cappuccino_card)
        latteCard = findViewById(R.id.latte_card)
        americanoCard = findViewById(R.id.americano_card)
        espressoCard = findViewById(R.id.espresso_card)

        // Chips
        chipCappuccino = findViewById(R.id.chip_cappuccino)
        chipLatte = findViewById(R.id.chip_latte)
        chipAmericano = findViewById(R.id.chip_americano)
        chipEspresso = findViewById(R.id.chip_espresso)

        // Search bar
        searchBar = findViewById(R.id.search_bar)

        // Bottom nav cart
        navCart = findViewById(R.id.nav_cart)


        cappuccinoCard.setOnClickListener { openCoffee(Coffee("Cappuccino", "With Oat Milk", 160, R.drawable.cappuccino)) }
        latteCard.setOnClickListener { openCoffee(Coffee("Latte", "With Milk", 250, R.drawable.latte)) }
        americanoCard.setOnClickListener { openCoffee(Coffee("Americano", "Ice With Milk", 400, R.drawable.americano)) }
        espressoCard.setOnClickListener { openCoffee(Coffee("Espresso", "Ice With Oat Milk", 160, R.drawable.espresso)) }


        chipCappuccino.setOnClickListener { onCategorySelected("Cappuccino") }
        chipLatte.setOnClickListener { onCategorySelected("Latte") }
        chipAmericano.setOnClickListener { onCategorySelected("Americano") }
        chipEspresso.setOnClickListener { onCategorySelected("Espresso") }

        // Search bar listener
        searchBar.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) { filterCards(s.toString()) }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Bottom nav cart click
        navCart.setOnClickListener {
            if (lastSelectedCoffee != null) {
                openCart(lastSelectedCoffee!!)
            } else {
                val defaultCoffee = Coffee("No Coffee Selected", "", 0, R.drawable.about_image)
                openCart(defaultCoffee)
            }
        }
    }

    private fun openCoffee(coffee: Coffee) {
        lastSelectedCoffee = coffee
        openCart(coffee)
    }

    private fun openCart(coffee: Coffee) {
        val intent = Intent(this, CartActivity::class.java)
        intent.putExtra("coffee_name", coffee.name)
        intent.putExtra("coffee_desc", coffee.desc)
        intent.putExtra("coffee_price", coffee.price)
        intent.putExtra("coffee_image", coffee.image)
        startActivity(intent)
    }

    private fun onCategorySelected(category: String) {
        selectedCategory = category
        searchBar.text.clear()
        filterCards("")
    }

    private fun filterCards(query: String) {
        val q = query.trim().lowercase()
        val category = selectedCategory?.lowercase()

        cappuccinoCard.visibility = if ((category == null || category == "cappuccino") && ("cappuccino".contains(q))) View.VISIBLE else View.GONE
        latteCard.visibility = if ((category == null || category == "latte") && ("latte".contains(q))) View.VISIBLE else View.GONE
        americanoCard.visibility = if ((category == null || category == "americano") && ("americano".contains(q))) View.VISIBLE else View.GONE
        espressoCard.visibility = if ((category == null || category == "espresso") && ("espresso".contains(q))) View.VISIBLE else View.GONE
    }
}
