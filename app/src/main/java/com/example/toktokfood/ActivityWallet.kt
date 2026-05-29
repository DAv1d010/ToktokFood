package com.toktok.food.activities

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.textfield.TextInputEditText
import com.toktok.food.R

class ActivityWallet : AppCompatActivity() {

    private lateinit var tvBalance: TextView
    private lateinit var btnAddMoney: Button
    private lateinit var btnWithdraw: Button
    private lateinit var cvTransactionHistory: CardView
    private lateinit var tvTransactions: TextView

    private var balance = 100.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_wallet)

        initializeViews()
        loadWalletBalance()
        loadTransactionHistory()
        setupClickListeners()
    }

    private fun initializeViews() {
        tvBalance = findViewById(R.id.tvBalance)
        btnAddMoney = findViewById(R.id.btnAddMoney)
        btnWithdraw = findViewById(R.id.btnWithdraw)
        cvTransactionHistory = findViewById(R.id.cvTransactionHistory)
        tvTransactions = findViewById(R.id.tvTransactions)
    }

    private fun loadWalletBalance() {
        tvBalance.text = String.format("₱%.2f", balance)
    }

    private fun loadTransactionHistory() {
        tvTransactions.text = "Dec 25, 2024: Welcome Bonus +₱100.00 - Completed\n"
    }

    private fun setupClickListeners() {
        btnAddMoney.setOnClickListener {
            showAddMoneyDialog()
        }

        btnWithdraw.setOnClickListener {
            showWithdrawDialog()
        }

        cvTransactionHistory.setOnClickListener {
            showFullTransactionHistory()
        }
    }

    private fun showAddMoneyDialog() {
        val dialog = BottomSheetDialog(this)
        val view = layoutInflater.inflate(R.layout.dialog_add_money, null)

        val etAmount = view.findViewById<TextInputEditText>(R.id.etAmount)
        val btnConfirm = view.findViewById<Button>(R.id.btnConfirm)
        val btnCancel = view.findViewById<Button>(R.id.btnCancel)

        btnConfirm.setOnClickListener {
            val amountStr = etAmount.text.toString()
            if (amountStr.isNotEmpty()) {
                val amount = amountStr.toDoubleOrNull()
                if (amount != null && amount > 0 && amount >= 100) {
                    balance += amount
                    loadWalletBalance()
                    Toast.makeText(this, "₱${String.format("%.2f", amount)} added successfully!", Toast.LENGTH_SHORT).show()
                    dialog.dismiss()
                } else {
                    Toast.makeText(this, "Minimum add money is ₱100", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Please enter amount", Toast.LENGTH_SHORT).show()
            }
        }

        btnCancel.setOnClickListener { dialog.dismiss() }
        dialog.setContentView(view)
        dialog.show()
    }

    private fun showWithdrawDialog() {
        val dialog = BottomSheetDialog(this)
        val view = layoutInflater.inflate(R.layout.dialog_withdraw, null)

        val etAmount = view.findViewById<TextInputEditText>(R.id.etAmount)
        val btnConfirm = view.findViewById<Button>(R.id.btnConfirm)
        val btnCancel = view.findViewById<Button>(R.id.btnCancel)

        btnConfirm.setOnClickListener {
            val amountStr = etAmount.text.toString()
            if (amountStr.isNotEmpty()) {
                val amount = amountStr.toDoubleOrNull()
                if (amount != null && amount > 0 && amount >= 200) {
                    if (balance >= amount) {
                        balance -= amount
                        loadWalletBalance()
                        Toast.makeText(this, "Withdrawal request submitted!", Toast.LENGTH_LONG).show()
                        dialog.dismiss()
                    } else {
                        Toast.makeText(this, "Insufficient balance!", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this, "Minimum withdrawal is ₱200", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Please enter amount", Toast.LENGTH_SHORT).show()
            }
        }

        btnCancel.setOnClickListener { dialog.dismiss() }
        dialog.setContentView(view)
        dialog.show()
    }

    private fun showFullTransactionHistory() {
        Toast.makeText(this, "Transaction history feature coming soon!", Toast.LENGTH_SHORT).show()
    }
}