package com.example.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {
    // Checklist
    @Query("SELECT * FROM checklist_progress")
    fun observeAllChecklist(): Flow<List<ChecklistProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertChecklist(entity: ChecklistProgressEntity)

    // Quiz attempts
    @Query("SELECT * FROM quiz_attempts ORDER BY timestamp DESC")
    fun observeAllAttempts(): Flow<List<QuizAttemptEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAttempt(attempt: QuizAttemptEntity): Long

    @Query("DELETE FROM quiz_attempts")
    suspend fun clearAttempts()

    // Question stats (weak points)
    @Query("SELECT * FROM question_stats")
    fun observeAllQuestionStats(): Flow<List<QuestionStatsEntity>>

    @Query("SELECT * FROM question_stats WHERE questionId = :questionId LIMIT 1")
    suspend fun getQuestionStats(questionId: String): QuestionStatsEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertQuestionStats(stats: QuestionStatsEntity)

    @Query("DELETE FROM question_stats")
    suspend fun clearQuestionStats()

    // Flashcards
    @Query("SELECT * FROM flashcard_progress")
    fun observeAllFlashcards(): Flow<List<FlashcardProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertFlashcard(entity: FlashcardProgressEntity)

    // Diagrams
    @Query("SELECT * FROM diagram_progress")
    fun observeAllDiagrams(): Flow<List<DiagramProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDiagram(entity: DiagramProgressEntity)

    // Reminders
    @Query("SELECT * FROM reminders ORDER BY hour ASC, minute ASC")
    fun observeReminders(): Flow<List<ReminderEntity>>

    @Query("SELECT * FROM reminders WHERE enabled = 1")
    suspend fun getEnabledReminders(): List<ReminderEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReminder(reminder: ReminderEntity): Long

    @Update
    suspend fun updateReminder(reminder: ReminderEntity)

    @Delete
    suspend fun deleteReminder(reminder: ReminderEntity)

    @Query("DELETE FROM checklist_progress")
    suspend fun clearChecklist()

    @Query("DELETE FROM flashcard_progress")
    suspend fun clearFlashcards()

    @Query("DELETE FROM diagram_progress")
    suspend fun clearDiagrams()
}
