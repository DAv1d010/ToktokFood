package com.toktok.food.activities

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.toktok.food.R
import com.toktok.food.activities.admin.AdminDashboardActivity
import com.toktok.food.activities.driver.DriverDashboardActivity

class ActivityRoleLogin : AppCompatActivity() {

    private lateinit var spinnerRole: Spinner
    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var tvForgotPassword: TextView

    private val roles = listOf("Customer", "Driver", "Admin")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_role_login)

        initializeViews()
        setupRoleSpinner()
        setupClickListeners()
    }

    private fun initializeViews() {
        spinnerRole = findViewById(R.id.spinnerRole)
        etUsername = findViewById(R.id.etUsername)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        tvForgotPassword = findViewById(R.id.tvForgotPassword)
    }

    private fun setupRoleSpinner() {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, roles)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerRole.adapter = adapter
    }

    private fun setupClickListeners() {
        btnLogin.setOnClickListener {
            val role = spinnerRole.selectedItem.toString()
            val username = etUsername.text.toString()
            val password = etPassword.text.toString()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter username and password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            when (role) {
                "Customer" -> {
                    if (username == "customer" && password == "1234") {
                        val intent = Intent(this, ActivityDashboard::class.java)
                        intent.putExtra("user_name", "Customer User")
                        startActivity(intent)
                        finish()
                    } else {
                        Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show()
                    }
                }
                "Driver" -> {
                    if (username == "driver" && password == "1234") {
                        val intent = Intent(this, DriverDashboardActivity::class.java)
                        startActivity(intent)
                        finish()
                    } else {
                        Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show()
                    }
                }
                "Admin" -> {
                    if (username == "admin" && password == "admin123") {
                        val intent = Intent(this, AdminDashboardActivity::class.java)
                        startActivity(intent)
                        finish()
                    } else {
                        Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }

        tvForgotPassword.setOnClickListener {
            Toast.makeText(this, "Contact administrator to reset password", Toast.LENGTH_LONG).show()
        }
    }
}