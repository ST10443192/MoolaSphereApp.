package com.example.moolasphereapp.ui

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.moolasphereapp.GamificationManager
import com.example.moolasphereapp.data.Database
import com.example.moolasphereapp.databinding.ActivityAddExpenseBinding
import java.util.Calendar
import androidx.activity.result.contract.ActivityResultContracts


class AddExpenseActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddExpenseBinding
    // Add this variable at the top of your class (outside onCreate)
    private var selectedImageUri: String? = null

    // Add this launcher variable (outside onCreate)
    private val pickImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let {
            selectedImageUri = it.toString()
            binding.ivPreview.setImageURI(it) // Show the image in your ImageView
        }
    }

    private lateinit var dbHelper: Database
    private var selectedDate = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddExpenseBinding.inflate(layoutInflater)
        setContentView(binding.root)

        dbHelper = Database(this)

        // Initialize date with today's date
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)
        selectedDate = "$year-${month + 1}-$day"
        binding.etDate.setText(selectedDate)

        binding.etDate.setOnClickListener {
            DatePickerDialog(
                this,
                { _, y, m, d ->
                    selectedDate = "$y-${m + 1}-$d"
                    binding.etDate.setText(selectedDate)
                },
                year,
                month,
                day
            ).show()
        }

        binding.btnSaveExpense.setOnClickListener {
            val description = binding.etDescription.text.toString().trim()
            val category = binding.etCategory.text.toString().trim()
            val amountStr = binding.etAmount.text.toString().trim()
            val date = binding.etDate.text.toString().trim()
            val amount = amountStr.toDoubleOrNull()

            // Inside onCreate, wire up the button
            binding.btnPickImage.setOnClickListener {
                pickImageLauncher.launch("image/*") // Opens gallery
            }
//btnSaveExpense click listener
            val success = dbHelper.insertExpense(
                desc = description,
                cat = category,
                note = null,
                date = date,
                startTime = "",
                endTime = "",
                amount = amount?: 0.0,
                imageUri = selectedImageUri // Pass the URI here!
            )

            if (description.isEmpty() || category.isEmpty() || amount == null) {
                Toast.makeText(this, "Please enter valid data", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }



            if (success) {
                val gamification = GamificationManager(this)
                gamification.recordActivity()

                val status = gamification.getBadgeStatus()
                Toast.makeText(this, "Expense Saved! $status", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Save Failed", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
