package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "checklist_progress", primaryKeys = ["chapterId", "itemId"])
data class ChecklistProgressEntity(
    val chapterId: String,
    val itemId: String,
    val isChecked: Boolean,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "quiz_attempts")
data class QuizAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val subjectId: String?,
    val chapterId: String?,
    val modeLabel: String,
    val scoreOn20: Float,
    val totalQuestions: Int,
    val correctCount: Int,
    val durationSeconds: Int,
    val isDailyChallenge: Boolean,
    val isMockExam: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "question_stats")
data class QuestionStatsEntity(
    @PrimaryKey val questionId: String,
    val chapterId: String,
    val subjectId: String,
    val rightCount: Int = 0,
    val wrongCount: Int = 0,
    val lastWasWrong: Boolean = false,
    val lastAttemptAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "flashcard_progress")
data class FlashcardProgressEntity(
    @PrimaryKey val cardId: String,
    val chapterId: String,
    val known: Boolean = false,
    val reviewCount: Int = 0,
    val lastReviewedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "diagram_progress")
data class DiagramProgressEntity(
    @PrimaryKey val diagramId: String,
    val bestScore: Int = 0,
    val totalLabels: Int = 0,
    val attempts: Int = 0,
    val lastAttemptAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "reminders")
data class ReminderEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val subjectId: String,
    val title: String,
    val message: String,
    val hour: Int,
    val minute: Int,
    val enabled: Boolean = true,
    val daysMask: Int = 0b0111110 // Mon..Fri default (bit 0 = Sun, bit 1 = Mon, ... bit 6 = Sat)
)
