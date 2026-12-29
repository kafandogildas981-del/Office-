package com.example.data

import androidx.compose.ui.graphics.Color

enum class SubjectSource(val label: String) {
    PDF_COMPLET("Cours PDF complet"),
    PROGRAMME_BF("Programme officiel BF")
}

enum class Difficulty(val label: String, val badge: String) {
    FACILE("Facile", "Base"),
    FORT("Fort", "Raisonnement"),
    EXPERT("Expert", "Approfondi"),
    PIEGE("Piège", "Attention")
}

enum class QuestionType(val label: String) {
    MCQ("QCM"),
    TRUE_FALSE("Vrai / Faux"),
    TEXT_INPUT("Réponse écrite"),
    MATCHING("Correspondance"),
    ESSAY("Rédaction / Intégration")
}

data class Subject(
    val id: String,
    val name: String,
    val shortName: String,
    val description: String,
    val source: SubjectSource,
    val sourceNote: String,
    val accentColor: Color,
    val iconKey: String,
    val themes: List<ThemeUnit>
) {
    val allChapters: List<Chapter>
        get() = themes.flatMap { it.chapters }
}

data class ThemeUnit(
    val id: String,
    val title: String,
    val chapters: List<Chapter>
)

data class Chapter(
    val id: String,
    val subjectId: String,
    val themeId: String,
    val numberLabel: String,
    val title: String,
    val subtitle: String,
    val fromPdf: Boolean,
    val isMissingCourse: Boolean = false,
    val studyPoints: List<StudyPoint>,
    val summarySections: List<SummarySection>,
    val definitions: List<DefinitionItem>,
    val flashcards: List<Flashcard>,
    val diagramIds: List<String> = emptyList(),
    val situations: List<IntegrationSituation> = emptyList(),
    val questions: List<Question> = emptyList()
)

data class StudyPoint(
    val id: String,
    val text: String
)

data class SummarySection(
    val title: String,
    val bullets: List<String>,
    val highlightNote: String? = null
)

data class DefinitionItem(
    val id: String,
    val term: String,
    val definition: String,
    val extra: String? = null
)

data class Flashcard(
    val id: String,
    val front: String,
    val back: String,
    val hint: String? = null
)

data class DiagramPin(
    val id: String,
    val number: Int,
    val label: String,
    val hint: String,
    val normX: Float, // 0..1 on diagram canvas
    val normY: Float
)

data class DiagramDef(
    val id: String,
    val title: String,
    val subtitle: String,
    val sourcePage: String,
    val chapterId: String,
    val pins: List<DiagramPin>
)

data class RubricCriterion(
    val code: String,
    val title: String,
    val maxPoints: Float,
    val indicator: String
)

data class IntegrationSituation(
    val id: String,
    val title: String,
    val context: String,
    val tasks: List<String>,
    val totalPoints: Float,
    val modelAnswer: String,
    val rubric: List<RubricCriterion>
)

data class MatchPair(
    val left: String,
    val right: String
)

data class Question(
    val id: String,
    val subjectId: String,
    val chapterId: String,
    val type: QuestionType,
    val difficulty: Difficulty,
    val isTrap: Boolean = false,
    val trapExplanation: String? = null,
    val prompt: String,
    val options: List<String> = emptyList(), // MCQ or TRUE_FALSE
    val correctIndex: Int = 0, // MCQ or TRUE_FALSE (0 = Vrai, 1 = Faux)
    val keywords: List<String> = emptyList(), // TEXT_INPUT
    val modelAnswer: String = "", // TEXT_INPUT or ESSAY
    val matchPairs: List<MatchPair> = emptyList(), // MATCHING
    val rubric: List<RubricCriterion> = emptyList(), // ESSAY
    val points: Float = 2f,
    val explanation: String
)

data class QuizConfig(
    val title: String,
    val subjectId: String? = null,
    val chapterId: String? = null,
    val selectedDifficulties: Set<Difficulty> = Difficulty.entries.toSet(),
    val selectedTypes: Set<QuestionType> = QuestionType.entries.toSet(),
    val questionCount: Int = 10,
    val timedMinutes: Int? = null, // null = untimed
    val modeLabel: String = "Entraînement",
    val onlyWeakPoints: Boolean = false,
    val onlyTraps: Boolean = false,
    val isDailyChallenge: Boolean = false,
    val isMockExam: Boolean = false,
    val specificQuestionIds: List<String>? = null
)

data class QuestionResult(
    val question: Question,
    val userAnswerDisplay: String,
    val isCorrect: Boolean,
    val pointsEarned: Float,
    val maxPoints: Float
)

data class ReminderPreset(
    val subjectId: String,
    val label: String,
    val defaultHour: Int,
    val defaultMinute: Int
)

fun frenchGradeLabel(scoreOn20: Float): String = when {
    scoreOn20 >= 18f -> "Excellent ! Objectif 20 atteint"
    scoreOn20 >= 16f -> "Très Bien — Continue comme ça"
    scoreOn20 >= 14f -> "Bien — Bon niveau"
    scoreOn20 >= 12f -> "Assez Bien — Quelques efforts"
    scoreOn20 >= 10f -> "Passable — À consolider"
    else -> "Insuffisant — Révise les points faibles"
}

fun formatScore(score: Float): String {
    val rounded = (score * 10f).toInt() / 10f
    return if (rounded == rounded.toInt().toFloat()) {
        "${rounded.toInt()}"
    } else {
        String.format("%.1f", rounded).replace('.', ',')
    }
}
