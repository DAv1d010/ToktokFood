package com.toktok.food.activities.driver

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.switchmaterial.SwitchMaterial
import com.toktok.food.R

data class DeliveryAssignment(
    val orderId: String,
    val status: String,
    val earnings: Double
)

class DriverDashboardActivity : AppCompatActivity() {

    private lateinit var tvDriverName: TextView
    private lateinit var tvEarnings: TextView
    private lateinit var tvRating: TextView
    private lateinit var tvDeliveries: TextView
    private lateinit var switchAvailability: SwitchMaterial
    private lateinit var recyclerView: RecyclerView
    private lateinit var btnStartShift: Button
    private lateinit var btnEndShift: Button
    private lateinit var btnLocation: Button
    private lateinit var progressBar: ProgressBar

    private val assignments = mutableListOf<DeliveryAssignment>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_driver_dashboard)

        initializeViews()
        loadDriverProfile()
        loadAssignments()
        setupClickListeners()
    }

    private fun initializeViews() {
        tvDriverName = findViewById(R.id.tvDriverName)
        tvEarnings = findViewById(R.id.tvEarnings)
        tvRating = findViewById(R.id.tvRating)
        tvDeliveries = findViewById(R.id.tvDeliveries)
        switchAvailability = findViewById(R.id.switchAvailability)
        recyclerView = findViewById(R.id.recyclerViewAssignments)
        btnStartShift = findViewById(R.id.btnStartShift)
        btnEndShift = findViewById(R.id.btnEndShift)
        btnLocation = findViewById(R.id.btnLocation)
        progressBar = findViewById(R.id.progressBar)

        recyclerView.layoutManager = LinearLayoutManager(this)
    }

    private fun loadDriverProfile() {
        tvDriverName.text = "Mark Reyes"
        tvEarnings.text = "₱4,250"
        tvRating.text = "★ 4.8"
        tvDeliveries.text = "156"
    }

    private fun loadAssignments() {
        progressBar.visibility = View.VISIBLE

        Handler(Looper.getMainLooper()).postDelayed({
            assignments.clear()
            assignments.add(DeliveryAssignment("ORD001", "New Assignment", 50.0))
            assignments.add(DeliveryAssignment("ORD002", "Pickup Ready", 45.0))
            assignments.add(DeliveryAssignment("ORD003", "On Delivery", 55.0))

            val adapter = DriverAssignmentAdapter(assignments) { assignment, action ->
                Toast.makeText(this, "$action delivery ${assignment.orderId}", Toast.LENGTH_SHORT).show()
            }
            recyclerView.adapter = adapter

            progressBar.visibility = View.GONE
        }, 500)
    }

    private fun setupClickListeners() {
        switchAvailability.setOnCheckedChangeListener { _, isChecked ->
            Toast.makeText(this, if (isChecked) "You are now online" else "You are now offline", Toast.LENGTH_SHORT).show()
        }

        btnStartShift.setOnClickListener {
            switchAvailability.isChecked = true
            Toast.makeText(this, "Shift started!", Toast.LENGTH_SHORT).show()
        }

        btnEndShift.setOnClickListener {
            switchAvailability.isChecked = false
            Toast.makeText(this, "Shift ended. Total earnings: ${tvEarnings.text}", Toast.LENGTH_SHORT).show()
        }

        btnLocation.setOnClickListener {
            Toast.makeText(this, "Sharing live location", Toast.LENGTH_SHORT).show()
        }
    }
}

class DriverAssignmentAdapter(
    private val assignments: List<DeliveryAssignment>,
    private val onAction: (DeliveryAssignment, String) -> Unit
) : RecyclerView.Adapter<DriverAssignmentAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_driver_assignment, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(assignments[position], onAction)
    }

    override fun getItemCount() = assignments.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvOrderId: TextView = itemView.findViewById(R.id.tvOrderId)
        private val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
        private val tvEarnings: TextView = itemView.findViewById(R.id.tvEarnings)
        private val btnAction: Button = itemView.findViewById(R.id.btnAction)
        private val btnTrack: Button = itemView.findViewById(R.id.btnTrack)

        fun bind(assignment: DeliveryAssignment, onAction: (DeliveryAssignment, String) -> Unit) {
            tvOrderId.text = "Order #${assignment.orderId}"
            tvStatus.text = assignment.status
            tvEarnings.text = "₱${assignment.earnings}"

            val actionText = when (assignment.status) {
                "New Assignment" -> "Accept"
                "Pickup Ready" -> "Pick Up"
                "On Delivery" -> "Deliver"
                else -> "View"
            }
            btnAction.text = actionText

            btnAction.setOnClickListener { onAction(assignment, actionText) }
            btnTrack.setOnClickListener { onAction(assignment, "Track") }
        }
    }
}