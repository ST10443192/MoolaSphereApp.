package com.example.moolasphereapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// Register all your entities here. Room will create a table for each one.
@Database(entities = [Expense::class, Envelope::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun expenseDao(): ExpenseDao
    abstract fun envelopeDao(): EnvelopeDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        // This ensures you only ever have ONE database instance, preventing memory leaks
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "moolasphere_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}