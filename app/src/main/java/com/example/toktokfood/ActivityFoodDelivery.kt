package com.toktok.food.activities

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.toktok.food.R
import com.toktok.food.adapters.FoodAdapter

data class FoodItem(
    val id: Int,
    val name: String,
    val price: Double,
    val emoji: String,
    val restaurant: String
)

class ActivityFoodDelivery : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var spinnerRestaurant: Spinner
    private lateinit var tvCartCount: TextView
    private lateinit var btnViewCart: Button
    private val cartItems = mutableMapOf<FoodItem, Int>()

    private val restaurants = listOf("Dimsum House", "Jollibee", "Chowking")

    private val allFoodItems = listOf(
        FoodItem(1, "Siomai (4 pcs)", 49.00, "🥟", "Dimsum House"),
        FoodItem(2, "Chao Fan", 89.00, "🍚", "Dimsum House"),
        FoodItem(3, "Chickenjoy (1 pc)", 89.00, "🍗", "Jollibee"),
        FoodItem(4, "Jolly Spaghetti", 75.00, "🍝", "Jollibee"),
        FoodItem(5, "Chao Fan", 89.00, "🍚", "Chowking"),
        FoodItem(6, "Siopao", 45.00, "🥟", "Chowking")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_food_delivery)

        initializeViews()
        setupRestaurantSpinner()
        setupRecyclerView("Dimsum House")
        setupClickListeners()
        updateCartCount()
    }

    private fun initializeViews() {
        recyclerView = findViewById(R.id.recyclerViewFood)
        spinnerRestaurant = findViewById(R.id.spinnerRestaurant)
        tvCartCount = findViewById(R.id.tvCartCount)
        btnViewCart = findViewById(R.id.btnViewCart)
    }

    private fun setupRestaurantSpinner() {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, restaurants)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerRestaurant.adapter = adapter

        spinnerRestaurant.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: android.view.View?, position: Int, id: Long) {
                setupRecyclerView(restaurants[position])
            }
            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
    }

    private fun setupRecyclerView(restaurant: String) {
        val filteredItems = allFoodItems.filter { it.restaurant == restaurant }
        val adapter = FoodAdapter(filteredItems) { foodItem, quantity ->
            if (quantity > 0) {
                cartItems[foodItem] = quantity
            } else {
                cartItems.remove(foodItem)
            }
            updateCartCount()
        }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }

    private fun setupClickListeners() {
        btnViewCart.setOnClickListener {
            showCartDialog()
        }
    }

    private fun updateCartCount() {
        val totalItems = cartItems.values.sum()
        tvCartCount.text = totalItems.toString()
        tvCartCount.visibility = if (totalItems > 0) android.view.View.VISIBLE else android.view.View.GONE
    }

    private fun showCartDialog() {
        if (cartItems.isEmpty()) {
            Toast.makeText(this, "Your cart is empty", Toast.LENGTH_SHORT).show()
            return
        }

        val dialog = BottomSheetDialog(this)
        val view = layoutInflater.inflate(R.layout.dialog_cart, null)

        val tvCartItems = view.findViewById<TextView>(R.id.tvCartItems)
        val tvTotal = view.findViewById<TextView>(R.id.tvTotal)
        val btnCheckout = view.findViewById<Button>(R.id.btnCheckout)

        var cartText = ""
        var subtotal = 0.0

        cartItems.forEach { (item, quantity) ->
            val itemTotal = item.price * quantity
            subtotal += itemTotal
            cartText += "${item.emoji} ${item.name} x$quantity = ₱${String.format("%.2f", itemTotal)}\n"
        }

        val deliveryFee = 49.0
        val total = subtotal + deliveryFee

        cartText += "\nSubtotal: ₱${String.format("%.2f", subtotal)}\n"
        cartText += "Delivery Fee: ₱${String.format("%.2f", deliveryFee)}\n"
        cartText += "━━━━━━━━━━━━━━━━\n"

        tvCartItems.text = cartText
        tvTotal.text = "Total: ₱${String.format("%.2f", total)}"

        btnCheckout.setOnClickListener {
            Toast.makeText(this, "Order placed successfully! Total: ₱${String.format("%.2f", total)}", Toast.LENGTH_LONG).show()
            cartItems.clear()
            updateCartCount()
            dialog.dismiss()

            val intent = Intent(this, ActivityOrderTracking::class.java)
            intent.putExtra("order_id", "ORD${System.currentTimeMillis()}")
            startActivity(intent)
        }

        dialog.setContentView(view)
        dialog.show()
    }
}