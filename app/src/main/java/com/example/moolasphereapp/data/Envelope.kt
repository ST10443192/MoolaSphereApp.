package com.example.moolasphereapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "envelopes")
data class Envelope(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val totalAllocated: Double,
    val spentAmount: Double
) {
    val remainingAmount: Double
        get() = totalAllocated - spentAmount
}