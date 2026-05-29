package com.toktok.food.activities

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.card.MaterialCardView
import com.toktok.food.R
import java.text.SimpleDateFormat
import java.util.*

class ActivityDashboard : AppCompatActivity() {

    private lateinit var tvUserName: TextView
    private lateinit var tvWalletBalance: TextView
    private lateinit var cvDelivery: MaterialCardView
    private lateinit var cvPabili: MaterialCardView
    private lateinit var cvWallet: MaterialCardView
    private lateinit var cvFood: MaterialCardView
    private lateinit var cvOrders: MaterialCardView
    private lateinit var cvPromos: MaterialCardView
    private lateinit var cvMall: MaterialCardView
    private lateinit var cvGo: MaterialCardView
    private lateinit var notificationIcon: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val userName = intent.getStringExtra("user_name") ?: "User"

        initializeViews()
        tvUserName.text = "Hello, $userName"
        setDateTime()
        setupClickListeners()
    }

    private fun initializeViews() {
        tvUserName = findViewById(R.id.tvUserName)
        tvWalletBalance = findViewById(R.id.tvWalletBalance)
        cvDelivery = findViewById(R.id.cvDelivery)
        cvPabili = findViewById(R.id.cvPabili)
        cvWallet = findViewById(R.id.cvWallet)
        cvFood = findViewById(R.id.cvFood)
        cvOrders = findViewById(R.id.cvOrders)
        cvPromos = findViewById(R.id.cvPromos)
        cvMall = findViewById(R.id.cvMall)
        cvGo = findViewById(R.id.cvGo)
        notificationIcon = findViewById(R.id.notificationIcon)

        // Set default wallet balance
        tvWalletBalance.text = "₱100.00"
    }

    private fun setDateTime() {
        val tvDateTime = findViewById<TextView>(R.id.tvDateTime)
        val tvGreeting = findViewById<TextView>(R.id.tvGreeting)

        val dateFormat = SimpleDateFormat("EEEE, MMMM d, yyyy", Locale.getDefault())
        val timeFormat = SimpleDateFormat("h:mm a", Locale.getDefault())
        val currentDate = dateFormat.format(Date())
        val currentTime = timeFormat.format(Date())
        tvDateTime.text = "$currentDate • $currentTime"

        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        tvGreeting.text = when (hour) {
            in 0..11 -> "Good Morning ☀️"
            in 12..16 -> "Good Afternoon 🌤️"
            in 17..20 -> "Good Evening 🌙"
            else -> "Good Night 🌟"
        }
    }

    private fun setupClickListeners() {
        cvDelivery.setOnClickListener {
            Toast.makeText(this, "Delivery Mode: Safe & Fast Delivery!", Toast.LENGTH_SHORT).show()
        }

        cvPabili.setOnClickListener {
            val intent = Intent(this, ActivityPabili::class.java)
            startActivity(intent)
        }

        cvWallet.setOnClickListener {
            val intent = Intent(this, ActivityWallet::class.java)
            startActivity(intent)
        }

        cvFood.setOnClickListener {
            val intent = Intent(this, ActivityFoodDelivery::class.java)
            startActivity(intent)
        }

        cvOrders.setOnClickListener {
            val intent = Intent(this, ActivityOrderHistory::class.java)
            startActivity(intent)
        }

        cvPromos.setOnClickListener {
            showPromosDialog()
        }

        cvMall.setOnClickListener {
            Toast.makeText(this, "Mall - Coming Soon!", Toast.LENGTH_SHORT).show()
        }

        cvGo.setOnClickListener {
            Toast.makeText(this, "Go - Coming Soon!", Toast.LENGTH_SHORT).show()
        }

        notificationIcon.setOnClickListener {
            showNotifications()
        }
    }

    private fun showPromosDialog() {
        AlertDialog.Builder(this)
            .setTitle("🎉 Current Promos")
            .setMessage("""
                1. New User Welcome Bonus: ₱100
                2. First Order: Free Delivery
                3. Refer a Friend: Get ₱50
                4. Cashback: 10% on every order
                5. Promo Code: TOKTOK2026 (₱50 off)
            """.trimIndent())
            .setPositiveButton("Got it!", null)
            .show()
    }

    private fun showNotifications() {
        AlertDialog.Builder(this)
            .setTitle("Notifications")
            .setMessage("🔔 Welcome to ToktokFood!\n💰 You received ₱100 welcome bonus!\n🍔 Check out our food delivery service!")
            .setPositiveButton("Close", null)
            .show()
    }
}