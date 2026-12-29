package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.Objectif20App
import com.example.data.Question
import com.example.data.QuestionResult
import com.example.data.QuizConfig
import com.example.data.UserPreferences
import com.example.data.content.CurriculumRepository
import com.example.data.db.DiagramProgressEntity
import com.example.data.db.FlashcardProgressEntity
import com.example.data.db.QuestionStatsEntity
import com.example.data.db.QuizAttemptEntity
import com.example.data.db.ReminderEntity
import com.example.notifications.ReminderScheduler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class BottomTab(val label: String) {
    HOME("Accueil"),
    SUBJECTS("Matières"),
    QUIZ("Quiz"),
    PROGRESS("Progrès"),
    SETTINGS("Rappels")
}

sealed class ActiveRoute {
    data object Root : ActiveRoute()
    data class SubjectDetail(val subjectId: String) : ActiveRoute()
    data class ChapterDetail(val chapterId: String, val initialTab: Int = 0) : ActiveRoute()
    data class DiagramViewer(val diagramId: String) : ActiveRoute()
    data class QuizSession(val config: QuizConfig, val questions: List<Question>) : ActiveRoute()
    data class QuizSummary(
        val config: QuizConfig,
        val results: List<QuestionResult>,
        val scoreOn20: Float,
        val durationSeconds: Int
    ) : ActiveRoute()
}

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val app = application as Objectif20App
    private val repo = app.repository
    private val prefs = app.prefsManager

    val userPrefs: StateFlow<UserPreferences> = prefs.state
    val checklistMap: StateFlow<Map<String, Boolean>> = repo.checklistMap.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap()
    )
    val attempts: StateFlow<List<QuizAttemptEntity>> = repo.attempts.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )
    val questionStats: StateFlow<List<QuestionStatsEntity>> = repo.questionStats.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )
    val flashcardMap: StateFlow<Map<String, FlashcardProgressEntity>> = repo.flashcardMap.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap()
    )
    val diagramMap: StateFlow<Map<String, DiagramProgressEntity>> = repo.diagramMap.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap()
    )
    val reminders: StateFlow<List<ReminderEntity>> = repo.reminders.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )

    private val _selectedTab = MutableStateFlow(BottomTab.HOME)
    val selectedTab: StateFlow<BottomTab> = _selectedTab.asStateFlow()

    private val _backStack = MutableStateFlow<List<ActiveRoute>>(listOf(ActiveRoute.Root))
    val backStack: StateFlow<List<ActiveRoute>> = _backStack.asStateFlow()

    val currentRoute: ActiveRoute
        get() = _backStack.value.lastOrNull() ?: ActiveRoute.Root

    fun selectTab(tab: BottomTab) {
        _selectedTab.value = tab
        _backStack.value = listOf(ActiveRoute.Root)
    }

    fun navigateTo(route: ActiveRoute) {
        _backStack.value = _backStack.value + route
    }

    fun popBack(): Boolean {
        val current = _backStack.value
        return if (current.size > 1) {
            _backStack.value = current.dropLast(1)
            true
        } else {
            false
        }
    }

    fun popToRoot() {
        _backStack.value = listOf(ActiveRoute.Root)
    }

    fun toggleChecklist(chapterId: String, itemId: String, checked: Boolean) {
        viewModelScope.launch {
            repo.toggleChecklist(chapterId, itemId, checked)
        }
    }

    fun setFlashcardKnown(cardId: String, chapterId: String, known: Boolean) {
        viewModelScope.launch {
            val prev = flashcardMap.value[cardId]?.reviewCount ?: 0
            repo.setFlashcardKnown(cardId, chapterId, known, prev)
        }
    }

    fun saveDiagramScore(diagramId: String, score: Int, total: Int) {
        viewModelScope.launch {
            val existing = diagramMap.value[diagramId]
            repo.saveDiagramResult(
                diagramId = diagramId,
                score = score,
                totalLabels = total,
                prevBest = existing?.bestScore ?: 0,
                prevAttempts = existing?.attempts ?: 0
            )
        }
    }

    fun startQuiz(config: QuizConfig) {
        val questions = repo.selectQuestionsForQuiz(config, questionStats.value)
        if (questions.isNotEmpty()) {
            navigateTo(ActiveRoute.QuizSession(config, questions))
        }
    }

    fun startDailyChallenge() {
        startQuiz(
            QuizConfig(
                title = "Défi du jour",
                questionCount = 10,
                modeLabel = "Défi du jour",
                isDailyChallenge = true
            )
        )
    }

    fun startWeakPointsQuiz() {
        startQuiz(
            QuizConfig(
                title = "Mes points faibles",
                questionCount = 10,
                modeLabel = "Points faibles",
                onlyWeakPoints = true
            )
        )
    }

    fun startTrapQuiz(subjectId: String? = null) {
        startQuiz(
            QuizConfig(
                title = if (subjectId == null) "Questions pièges" else "Pièges — ${CurriculumRepository.subjectById(subjectId)?.shortName ?: ""}",
                subjectId = subjectId,
                questionCount = 10,
                modeLabel = "Questions pièges",
                onlyTraps = true
            )
        )
    }

    fun startMockExam(subjectId: String? = "svt", minutes: Int = 15) {
        val label = subjectId?.let { CurriculumRepository.subjectById(it)?.name } ?: "Multi-matières"
        startQuiz(
            QuizConfig(
                title = "Examen blanc : $label",
                subjectId = subjectId,
                questionCount = if (subjectId == "svt") 12 else 10,
                timedMinutes = minutes,
                modeLabel = "Examen blanc",
                isMockExam = true
            )
        )
    }

    fun finishQuiz(config: QuizConfig, results: List<QuestionResult>, durationSeconds: Int) {
        viewModelScope.launch {
            val scoreOn20 = repo.recordQuizSession(config, results, durationSeconds)
            val newStack = _backStack.value.dropLast(1) + ActiveRoute.QuizSummary(
                config = config,
                results = results,
                scoreOn20 = scoreOn20,
                durationSeconds = durationSeconds
            )
            _backStack.value = newStack
        }
    }

    fun retryMistakes(previousSummary: ActiveRoute.QuizSummary) {
        val wrongIds = previousSummary.results.filter { !it.isCorrect }.map { it.question.id }
        if (wrongIds.isEmpty()) return
        val config = previousSummary.config.copy(
            title = "Correction des erreurs",
            modeLabel = "Reprise",
            specificQuestionIds = wrongIds,
            timedMinutes = null,
            isDailyChallenge = false,
            isMockExam = false
        )
        startQuiz(config)
    }

    fun setDarkMode(enabled: Boolean) {
        prefs.setDarkMode(enabled)
    }

    fun setStudentName(name: String) {
        prefs.setStudentName(name)
    }

    fun setTargetGrade(target: Int) {
        prefs.setTargetGrade(target)
    }

    fun isDailyDoneToday(): Boolean = prefs.isDailyDoneToday()

    fun addReminder(subjectId: String, hour: Int, minute: Int, daysMask: Int) {
        viewModelScope.launch {
            val subjectName = CurriculumRepository.subjectById(subjectId)?.shortName ?: "Tes cours"
            val reminder = ReminderEntity(
                subjectId = subjectId,
                title = "Objectif 20 — Rappel $subjectName",
                message = "Prends 10 minutes pour réviser $subjectName (4ème BF) !",
                hour = hour,
                minute = minute,
                enabled = true,
                daysMask = daysMask
            )
            val id = repo.insertReminder(reminder).toInt()
            ReminderScheduler.schedule(app, reminder.copy(id = id))
        }
    }

    fun toggleReminder(reminder: ReminderEntity, enabled: Boolean) {
        viewModelScope.launch {
            val updated = reminder.copy(enabled = enabled)
            repo.updateReminder(updated)
            if (enabled) {
                ReminderScheduler.schedule(app, updated)
            } else {
                ReminderScheduler.cancel(app, updated.id)
            }
        }
    }

    fun deleteReminder(reminder: ReminderEntity) {
        viewModelScope.launch {
            ReminderScheduler.cancel(app, reminder.id)
            repo.deleteReminder(reminder)
        }
    }

    fun resetAllProgress() {
        viewModelScope.launch {
            repo.resetAllProgress()
        }
    }
}
