package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.QuizConfig
import com.example.data.content.CurriculumRepository
import com.example.data.content.DiagramsCatalog
import com.example.ui.ActiveRoute
import com.example.ui.BottomTab
import com.example.ui.MainViewModel
import com.example.ui.components.DiagramInteractiveScreen
import com.example.ui.screens.ChapterDetailScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.QuizHubScreen
import com.example.ui.screens.QuizSessionScreen
import com.example.ui.screens.QuizSummaryScreen
import com.example.ui.screens.SettingsRemindersScreen
import com.example.ui.screens.SubjectDetailScreen
import com.example.ui.screens.SubjectsScreen
import com.example.ui.theme.Objectif20Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Objectif20Root()
        }
    }
}

@Composable
private fun Objectif20Root(vm: MainViewModel = viewModel()) {
    val prefs by vm.userPrefs.collectAsStateWithLifecycle()
    val systemDark = isSystemInDarkTheme()
    val darkTheme = if (prefs.useSystemTheme) systemDark else prefs.darkMode

    val selectedTab by vm.selectedTab.collectAsStateWithLifecycle()
    val backStack by vm.backStack.collectAsStateWithLifecycle()
    val checklistMap by vm.checklistMap.collectAsStateWithLifecycle()
    val attempts by vm.attempts.collectAsStateWithLifecycle()
    val stats by vm.questionStats.collectAsStateWithLifecycle()
    val flashcardMap by vm.flashcardMap.collectAsStateWithLifecycle()
    val diagramMap by vm.diagramMap.collectAsStateWithLifecycle()
    val reminders by vm.reminders.collectAsStateWithLifecycle()

    val currentRoute = backStack.lastOrNull() ?: ActiveRoute.Root
    val weakCount = stats.count { it.lastWasWrong || it.wrongCount > it.rightCount }

    // System back button handles secondary screens cleanly
    BackHandler(enabled = backStack.size > 1) {
        vm.popBack()
    }

    Objectif20Theme(darkTheme = darkTheme) {
        when (val route = currentRoute) {
            is ActiveRoute.Root -> {
                Scaffold(
                    contentWindowInsets = WindowInsets.safeDrawing,
                    bottomBar = {
                        NavigationBar {
                            BottomTab.entries.forEach { tab ->
                                val selected = selectedTab == tab
                                val icon = when (tab) {
                                    BottomTab.HOME -> if (selected) Icons.Filled.Home else Icons.Outlined.Home
                                    BottomTab.SUBJECTS -> if (selected) Icons.Filled.MenuBook else Icons.Outlined.MenuBook
                                    BottomTab.QUIZ -> if (selected) Icons.Filled.Quiz else Icons.Outlined.Quiz
                                    BottomTab.PROGRESS -> if (selected) Icons.Filled.BarChart else Icons.Outlined.BarChart
                                    BottomTab.SETTINGS -> if (selected) Icons.Filled.NotificationsActive else Icons.Outlined.NotificationsActive
                                }
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { vm.selectTab(tab) },
                                    icon = { Icon(icon, contentDescription = tab.label) },
                                    label = { Text(tab.label, maxLines = 1) },
                                    modifier = Modifier.testTag("nav_${tab.name.lowercase()}")
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        when (selectedTab) {
                            BottomTab.HOME -> HomeScreen(
                                prefs = prefs,
                                dailyDoneToday = vm.isDailyDoneToday(),
                                attempts = attempts,
                                stats = stats,
                                checklistMap = checklistMap,
                                onStartDaily = { vm.startDailyChallenge() },
                                onStartWeakPoints = { vm.startWeakPointsQuiz() },
                                onStartTraps = { vm.startTrapQuiz() },
                                onStartMockExam = { vm.startMockExam("svt", 15) },
                                onOpenSubject = { vm.navigateTo(ActiveRoute.SubjectDetail(it)) },
                                onOpenReminders = { vm.selectTab(BottomTab.SETTINGS) }
                            )
                            BottomTab.SUBJECTS -> SubjectsScreen(
                                checklistMap = checklistMap,
                                onSelectSubject = { vm.navigateTo(ActiveRoute.SubjectDetail(it)) }
                            )
                            BottomTab.QUIZ -> QuizHubScreen(
                                weakCount = weakCount,
                                onStartQuiz = { vm.startQuiz(it) },
                                onStartDaily = { vm.startDailyChallenge() },
                                onStartWeakPoints = { vm.startWeakPointsQuiz() },
                                onStartTraps = { vm.startTrapQuiz() },
                                onStartMockExam = { sid, mins -> vm.startMockExam(sid, mins) }
                            )
                            BottomTab.PROGRESS -> ProgressScreen(
                                prefs = prefs,
                                attempts = attempts,
                                stats = stats,
                                onStartWeakPoints = { vm.startWeakPointsQuiz() }
                            )
                            BottomTab.SETTINGS -> SettingsRemindersScreen(
                                prefs = prefs,
                                darkThemeEffective = darkTheme,
                                reminders = reminders,
                                onToggleDarkMode = { vm.setDarkMode(it) },
                                onUpdateName = { vm.setStudentName(it) },
                                onUpdateTarget = { vm.setTargetGrade(it) },
                                onAddReminder = { sid, h, m, mask -> vm.addReminder(sid, h, m, mask) },
                                onToggleReminder = { rem, en -> vm.toggleReminder(rem, en) },
                                onDeleteReminder = { vm.deleteReminder(it) },
                                onResetProgress = { vm.resetAllProgress() }
                            )
                        }
                    }
                }
            }

            is ActiveRoute.SubjectDetail -> {
                val subject = CurriculumRepository.subjectById(route.subjectId)
                if (subject != null) {
                    SubjectDetailScreen(
                        subject = subject,
                        checklistMap = checklistMap,
                        onBack = { vm.popBack() },
                        onOpenChapter = { vm.navigateTo(ActiveRoute.ChapterDetail(it)) },
                        onStartSubjectQuiz = {
                            vm.startQuiz(
                                QuizConfig(
                                    title = "Quiz : ${subject.name}",
                                    subjectId = subject.id,
                                    questionCount = 10,
                                    modeLabel = "Par matière"
                                )
                            )
                        },
                        onStartSubjectTraps = { vm.startTrapQuiz(subject.id) }
                    )
                } else {
                    vm.popBack()
                }
            }

            is ActiveRoute.ChapterDetail -> {
                val chapter = CurriculumRepository.chapterById(route.chapterId)
                if (chapter != null) {
                    ChapterDetailScreen(
                        chapter = chapter,
                        initialTab = route.initialTab,
                        checklistMap = checklistMap,
                        flashcardMap = flashcardMap,
                        diagramMap = diagramMap,
                        onBack = { vm.popBack() },
                        onToggleCheck = { itemId, checked -> vm.toggleChecklist(chapter.id, itemId, checked) },
                        onSetFlashcardKnown = { cardId, known -> vm.setFlashcardKnown(cardId, chapter.id, known) },
                        onOpenDiagram = { vm.navigateTo(ActiveRoute.DiagramViewer(it)) },
                        onStartChapterQuiz = {
                            vm.startQuiz(
                                QuizConfig(
                                    title = chapter.title,
                                    subjectId = chapter.subjectId,
                                    chapterId = chapter.id,
                                    questionCount = 10,
                                    modeLabel = "Chapitre"
                                )
                            )
                        }
                    )
                } else {
                    vm.popBack()
                }
            }

            is ActiveRoute.DiagramViewer -> {
                val diag = DiagramsCatalog.byId(route.diagramId)
                if (diag != null) {
                    DiagramInteractiveScreen(
                        diagram = diag,
                        bestScore = diagramMap[diag.id]?.bestScore ?: 0,
                        onBack = { vm.popBack() },
                        onSaveScore = { score, total -> vm.saveDiagramScore(diag.id, score, total) }
                    )
                } else {
                    vm.popBack()
                }
            }

            is ActiveRoute.QuizSession -> {
                QuizSessionScreen(
                    config = route.config,
                    questions = route.questions,
                    onAbort = { vm.popBack() },
                    onFinish = { results, dur -> vm.finishQuiz(route.config, results, dur) }
                )
            }

            is ActiveRoute.QuizSummary -> {
                QuizSummaryScreen(
                    config = route.config,
                    results = route.results,
                    scoreOn20 = route.scoreOn20,
                    durationSeconds = route.durationSeconds,
                    onRetryMistakes = { vm.retryMistakes(route) },
                    onClose = { vm.popToRoot() }
                )
            }
        }
    }
}
