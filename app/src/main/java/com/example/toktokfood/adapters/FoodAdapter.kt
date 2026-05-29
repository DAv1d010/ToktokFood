package com.toktok.food.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.toktok.food.R
import com.toktok.food.activities.FoodItem

class FoodAdapter(
    private val foodList: List<FoodItem>,
    private val onQuantityChange: (FoodItem, Int) -> Unit
) : RecyclerView.Adapter<FoodAdapter.FoodViewHolder>() {

    private val quantities = mutableMapOf<Int, Int>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_food, parent, false)
        return FoodViewHolder(view)
    }

    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {
        val food = foodList[position]
        val quantity = quantities[food.id] ?: 0

        holder.bind(food, quantity) { newQuantity ->
            quantities[food.id] = newQuantity
            onQuantityChange(food, newQuantity)
        }
    }

    override fun getItemCount() = foodList.size

    class FoodViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvFoodEmoji: TextView = itemView.findViewById(R.id.tvFoodEmoji)
        private val tvFoodName: TextView = itemView.findViewById(R.id.tvFoodName)
        private val tvRestaurant: TextView = itemView.findViewById(R.id.tvRestaurant)
        private val tvFoodPrice: TextView = itemView.findViewById(R.id.tvFoodPrice)
        private val tvQuantity: TextView = itemView.findViewById(R.id.tvQuantity)
        private val btnMinus: Button = itemView.findViewById(R.id.btnMinus)
        private val btnPlus: Button = itemView.findViewById(R.id.btnPlus)

        fun bind(food: FoodItem, quantity: Int, onQuantityChange: (Int) -> Unit) {
            tvFoodEmoji.text = food.emoji
            tvFoodName.text = food.name
            tvRestaurant.text = food.restaurant
            tvFoodPrice.text = "₱${String.format("%.2f", food.price)}"
            tvQuantity.text = quantity.toString()

            btnMinus.setOnClickListener {
                if (quantity > 0) onQuantityChange(quantity - 1)
            }
            btnPlus.setOnClickListener { onQuantityChange(quantity + 1) }
        }
    }
}