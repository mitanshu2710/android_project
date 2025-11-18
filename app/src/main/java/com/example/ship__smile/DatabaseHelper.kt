package com.example.ship__smile

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "UserDB"
        private const val DATABASE_VERSION = 3


        private const val TABLE_USERS = "users"
        private const val COL_ID = "id"
        private const val COL_NAME = "name"
        private const val COL_EMAIL = "email"
        private const val COL_PASSWORD = "password"

        private const val TABLE_ORDERS = "orders"
        private const val COL_ORDER_NO = "order_number"
        private const val COL_TOTAL = "total_amount"
        private const val COL_DELIVERY = "delivery_time"

        private const val TABLE_PAYMENTS = "payments"
        private const val COL_METHOD = "method"
        private const val COL_CARD = "card_number"
        private const val COL_EXPIRY = "expiry"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createUsers = """
            CREATE TABLE $TABLE_USERS (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_NAME TEXT,
                $COL_EMAIL TEXT UNIQUE,
                $COL_PASSWORD TEXT
            )
        """.trimIndent()

        val createOrders = """
            CREATE TABLE $TABLE_ORDERS (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_ORDER_NO TEXT,
                $COL_TOTAL TEXT,
                $COL_DELIVERY TEXT
            )
        """.trimIndent()

        val createPayments = """
            CREATE TABLE $TABLE_PAYMENTS (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_METHOD TEXT,
                $COL_CARD TEXT,
                $COL_EXPIRY TEXT
            )
        """.trimIndent()

        db.execSQL(createUsers)
        db.execSQL(createOrders)
        db.execSQL(createPayments)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USERS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_ORDERS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_PAYMENTS")
        onCreate(db)
    }

    // ====== Users ======
    fun insertUser(name: String, email: String, password: String): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_NAME, name)
            put(COL_EMAIL, email)
            put(COL_PASSWORD, password)
        }
        val result = db.insert(TABLE_USERS, null, values)
        db.close()
        return result != -1L
    }

    fun checkEmailExists(email: String): Boolean {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM $TABLE_USERS WHERE $COL_EMAIL=?",
            arrayOf(email)
        )
        val exists = cursor.count > 0
        cursor.close()
        db.close()
        return exists
    }

    fun checkUser(email: String, password: String): Boolean {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM $TABLE_USERS WHERE $COL_EMAIL=? AND $COL_PASSWORD=?",
            arrayOf(email, password)
        )
        val valid = cursor.count > 0
        cursor.close()
        db.close()
        return valid
    }

    fun getUserName(email: String): String? {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT $COL_NAME FROM $TABLE_USERS WHERE $COL_EMAIL=?",
            arrayOf(email)
        )
        var name: String? = null
        if (cursor.moveToFirst()) {
            name = cursor.getString(cursor.getColumnIndexOrThrow(COL_NAME))
        }
        cursor.close()
        db.close()
        return name
    }

    fun updatePassword(email: String, newPassword: String): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_PASSWORD, newPassword)
        }
        val rows = db.update(TABLE_USERS, values, "$COL_EMAIL=?", arrayOf(email))
        db.close()
        return rows > 0
    }

    // ====== Orders ======
    fun insertOrder(orderNo: String, total: String, delivery: String): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_ORDER_NO, orderNo)
            put(COL_TOTAL, total)
            put(COL_DELIVERY, delivery)
        }
        val result = db.insert(TABLE_ORDERS, null, values)
        db.close()
        return result != -1L
    }

    fun getAllOrders(): List<Map<String, String>> {
        val list = mutableListOf<Map<String, String>>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT order_number, total_amount, delivery_time FROM orders", null)
        if (cursor.moveToFirst()) {
            do {
                val map = mapOf(
                    "order_number" to cursor.getString(0),
                    "total_amount" to cursor.getString(1),
                    "delivery_time" to cursor.getString(2)
                )
                list.add(map)
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return list
    }

    // ====== Payments ======
    fun insertPayment(method: String, card: String, expiry: String): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_METHOD, method)
            put(COL_CARD, card)
            put(COL_EXPIRY, expiry)
        }
        val result = db.insert(TABLE_PAYMENTS, null, values)
        db.close()
        return result != -1L
    }

    fun getAllPayments(): List<Map<String, String>> {
        val list = mutableListOf<Map<String, String>>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT $COL_METHOD, $COL_CARD, $COL_EXPIRY FROM $TABLE_PAYMENTS", null)

        if (cursor.moveToFirst()) {
            do {
                val map = mapOf(
                    "method" to cursor.getString(0),
                    "card_number" to cursor.getString(1),
                    "expiry" to cursor.getString(2)
                )
                list.add(map)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return list
    }


}
