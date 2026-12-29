package com.example.data

import com.example.data.content.CurriculumRepository
import com.example.data.db.AppDao
import com.example.data.db.ChecklistProgressEntity
import com.example.data.db.DiagramProgressEntity
import com.example.data.db.FlashcardProgressEntity
import com.example.data.db.QuestionStatsEntity
import com.example.data.db.QuizAttemptEntity
import com.example.data.db.ReminderEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlin.random.Random

class StudyRepository(
    private val dao: AppDao,
    val prefs: PrefsManager
) {
    val checklistMap: Flow<Map<String, Boolean>> = dao.observeAllChecklist().map { list ->
        list.associate { "${it.chapterId}:${it.itemId}" to it.isChecked }
    }

    val attempts: Flow<List<QuizAttemptEntity>> = dao.observeAllAttempts()

    val questionStats: Flow<List<QuestionStatsEntity>> = dao.observeAllQuestionStats()

    val flashcardMap: Flow<Map<String, FlashcardProgressEntity>> = dao.observeAllFlashcards().map { list ->
        list.associateBy { it.cardId }
    }

    val diagramMap: Flow<Map<String, DiagramProgressEntity>> = dao.observeAllDiagrams().map { list ->
        list.associateBy { it.diagramId }
    }

    val reminders: Flow<List<ReminderEntity>> = dao.observeReminders()

    suspend fun toggleChecklist(chapterId: String, itemId: String, checked: Boolean) {
        dao.upsertChecklist(
            ChecklistProgressEntity(
                chapterId = chapterId,
                itemId = itemId,
                isChecked = checked,
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun setFlashcardKnown(cardId: String, chapterId: String, known: Boolean, prevCount: Int) {
        dao.upsertFlashcard(
            FlashcardProgressEntity(
                cardId = cardId,
                chapterId = chapterId,
                known = known,
                reviewCount = prevCount + 1,
                lastReviewedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun saveDiagramResult(diagramId: String, score: Int, totalLabels: Int, prevBest: Int, prevAttempts: Int) {
        dao.upsertDiagram(
            DiagramProgressEntity(
                diagramId = diagramId,
                bestScore = maxOf(prevBest, score),
                totalLabels = totalLabels,
                attempts = prevAttempts + 1,
                lastAttemptAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun recordQuizSession(
        config: QuizConfig,
        results: List<QuestionResult>,
        durationSeconds: Int
    ): Float {
        val totalMax = results.sumOf { it.maxPoints.toDouble() }.toFloat().coerceAtLeast(1f)
        val totalEarned = results.sumOf { it.pointsEarned.toDouble() }.toFloat()
        val scoreOn20 = ((totalEarned / totalMax) * 20f).coerceIn(0f, 20f)
        val correctCount = results.count { it.isCorrect }

        dao.insertAttempt(
            QuizAttemptEntity(
                title = config.title,
                subjectId = config.subjectId,
                chapterId = config.chapterId,
                modeLabel = config.modeLabel,
                scoreOn20 = scoreOn20,
                totalQuestions = results.size,
                correctCount = correctCount,
                durationSeconds = durationSeconds,
                isDailyChallenge = config.isDailyChallenge,
                isMockExam = config.isMockExam
            )
        )

        val now = System.currentTimeMillis()
        for (res in results) {
            val prev = dao.getQuestionStats(res.question.id)
            dao.upsertQuestionStats(
                QuestionStatsEntity(
                    questionId = res.question.id,
                    chapterId = res.question.chapterId,
                    subjectId = res.question.subjectId,
                    rightCount = (prev?.rightCount ?: 0) + if (res.isCorrect) 1 else 0,
                    wrongCount = (prev?.wrongCount ?: 0) + if (!res.isCorrect) 1 else 0,
                    lastWasWrong = !res.isCorrect,
                    lastAttemptAt = now
                )
            )
        }

        if (config.isDailyChallenge) {
            prefs.recordDailyChallengeCompleted()
        }

        return scoreOn20
    }

    fun selectQuestionsForQuiz(
        config: QuizConfig,
        statsList: List<QuestionStatsEntity>
    ): List<Question> {
        val statsById = statsList.associateBy { it.questionId }

        if (config.specificQuestionIds != null) {
            val idSet = config.specificQuestionIds.toSet()
            return CurriculumRepository.allQuestions.filter { it.id in idSet }
        }

        var pool = CurriculumRepository.allQuestions
        if (config.chapterId != null) {
            pool = pool.filter { it.chapterId == config.chapterId }
        } else if (config.subjectId != null) {
            pool = pool.filter { it.subjectId == config.subjectId }
        }

        if (config.onlyTraps) {
            pool = pool.filter { it.isTrap || it.difficulty == Difficulty.PIEGE }
        } else {
            val byDiff = pool.filter { it.difficulty in config.selectedDifficulties }
            if (byDiff.isNotEmpty()) pool = byDiff
        }

        val byType = pool.filter { it.type in config.selectedTypes }
        if (byType.isNotEmpty()) pool = byType

        if (config.onlyWeakPoints) {
            val weak = pool.filter {
                val st = statsById[it.id]
                st != null && (st.lastWasWrong || st.wrongCount > st.rightCount)
            }
            if (weak.isNotEmpty()) return weak.shuffled().take(config.questionCount)
        }

        // Weighted shuffle so missed questions return more often!
        val weighted = pool.map { q ->
            val st = statsById[q.id]
            val weight = when {
                st == null -> 1.2f
                st.lastWasWrong -> 3.5f
                st.wrongCount > st.rightCount -> 2.6f
                st.wrongCount > 0 -> 1.5f
                else -> 0.7f
            }
            val score = Random.nextFloat() * weight
            q to score
        }.sortedByDescending { it.second }.map { it.first }

        return weighted.take(config.questionCount.coerceAtLeast(1))
    }

    suspend fun insertReminder(reminder: ReminderEntity): Long = dao.insertReminder(reminder)
    suspend fun updateReminder(reminder: ReminderEntity) = dao.updateReminder(reminder)
    suspend fun deleteReminder(reminder: ReminderEntity) = dao.deleteReminder(reminder)

    suspend fun resetAllProgress() {
        dao.clearAttempts()
        dao.clearQuestionStats()
        dao.clearChecklist()
        dao.clearFlashcards()
        dao.clearDiagrams()
        prefs.resetStreak()
    }
}
