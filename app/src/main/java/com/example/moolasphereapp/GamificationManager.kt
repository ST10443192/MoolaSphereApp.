package com.example.moolasphereapp

import android.content.Context
import java.util.Calendar

class GamificationManager(context: Context) {
    private val prefs = context.getSharedPreferences("GamificationPrefs", Context.MODE_PRIVATE)

    // Check if user has logged/saved today
    fun recordActivity() {
        val today = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
        val lastActivity = prefs.getInt("last_activity_day", -1)

        if (today != lastActivity) {
            // New day: increment streak
            val currentStreak = prefs.getInt("streak", 0)
            prefs.edit().putInt("streak", currentStreak + 1)
                .putInt("last_activity_day", today)
                .apply()
        }
    }

    fun getStreak(): Int {
        return prefs.getInt("streak", 0)
    }

    fun getBadgeStatus(): String {
        val streak = getStreak()
        return when {
            streak >= 7 -> "7-Day Saving Legend! "
            streak >= 3 -> "Consistency Pro "
            else -> "Keep saving!"
        }
    }
}