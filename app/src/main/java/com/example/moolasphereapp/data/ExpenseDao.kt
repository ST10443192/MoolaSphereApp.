package com.example.moolasphereapp.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface ExpenseDao {
    @Insert
    suspend fun insertExpense(expense: Expense)

    @Delete
    suspend fun deleteExpense(expense: Expense)

    @Query("SELECT * FROM expenses ORDER BY date DESC")
    suspend fun getAllExpenses(): List<Expense>

    @Query("SELECT category, SUM(amount) as total FROM expenses GROUP BY category")
    suspend fun getTotalsPerCategory(): List<CategoryTotal>
}

data class CategoryTotal(
    val category: String,
    val total: Double
)
