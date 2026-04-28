package com.example.moolasphereapp.data

//@Entity(tableName = "debts")
data class Debt(
    //@PrimaryKey(autoGenerate = true) val id: Int = 0,
    val debtorName: String,
    val amount: Double,
    val isSettled: Boolean = false
)