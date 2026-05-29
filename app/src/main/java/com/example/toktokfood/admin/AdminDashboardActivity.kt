package com.toktok.food.activities.admin

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.tabs.TabLayout
import com.toktok.food.R
import com.toktok.food.models.Order
import com.toktok.food.models.User

class AdminDashboardActivity : AppCompatActivity() {

    private lateinit var tabLayout: TabLayout
    private lateinit var recyclerView: RecyclerView
    private lateinit var tvTotalUsers: TextView
    private lateinit var tvTotalOrders: TextView
    private lateinit var tvTotalDrivers: TextView
    private lateinit var tvTotalRevenue: TextView
    private lateinit var btnAddDriver: Button
    private lateinit var progressBar: ProgressBar

    private var currentTab = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_dashboard)

        initializeViews()
        setupTabs()
        loadStatistics()
        loadData()
        setupClickListeners()
    }

    private fun initializeViews() {
        tabLayout = findViewById(R.id.tabLayout)
        recyclerView = findViewById(R.id.recyclerView)
        tvTotalUsers = findViewById(R.id.tvTotalUsers)
        tvTotalOrders = findViewById(R.id.tvTotalOrders)
        tvTotalDrivers = findViewById(R.id.tvTotalDrivers)
        tvTotalRevenue = findViewById(R.id.tvTotalRevenue)
        btnAddDriver = findViewById(R.id.btnAddDriver)
        progressBar = findViewById(R.id.progressBar)

        recyclerView.layoutManager = LinearLayoutManager(this)
    }

    private fun setupTabs() {
        tabLayout.addTab(tabLayout.newTab().setText("Orders"))
        tabLayout.addTab(tabLayout.newTab().setText("Users"))
        tabLayout.addTab(tabLayout.newTab().setText("Drivers"))

        tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                currentTab = tab.position
                loadData()
            }
            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })
    }

    private fun loadStatistics() {
        tvTotalUsers.text = "1,234"
        tvTotalOrders.text = "5,678"
        tvTotalDrivers.text = "45"
        tvTotalRevenue.text = "₱123,456"
    }

    private fun loadData() {
        progressBar.visibility = View.VISIBLE

        Handler(Looper.getMainLooper()).postDelayed({
            when (currentTab) {
                0 -> loadOrders()
                1 -> loadUsers()
                2 -> loadDrivers()
            }
            progressBar.visibility = View.GONE
        }, 500)
    }

    private fun loadOrders() {
        val orders = listOf(
            Order(orderId = "ORD001", userId = "John Doe", totalAmount = 285.0, status = "pending"),
            Order(orderId = "ORD002", userId = "Jane Smith", totalAmount = 450.0, status = "preparing"),
            Order(orderId = "ORD003", userId = "Mike Johnson", totalAmount = 120.0, status = "delivered")
        )

        recyclerView.adapter = OrderAdminAdapter(orders) { order, action ->
            Toast.makeText(this, "$action order ${order.orderId}", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadUsers() {
        val users = listOf(
            User(name = "John Doe", phoneNumber = "09123456789", isActive = true),
            User(name = "Jane Smith", phoneNumber = "09876543210", isActive = true),
            User(name = "Bob Wilson", phoneNumber = "09111222333", isActive = false)
        )

        recyclerView.adapter = UserAdminAdapter(users) { user, action ->
            Toast.makeText(this, "$action user ${user.name}", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadDrivers() {
        val drivers = listOf(
            User(name = "Mark Reyes", phoneNumber = "09123456780", vehicleType = "Motorcycle", rating = 4.8, isActive = true),
            User(name = "Sarah Cruz", phoneNumber = "09123456781", vehicleType = "Scooter", rating = 4.9, isActive = true),
            User(name = "Mike Santos", phoneNumber = "09123456782", vehicleType = "Bicycle", rating = 4.5, isActive = false)
        )

        recyclerView.adapter = DriverAdminAdapter(drivers) { driver, action ->
            Toast.makeText(this, "$action driver ${driver.name}", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupClickListeners() {
        btnAddDriver.setOnClickListener {
            Toast.makeText(this, "Add driver feature", Toast.LENGTH_SHORT).show()
        }
    }
}

// Adapter Classes
class OrderAdminAdapter(
    private val orders: List<Order>,
    private val onAction: (Order, String) -> Unit
) : RecyclerView.Adapter<OrderAdminAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_admin_order, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(orders[position], onAction)
    }

    override fun getItemCount() = orders.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvOrderId: TextView = itemView.findViewById(R.id.tvOrderId)
        private val tvCustomer: TextView = itemView.findViewById(R.id.tvCustomer)
        private val tvAmount: TextView = itemView.findViewById(R.id.tvAmount)
        private val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
        private val btnAssign: Button = itemView.findViewById(R.id.btnAssign)
        private val btnUpdate: Button = itemView.findViewById(R.id.btnUpdate)
        private val btnDetails: Button = itemView.findViewById(R.id.btnDetails)

        fun bind(order: Order, onAction: (Order, String) -> Unit) {
            tvOrderId.text = order.orderId
            tvCustomer.text = order.userId
            tvAmount.text = "₱${order.totalAmount}"
            tvStatus.text = order.status

            btnAssign.setOnClickListener { onAction(order, "Assign") }
            btnUpdate.setOnClickListener { onAction(order, "Update") }
            btnDetails.setOnClickListener { onAction(order, "Details") }
        }
    }
}

class UserAdminAdapter(
    private val users: List<User>,
    private val onAction: (User, String) -> Unit
) : RecyclerView.Adapter<UserAdminAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_admin_user, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(users[position], onAction)
    }

    override fun getItemCount() = users.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvName: TextView = itemView.findViewById(R.id.tvUserName)
        private val tvPhone: TextView = itemView.findViewById(R.id.tvUserPhone)
        private val tvStatus: TextView = itemView.findViewById(R.id.tvUserStatus)
        private val btnBlock: Button = itemView.findViewById(R.id.btnBlock)
        private val btnDelete: Button = itemView.findViewById(R.id.btnDelete)
        private val btnDetails: Button = itemView.findViewById(R.id.btnDetails)

        fun bind(user: User, onAction: (User, String) -> Unit) {
            tvName.text = user.name
            tvPhone.text = user.phoneNumber
            tvStatus.text = if (user.isActive) "Active" else "Blocked"

            btnBlock.setOnClickListener { onAction(user, if (user.isActive) "Block" else "Unblock") }
            btnDelete.setOnClickListener { onAction(user, "Delete") }
            btnDetails.setOnClickListener { onAction(user, "Details") }
        }
    }
}

class DriverAdminAdapter(
    private val drivers: List<User>,
    private val onAction: (User, String) -> Unit
) : RecyclerView.Adapter<DriverAdminAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_admin_driver, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(drivers[position], onAction)
    }

    override fun getItemCount() = drivers.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvName: TextView = itemView.findViewById(R.id.tvDriverName)
        private val tvPhone: TextView = itemView.findViewById(R.id.tvDriverPhone)
        private val tvVehicle: TextView = itemView.findViewById(R.id.tvVehicleType)
        private val tvRating: TextView = itemView.findViewById(R.id.tvRating)
        private val btnVerify: Button = itemView.findViewById(R.id.btnVerify)
        private val btnEarnings: Button = itemView.findViewById(R.id.btnEarnings)
        private val btnSchedule: Button = itemView.findViewById(R.id.btnSchedule)

        fun bind(driver: User, onAction: (User, String) -> Unit) {
            tvName.text = driver.name
            tvPhone.text = driver.phoneNumber
            tvVehicle.text = driver.vehicleType
            tvRating.text = "★ ${driver.rating}"

            btnVerify.setOnClickListener { onAction(driver, "Verify") }
            btnEarnings.setOnClickListener { onAction(driver, "Earnings") }
            btnSchedule.setOnClickListener { onAction(driver, "Schedule") }
        }
    }
}