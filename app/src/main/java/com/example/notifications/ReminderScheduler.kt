package com.example.notifications

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import com.example.data.db.ReminderEntity
import java.util.Calendar

object ReminderScheduler {

    fun schedule(context: Context, reminder: ReminderEntity) {
        if (!reminder.enabled) {
            cancel(context, reminder.id)
            return
        }
        val nextTrigger = computeNextTriggerMillis(reminder.hour, reminder.minute, reminder.daysMask)
            ?: return

        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
        val intent = Intent(context, StudyReminderReceiver::class.java).apply {
            putExtra(NotificationHelper.EXTRA_REMINDER_ID, reminder.id)
            putExtra(NotificationHelper.EXTRA_TITLE, reminder.title)
            putExtra(NotificationHelper.EXTRA_MESSAGE, reminder.message)
            putExtra(NotificationHelper.EXTRA_HOUR, reminder.hour)
            putExtra(NotificationHelper.EXTRA_MINUTE, reminder.minute)
            putExtra(NotificationHelper.EXTRA_DAYS_MASK, reminder.daysMask)
        }
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            reminder.id,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        try {
            alarmManager.setAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                nextTrigger,
                pendingIntent
            )
        } catch (_: SecurityException) {
            // Gracefully ignore if OS forbids alarm scheduling
        }
    }

    fun cancel(context: Context, reminderId: Int) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
        val intent = Intent(context, StudyReminderReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            reminderId,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        alarmManager.cancel(pendingIntent)
    }

    private fun computeNextTriggerMillis(hour: Int, minute: Int, daysMask: Int): Long? {
        if (daysMask == 0) return null
        val now = Calendar.getInstance()
        val candidate = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        for (offset in 0..7) {
            if (offset > 0) {
                candidate.add(Calendar.DAY_OF_YEAR, 1)
            }
            val dayBit = candidate.get(Calendar.DAY_OF_WEEK) - 1 // 0=Sun..6=Sat
            val isAllowedDay = (daysMask and (1 shl dayBit)) != 0
            if (isAllowedDay && candidate.timeInMillis > now.timeInMillis + 15_000L) {
                return candidate.timeInMillis
            }
        }
        return null
    }

    fun dayBitLabel(bit: Int): String = when (bit) {
        0 -> "D"
        1 -> "L"
        2 -> "M"
        3 -> "Me"
        4 -> "J"
        5 -> "V"
        6 -> "S"
        else -> ""
    }
}
