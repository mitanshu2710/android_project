package com.example.ship__smile

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class confromPaymentActivity : AppCompatActivity() {

    private lateinit var backBtn: ImageView
    private lateinit var radioGroup: RadioGroup
    private lateinit var cardNumber: EditText
    private lateinit var expiryDate: EditText
    private lateinit var cvv: EditText
    private lateinit var paypalEmail: EditText
    private lateinit var paypalPassword: EditText
    private lateinit var confirmBtn: Button
    private lateinit var tvSubtotal: TextView
    private lateinit var tvTaxes: TextView
    private lateinit var tvTotal: TextView
    private lateinit var cardFieldsContainer: LinearLayout
    private lateinit var paypalContainer: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.confrom_payment)

        backBtn = findViewById(R.id.btn_back)
        radioGroup = findViewById(R.id.radioGroup)
        cardNumber = findViewById(R.id.cardNumber)
        expiryDate = findViewById(R.id.expiryDate)
        cvv = findViewById(R.id.cvv)
        paypalEmail = findViewById(R.id.paypalEmail)
        paypalPassword = findViewById(R.id.paypalPassword)
        confirmBtn = findViewById(R.id.btn_done)
        tvSubtotal = findViewById(R.id.tvsubtotal)
        tvTaxes = findViewById(R.id.tvtaxes)
        tvTotal = findViewById(R.id.tvTotal)
        cardFieldsContainer = findViewById(R.id.cardFieldsContainer)
        paypalContainer = findViewById(R.id.paypalContainer)

        backBtn.setOnClickListener { finish() }

        val subtotal = intent.getIntExtra("subtotal", 0)
        val taxes = intent.getIntExtra("taxes", 0)
        val total = intent.getIntExtra("total", 0)

        tvSubtotal.text = "₹$subtotal"
        tvTaxes.text = "₹$taxes"
        tvTotal.text = "₹$total"
        confirmBtn.text = "Pay ₹$total"

        setConfirmButtonEnabled(false)

        expiryDate.addTextChangedListener(object : TextWatcher {
            var isDeleting = false
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
                isDeleting = count > after
            }
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val text = s.toString()
                if (!isDeleting && text.length == 2 && !text.contains("/")) {
                    expiryDate.setText("$text/")
                    expiryDate.setSelection(expiryDate.text.length)
                }
                updateConfirmButtonState()
            }
        })

        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                updateConfirmButtonState()
            }
            override fun afterTextChanged(s: Editable?) {}
        }

        cardNumber.addTextChangedListener(watcher)
        cvv.addTextChangedListener(watcher)
        paypalEmail.addTextChangedListener(watcher)
        paypalPassword.addTextChangedListener(watcher)

        radioGroup.setOnCheckedChangeListener { _, checkedId ->
            val selected = findViewById<RadioButton>(checkedId)
            when (selected.text.toString()) {
                "Credit Card" -> {
                    cardFieldsContainer.visibility = View.VISIBLE
                    paypalContainer.visibility = View.GONE
                }
                "Paypal" -> {
                    paypalContainer.visibility = View.VISIBLE
                    cardFieldsContainer.visibility = View.GONE
                }
            }
            updateConfirmButtonState()
        }

        confirmBtn.setOnClickListener {
            val selectedId = radioGroup.checkedRadioButtonId
            if (selectedId == -1) {
                Toast.makeText(this, "Select payment method", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val method = findViewById<RadioButton>(selectedId).text.toString()
            var cardMasked = "N/A"
            var expiry = "N/A"

            if (method.equals("Credit Card", true)) {
                val card = cardNumber.text.toString().trim()
                val exp = expiryDate.text.toString().trim()
                val cvvVal = cvv.text.toString().trim()

                if (card.length != 16 || !card.all { it.isDigit() }) {
                    Toast.makeText(this, "Enter valid 16-digit card number", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                val expValid = exp.matches(Regex("^(0[1-9]|1[0-2])[\\/ ]?[0-9]{2}$"))
                if (!expValid) {
                    Toast.makeText(this, "Enter expiry in MM/YY format", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                if (cvvVal.length != 3 || !cvvVal.all { it.isDigit() }) {
                    Toast.makeText(this, "Enter valid 3-digit CVV", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                cardMasked = "**** **** **** ${card.takeLast(4)}"
                expiry = exp
            }

            if (method.equals("Paypal", true)) {
                val email = paypalEmail.text.toString().trim()
                val pass = paypalPassword.text.toString().trim()

                if (email.isEmpty() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    Toast.makeText(this, "Enter valid PayPal email", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                if (pass.length < 6) {
                    Toast.makeText(this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                cardMasked = email
                expiry = "-"
            }

            val totalAmount = intent.getIntExtra("total", 0)
            val orderNumber = "#${Random.nextInt(100000, 999999)}"
            val deliveryTime = listOf("30 min", "45 min", "50 min", "1 hour").random()

            val db = DatabaseHelper(this)
            db.insertOrder(orderNumber, "₹$totalAmount", deliveryTime)
            db.insertPayment(method, cardMasked, expiry)

            Toast.makeText(this, "Payment Successful ✅", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, completeActivity::class.java)
            intent.putExtra("ORDER_NO", orderNumber)
            intent.putExtra("TOTAL_AMOUNT", "₹$totalAmount")
            intent.putExtra("DELIVERY_TIME", deliveryTime)
            startActivity(intent)
            finish()
        }
    }

    private fun setConfirmButtonEnabled(enabled: Boolean) {
        confirmBtn.isEnabled = enabled
        confirmBtn.alpha = if (enabled) 1f else 0.5f
    }

    private fun updateConfirmButtonState() {
        val selectedId = radioGroup.checkedRadioButtonId
        if (selectedId == -1) {
            setConfirmButtonEnabled(false)
            return
        }

        val method = findViewById<RadioButton>(selectedId).text.toString()

        if (method.equals("Credit Card", true)) {
            val cardValid = cardNumber.text.toString().trim().length == 16
            val expValid = expiryDate.text.toString().trim()
                .matches(Regex("^(0[1-9]|1[0-2])[\\/ ]?[0-9]{2}$"))
            val cvvValid = cvv.text.toString().trim().length == 3
            setConfirmButtonEnabled(cardValid && expValid && cvvValid)
        } else if (method.equals("Paypal", true)) {
            val emailValid = paypalEmail.text.toString().trim().isNotEmpty() &&
                    android.util.Patterns.EMAIL_ADDRESS.matcher(
                        paypalEmail.text.toString().trim()
                    ).matches()
            val passValid = paypalPassword.text.toString().trim().length >= 6
            setConfirmButtonEnabled(emailValid && passValid)
        }
    }
}
