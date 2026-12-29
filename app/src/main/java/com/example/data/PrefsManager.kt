package com.example.data

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

data class UserPreferences(
    val darkMode: Boolean = false,
    val useSystemTheme: Boolean = true,
    val streakDays: Int = 0,
    val bestStreakDays: Int = 0,
    val lastDailyDate: String = "",
    val targetGrade: Int = 20,
    val studentName: String = "Élève de 4ème"
)

class PrefsManager(context: Context) {
    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences("objectif20_prefs", Context.MODE_PRIVATE)

    private val _state = MutableStateFlow(load())
    val state: StateFlow<UserPreferences> = _state.asStateFlow()

    private fun load(): UserPreferences = UserPreferences(
        darkMode = prefs.getBoolean(KEY_DARK_MODE, false),
        useSystemTheme = prefs.getBoolean(KEY_USE_SYSTEM, true),
        streakDays = prefs.getInt(KEY_STREAK, 0),
        bestStreakDays = prefs.getInt(KEY_BEST_STREAK, 0),
        lastDailyDate = prefs.getString(KEY_LAST_DAILY, "") ?: "",
        targetGrade = prefs.getInt(KEY_TARGET_GRADE, 20),
        studentName = prefs.getString(KEY_STUDENT_NAME, "Élève de 4ème") ?: "Élève de 4ème"
    )

    fun setDarkMode(enabled: Boolean) {
        prefs.edit()
            .putBoolean(KEY_USE_SYSTEM, false)
            .putBoolean(KEY_DARK_MODE, enabled)
            .apply()
        _state.value = load()
    }

    fun setStudentName(name: String) {
        val clean = name.trim().ifBlank { "Élève de 4ème" }
        prefs.edit().putString(KEY_STUDENT_NAME, clean).apply()
        _state.value = load()
    }

    fun setTargetGrade(target: Int) {
        prefs.edit().putInt(KEY_TARGET_GRADE, target.coerceIn(10, 20)).apply()
        _state.value = load()
    }

    fun recordDailyChallengeCompleted() {
        val today = todayKey()
        val last = prefs.getString(KEY_LAST_DAILY, "") ?: ""
        if (last == today) return

        val yesterday = yesterdayKey()
        val currentStreak = prefs.getInt(KEY_STREAK, 0)
        val newStreak = if (last == yesterday) currentStreak + 1 else 1
        val best = maxOf(prefs.getInt(KEY_BEST_STREAK, 0), newStreak)

        prefs.edit()
            .putString(KEY_LAST_DAILY, today)
            .putInt(KEY_STREAK, newStreak)
            .putInt(KEY_BEST_STREAK, best)
            .apply()
        _state.value = load()
    }

    fun isDailyDoneToday(): Boolean = _state.value.lastDailyDate == todayKey()

    fun resetStreak() {
        prefs.edit()
            .putInt(KEY_STREAK, 0)
            .putString(KEY_LAST_DAILY, "")
            .apply()
        _state.value = load()
    }

    private fun todayKey(): String = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    private fun yesterdayKey(): String {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -1)
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(cal.time)
    }

    companion object {
        private const val KEY_DARK_MODE = "dark_mode"
        private const val KEY_USE_SYSTEM = "use_system"
        private const val KEY_STREAK = "streak_days"
        private const val KEY_BEST_STREAK = "best_streak_days"
        private const val KEY_LAST_DAILY = "last_daily_date"
        private const val KEY_TARGET_GRADE = "target_grade"
        private const val KEY_STUDENT_NAME = "student_name"
    }
}
