package com.example.notifications

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.data.db.ReminderEntity

class StudyReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val id = intent.getIntExtra(NotificationHelper.EXTRA_REMINDER_ID, 1001)
        val title = intent.getStringExtra(NotificationHelper.EXTRA_TITLE) ?: "Objectif 20"
        val message = intent.getStringExtra(NotificationHelper.EXTRA_MESSAGE)
            ?: "C'est l'heure de réviser un chapitre !"
        val hour = intent.getIntExtra(NotificationHelper.EXTRA_HOUR, 18)
        val minute = intent.getIntExtra(NotificationHelper.EXTRA_MINUTE, 0)
        val daysMask = intent.getIntExtra(NotificationHelper.EXTRA_DAYS_MASK, 0b0111110)

        NotificationHelper.showReminderNotification(context, id, title, message)

        // Schedule next enabled occurrence
        ReminderScheduler.schedule(
            context,
            ReminderEntity(
                id = id,
                subjectId = "svt",
                title = title,
                message = message,
                hour = hour,
                minute = minute,
                enabled = true,
                daysMask = daysMask
            )
        )
    }
}
