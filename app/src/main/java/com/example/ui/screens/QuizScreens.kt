package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.Difficulty
import com.example.data.Question
import com.example.data.QuestionResult
import com.example.data.QuestionType
import com.example.data.QuizConfig
import com.example.data.content.CurriculumRepository
import com.example.data.formatScore
import com.example.data.frenchGradeLabel
import com.example.ui.components.StatusPill
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TrapPurple
import kotlinx.coroutines.delay
import java.text.Normalizer

private fun normalizeFr(text: String): String =
    Normalizer.normalize(text.lowercase(), Normalizer.Form.NFD)
        .replace(Regex("\\p{InCombiningDiacriticalMarks}+"), "")
        .trim()

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun QuizHubScreen(
    weakCount: Int,
    onStartQuiz: (QuizConfig) -> Unit,
    onStartDaily: () -> Unit,
    onStartWeakPoints: () -> Unit,
    onStartTraps: () -> Unit,
    onStartMockExam: (String?, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedSubjectId by remember { mutableStateOf<String?>("svt") }
    var selectedDifficulty by remember { mutableStateOf<Set<Difficulty>>(Difficulty.entries.toSet()) }
    var selectedTypes by remember { mutableStateOf<Set<QuestionType>>(QuestionType.entries.toSet()) }
    var count by remember { mutableIntStateOf(10) }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("Quiz & Examens blancs", style = MaterialTheme.typography.headlineLarge)
                Text(
                    "Choisis un mode spécial ou configure un quiz sur mesure (noté sur 20 avec explications).",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Special quick modes
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    Button(
                        onClick = onStartDaily,
                        modifier = Modifier.weight(1f).testTag("quiz_hub_daily"),
                        shape = RoundedCornerShape(16.dp),
                        contentPadding = PaddingValues(vertical = 14.dp)
                    ) {
                        Icon(Icons.Default.Bolt, null, Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Défi du jour")
                    }
                    OutlinedButton(
                        onClick = onStartWeakPoints,
                        modifier = Modifier.weight(1f).testTag("quiz_hub_weak"),
                        shape = RoundedCornerShape(16.dp),
                        contentPadding = PaddingValues(vertical = 14.dp)
                    ) {
                        Icon(Icons.Default.Psychology, null, Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Points faibles ($weakCount)")
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(
                        onClick = onStartTraps,
                        modifier = Modifier.weight(1f).testTag("quiz_hub_traps"),
                        shape = RoundedCornerShape(16.dp),
                        contentPadding = PaddingValues(vertical = 14.dp)
                    ) {
                        Icon(Icons.Default.WarningAmber, null, tint = TrapPurple, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Questions pièges")
                    }
                    OutlinedButton(
                        onClick = { onStartMockExam(selectedSubjectId, 15) },
                        modifier = Modifier.weight(1f).testTag("quiz_hub_exam"),
                        shape = RoundedCornerShape(16.dp),
                        contentPadding = PaddingValues(vertical = 14.dp)
                    ) {
                        Icon(Icons.Default.Timer, null, Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Examen 15 min")
                    }
                }
            }
        }

        // Custom Quiz Builder
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text("Composer un quiz personnalisé", style = MaterialTheme.typography.titleLarge)

                    Text("Matière", style = MaterialTheme.typography.labelLarge)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        FilterChip(
                            selected = selectedSubjectId == null,
                            onClick = { selectedSubjectId = null },
                            label = { Text("Toutes") }
                        )
                        CurriculumRepository.allSubjects.forEach { subj ->
                            FilterChip(
                                selected = selectedSubjectId == subj.id,
                                onClick = { selectedSubjectId = subj.id },
                                label = { Text(subj.shortName) }
                            )
                        }
                    }

                    Text("Difficulté", style = MaterialTheme.typography.labelLarge)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Difficulty.entries.forEach { diff ->
                            val active = diff in selectedDifficulty
                            FilterChip(
                                selected = active,
                                onClick = {
                                    selectedDifficulty = if (active && selectedDifficulty.size > 1) selectedDifficulty - diff
                                    else selectedDifficulty + diff
                                },
                                label = { Text(diff.label) }
                            )
                        }
                    }

                    Text("Types de questions", style = MaterialTheme.typography.labelLarge)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        QuestionType.entries.forEach { qt ->
                            val active = qt in selectedTypes
                            FilterChip(
                                selected = active,
                                onClick = {
                                    selectedTypes = if (active && selectedTypes.size > 1) selectedTypes - qt
                                    else selectedTypes + qt
                                },
                                label = { Text(qt.label) }
                            )
                        }
                    }

                    Text("Nombre de questions", style = MaterialTheme.typography.labelLarge)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(5, 10, 15).forEach { n ->
                            FilterChip(
                                selected = count == n,
                                onClick = { count = n },
                                label = { Text("$n Q") }
                            )
                        }
                    }

                    Button(
                        onClick = {
                            val subjName = selectedSubjectId?.let { CurriculumRepository.subjectById(it)?.name } ?: "Toutes matières"
                            onStartQuiz(
                                QuizConfig(
                                    title = "Quiz : $subjName",
                                    subjectId = selectedSubjectId,
                                    selectedDifficulties = selectedDifficulty,
                                    selectedTypes = selectedTypes,
                                    questionCount = count,
                                    modeLabel = "Personnalisé"
                                )
                            )
                        },
                        modifier = Modifier.fillMaxWidth().testTag("quiz_start_custom_btn"),
                        shape = RoundedCornerShape(16.dp),
                        contentPadding = PaddingValues(vertical = 15.dp)
                    ) {
                        Icon(Icons.Default.PlayArrow, null)
                        Spacer(Modifier.width(8.dp))
                        Text("Démarrer le quiz", style = MaterialTheme.typography.titleSmall)
                    }
                }
            }
        }
        item { Spacer(Modifier.height(10.dp)) }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizSessionScreen(
    config: QuizConfig,
    questions: List<Question>,
    onAbort: () -> Unit,
    onFinish: (List<QuestionResult>, Int) -> Unit
) {
    var currentIndex by remember { mutableIntStateOf(0) }
    val results = remember { mutableStateListOf<QuestionResult>() }
    var elapsedSeconds by remember { mutableIntStateOf(0) }

    // Timer
    LaunchedEffect(config.timedMinutes) {
        while (true) {
            delay(1000)
            elapsedSeconds++
            val limit = config.timedMinutes?.times(60)
            if (limit != null && elapsedSeconds >= limit) {
                onFinish(results.toList(), elapsedSeconds)
                break
            }
        }
    }

    val question = questions[currentIndex.coerceIn(0, questions.lastIndex)]
    var answered by remember(question.id) { mutableStateOf(false) }
    var currentResult by remember(question.id) { mutableStateOf<QuestionResult?>(null) }

    // Per-type interactive state
    var textAnswer by remember(question.id) { mutableStateOf("") }
    var textChecked by remember(question.id) { mutableStateOf(false) }
    var showEssayModel by remember(question.id) { mutableStateOf(false) }
    val essayCheckedRubric = remember(question.id) { mutableStateMapOf<Int, Boolean>() }

    val shuffledRights = remember(question.id) { question.matchPairs.map { it.right }.shuffled() }
    var selectedLeftIdx by remember(question.id) { mutableStateOf<Int?>(null) }
    val matchedPairs = remember(question.id) { mutableStateMapOf<Int, String>() }

    val timeRemaining = config.timedMinutes?.let { (it * 60 - elapsedSeconds).coerceAtLeast(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(config.title, style = MaterialTheme.typography.titleMedium, maxLines = 1)
                        Text(
                            "Question ${currentIndex + 1} / ${questions.size}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onAbort, modifier = Modifier.testTag("quiz_close_btn")) {
                        Icon(Icons.Default.Close, contentDescription = "Quitter le quiz")
                    }
                },
                actions = {
                    if (timeRemaining != null) {
                        val m = timeRemaining / 60
                        val s = timeRemaining % 60
                        StatusPill(
                            text = String.format("%02d:%02d", m, s),
                            containerColor = if (timeRemaining < 60) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.tertiaryContainer,
                            contentColor = if (timeRemaining < 60) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.padding(end = 12.dp)
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            LinearProgressIndicator(
                progress = { (currentIndex + 1).toFloat() / questions.size },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(7.dp)
                    .clip(RoundedCornerShape(999.dp))
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                StatusPill(
                    text = question.type.label,
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
                StatusPill(
                    text = question.difficulty.label,
                    containerColor = if (question.isTrap || question.difficulty == Difficulty.PIEGE) TrapPurple.copy(alpha = 0.16f)
                    else MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = if (question.isTrap || question.difficulty == Difficulty.PIEGE) TrapPurple
                    else MaterialTheme.colorScheme.onSecondaryContainer
                )
                StatusPill(
                    text = "${formatScore(question.points)} pt${if (question.points > 1f) "s" else ""}",
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                    contentColor = MaterialTheme.colorScheme.onSurface
                )
            }

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
            ) {
                Text(
                    text = question.prompt,
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(18.dp)
                )
            }

            // Type-specific answer widgets
            when (question.type) {
                QuestionType.MCQ, QuestionType.TRUE_FALSE -> {
                    question.options.forEachIndexed { idx, opt ->
                        val isChosen = answered && currentResult?.userAnswerDisplay == opt
                        val isRightOpt = idx == question.correctIndex
                        val bg = when {
                            answered && isRightOpt -> SuccessGreen.copy(alpha = 0.16f)
                            answered && isChosen && !isRightOpt -> MaterialTheme.colorScheme.errorContainer
                            else -> MaterialTheme.colorScheme.surfaceContainerLow
                        }
                        val borderCol = when {
                            answered && isRightOpt -> SuccessGreen
                            answered && isChosen && !isRightOpt -> MaterialTheme.colorScheme.error
                            else -> MaterialTheme.colorScheme.outlineVariant
                        }
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = bg,
                            border = BorderStroke(1.5.dp, borderCol),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = !answered) {
                                    val correct = idx == question.correctIndex
                                    val res = QuestionResult(
                                        question = question,
                                        userAnswerDisplay = opt,
                                        isCorrect = correct,
                                        pointsEarned = if (correct) question.points else 0f,
                                        maxPoints = question.points
                                    )
                                    currentResult = res
                                    results.add(res)
                                    answered = true
                                }
                                .testTag("quiz_option_$idx")
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    opt,
                                    style = MaterialTheme.typography.bodyLarge,
                                    modifier = Modifier.weight(1f)
                                )
                                if (answered && isRightOpt) {
                                    Icon(Icons.Default.CheckCircle, null, tint = SuccessGreen)
                                } else if (answered && isChosen) {
                                    Icon(Icons.Default.Close, null, tint = MaterialTheme.colorScheme.error)
                                }
                            }
                        }
                    }
                }

                QuestionType.TEXT_INPUT -> {
                    OutlinedTextField(
                        value = textAnswer,
                        onValueChange = { if (!answered) textAnswer = it },
                        label = { Text("Écris ta réponse") },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("quiz_text_input")
                    )
                    if (!textChecked) {
                        Button(
                            onClick = { textChecked = true },
                            enabled = textAnswer.isNotBlank(),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Vérifier par mots-clés")
                        }
                    } else if (!answered) {
                        val normUser = normalizeFr(textAnswer)
                        val hits = question.keywords.count { normUser.contains(normalizeFr(it)) }
                        val autoCorrect = hits >= 1 && (question.keywords.size <= 2 || hits >= 2)
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    if (autoCorrect) "Détection auto : bonne piste ! ($hits mot(s)-clé(s) trouvé(s))"
                                    else "Détection auto : vérifie avec le corrigé modèle ci-dessous.",
                                    style = MaterialTheme.typography.labelLarge
                                )
                                Text("Réponse modèle : ${question.modelAnswer}", style = MaterialTheme.typography.bodyMedium)
                                Text("Valide honnêtement ta réponse :", style = MaterialTheme.typography.labelMedium)
                                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                                    OutlinedButton(
                                        onClick = {
                                            val res = QuestionResult(question, textAnswer, false, 0f, question.points)
                                            currentResult = res; results.add(res); answered = true
                                        },
                                        modifier = Modifier.weight(1f)
                                    ) { Text("À revoir") }
                                    Button(
                                        onClick = {
                                            val res = QuestionResult(question, textAnswer, true, question.points, question.points)
                                            currentResult = res; results.add(res); answered = true
                                        },
                                        modifier = Modifier.weight(1f)
                                    ) { Text("Je valide !") }
                                }
                            }
                        }
                    }
                }

                QuestionType.MATCHING -> {
                    Text(
                        "Touche un élément à gauche puis son correspondant à droite :",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    question.matchPairs.forEachIndexed { leftIdx, pair ->
                        val active = selectedLeftIdx == leftIdx
                        val assigned = matchedPairs[leftIdx]
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (active) MaterialTheme.colorScheme.primaryContainer
                            else if (assigned != null) MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f)
                            else MaterialTheme.colorScheme.surfaceContainerLow,
                            border = BorderStroke(1.dp, if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = !answered) { selectedLeftIdx = leftIdx }
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(pair.left, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                                Text(assigned ?: "Choisir →", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                    if (selectedLeftIdx != null && !answered) {
                        Text("Sélectionne la bonne correspondance :", style = MaterialTheme.typography.labelMedium)
                        shuffledRights.forEach { rightOption ->
                            OutlinedButton(
                                onClick = {
                                    selectedLeftIdx?.let { li ->
                                        matchedPairs[li] = rightOption
                                        selectedLeftIdx = null
                                    }
                                },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(rightOption, textAlign = TextAlign.Center)
                            }
                        }
                    }
                    if (!answered && matchedPairs.size == question.matchPairs.size) {
                        Button(
                            onClick = {
                                val good = question.matchPairs.indices.count { matchedPairs[it] == question.matchPairs[it].right }
                                val earned = (good.toFloat() / question.matchPairs.size) * question.points
                                val res = QuestionResult(
                                    question = question,
                                    userAnswerDisplay = "$good/${question.matchPairs.size} paires correctes",
                                    isCorrect = good == question.matchPairs.size,
                                    pointsEarned = earned,
                                    maxPoints = question.points
                                )
                                currentResult = res; results.add(res); answered = true
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Valider mes associations")
                        }
                    }
                }

                QuestionType.ESSAY -> {
                    OutlinedTextField(
                        value = textAnswer,
                        onValueChange = { textAnswer = it },
                        label = { Text("Rédige ta réponse (ou brouillon)") },
                        minLines = 4,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (!showEssayModel) {
                        Button(onClick = { showEssayModel = true }, modifier = Modifier.fillMaxWidth()) {
                            Text("Afficher le corrigé modèle & ma grille de note")
                        }
                    } else if (!answered) {
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f))
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("Corrigé modèle :", style = MaterialTheme.typography.titleSmall)
                                Text(question.modelAnswer, style = MaterialTheme.typography.bodySmall)
                                HorizontalDivider()
                                Text("Auto-évaluation (coche les critères réussis) :", style = MaterialTheme.typography.labelLarge)
                                question.rubric.forEachIndexed { idx, crit ->
                                    val c = essayCheckedRubric[idx] == true
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.fillMaxWidth().clickable { essayCheckedRubric[idx] = !c }
                                    ) {
                                        Checkbox(checked = c, onCheckedChange = { essayCheckedRubric[idx] = it })
                                        Column {
                                            Text("${crit.code} — ${crit.title} (${formatScore(crit.maxPoints)} pt)", style = MaterialTheme.typography.labelMedium)
                                            Text(crit.indicator, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        }
                                    }
                                }
                                Button(
                                    onClick = {
                                        val earned = question.rubric.indices.sumOf {
                                            if (essayCheckedRubric[it] == true) question.rubric[it].maxPoints.toDouble() else 0.0
                                        }.toFloat().coerceAtMost(question.points)
                                        val isOk = earned >= question.points * 0.6f
                                        val res = QuestionResult(
                                            question = question,
                                            userAnswerDisplay = "${formatScore(earned)}/${formatScore(question.points)} (auto-évalué)",
                                            isCorrect = isOk,
                                            pointsEarned = earned,
                                            maxPoints = question.points
                                        )
                                        currentResult = res; results.add(res); answered = true
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("Enregistrer ma note")
                                }
                            }
                        }
                    }
                }
            }

            // Feedback card after answer
            AnimatedVisibility(visible = answered && currentResult != null) {
                currentResult?.let { res ->
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (res.isCorrect) SuccessGreen.copy(alpha = 0.14f)
                            else MaterialTheme.colorScheme.errorContainer
                        ),
                        border = BorderStroke(1.dp, if (res.isCorrect) SuccessGreen else MaterialTheme.colorScheme.error)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                if (res.isCorrect) "Bravo ! +${formatScore(res.pointsEarned)} pt"
                                else "À retenir ! (+${formatScore(res.pointsEarned)} / ${formatScore(res.maxPoints)} pt)",
                                style = MaterialTheme.typography.titleMedium,
                                color = if (res.isCorrect) SuccessGreen else MaterialTheme.colorScheme.error
                            )
                            Text(question.explanation, style = MaterialTheme.typography.bodyMedium)
                            if (question.trapExplanation != null) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = TrapPurple.copy(alpha = 0.14f)
                                ) {
                                    Text(
                                        "Piège expliqué : ${question.trapExplanation}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = TrapPurple,
                                        modifier = Modifier.padding(10.dp)
                                    )
                                }
                            }
                            Button(
                                onClick = {
                                    if (currentIndex < questions.lastIndex) {
                                        currentIndex++
                                    } else {
                                        onFinish(results.toList(), elapsedSeconds)
                                    }
                                },
                                modifier = Modifier.fillMaxWidth().testTag("quiz_next_btn"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text(if (currentIndex < questions.lastIndex) "Question suivante" else "Voir ma note sur 20")
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizSummaryScreen(
    config: QuizConfig,
    results: List<QuestionResult>,
    scoreOn20: Float,
    durationSeconds: Int,
    onRetryMistakes: () -> Unit,
    onClose: () -> Unit
) {
    val wrongCount = results.count { !it.isCorrect }
    val mins = durationSeconds / 60
    val secs = durationSeconds % 60

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Résultat du quiz") },
                navigationIcon = {
                    IconButton(onClick = onClose, modifier = Modifier.testTag("summary_close_btn")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Terminer")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(config.title, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onPrimaryContainer)
                        Text(
                            "${formatScore(scoreOn20)} / 20",
                            style = MaterialTheme.typography.displayLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            frenchGradeLabel(scoreOn20),
                            style = MaterialTheme.typography.titleMedium,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            "${results.count { it.isCorrect }}/${results.size} réussies • Durée : ${mins}m ${secs}s",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                        )
                    }
                }
            }

            if (wrongCount > 0) {
                item {
                    Button(
                        onClick = onRetryMistakes,
                        modifier = Modifier.fillMaxWidth().testTag("summary_retry_mistakes_btn"),
                        shape = RoundedCornerShape(16.dp),
                        contentPadding = PaddingValues(vertical = 14.dp)
                    ) {
                        Icon(Icons.Default.Refresh, null)
                        Spacer(Modifier.width(8.dp))
                        Text("Refaire mes $wrongCount erreur${if (wrongCount > 1) "s" else ""}")
                    }
                }
            }

            item {
                OutlinedButton(
                    onClick = onClose,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text("Retour à l'accueil")
                }
            }

            item {
                Text("Correction détaillée", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(top = 6.dp))
            }

            items(results) { res ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (res.isCorrect) SuccessGreen.copy(alpha = 0.08f)
                        else MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.55f)
                    )
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Icon(
                                if (res.isCorrect) Icons.Default.CheckCircle else Icons.Default.Close,
                                null,
                                tint = if (res.isCorrect) SuccessGreen else MaterialTheme.colorScheme.error,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                "${formatScore(res.pointsEarned)}/${formatScore(res.maxPoints)} pt",
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                        Text(res.question.prompt, style = MaterialTheme.typography.titleSmall)
                        Text("Ta réponse : ${res.userAnswerDisplay}", style = MaterialTheme.typography.bodySmall)
                        Text(res.question.explanation, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}
