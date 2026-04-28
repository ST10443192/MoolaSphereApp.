package com.example.moolasphereapp.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.moolasphereapp.ui.ExpenseAdapter
import com.example.moolasphereapp.GamificationManager
import com.example.moolasphereapp.data.Database
import com.example.moolasphereapp.databinding.ActivityDashboardBinding

class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding
    private lateinit var dbHelper: Database
    private lateinit var adapter: ExpenseAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize your Database
        dbHelper = Database(this)

        // Set the Layout Manager (This tells it to stack items vertically)
        binding.rvExpenses.layoutManager = LinearLayoutManager(this)

        binding.btnAddExpense.setOnClickListener {
            val intent = Intent(this, AddExpenseActivity::class.java)
            startActivity(intent)

        }
    }

    override fun onResume() {
        super.onResume()
        // Always refresh data when returning to this screen
        refreshDashboard()
    }

    private fun refreshDashboard() {
        val expenses = dbHelper.getAllExpenses()
        val gamification = GamificationManager(this)
        val streak = gamification.getStreak()

// Show progress: if streak is 4, they are 4/7ths of the way there
        val progress = (streak.toFloat() / 7f) * 100
        binding.progressBar.progress = progress.toInt()
        binding.statusTextView.text = gamification.getBadgeStatus()

        // Pass the list AND the deletion action
        adapter = ExpenseAdapter(expenses) { expenseToDelete ->
            dbHelper.deleteExpense(expenseToDelete.id)
            refreshDashboard() // Refresh UI after delete
        }

        binding.rvExpenses.adapter = adapter

        // Calculate and display total
        var total = 0.0
        for (expense in expenses) {
            total += expense.amount
        }
        binding.tvTotalExpenses.text = "Total: R ${String.format("%.2f", total)}"
    }
}