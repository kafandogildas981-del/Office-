package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Draw
import androidx.compose.material.icons.filled.Flip
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.Chapter
import com.example.data.content.CurriculumRepository
import com.example.data.content.DiagramsCatalog
import com.example.data.db.DiagramProgressEntity
import com.example.data.db.FlashcardProgressEntity
import com.example.data.formatScore
import com.example.ui.components.StatusPill
import com.example.ui.theme.SuccessGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChapterDetailScreen(
    chapter: Chapter,
    initialTab: Int,
    checklistMap: Map<String, Boolean>,
    flashcardMap: Map<String, FlashcardProgressEntity>,
    diagramMap: Map<String, DiagramProgressEntity>,
    onBack: () -> Unit,
    onToggleCheck: (itemId: String, checked: Boolean) -> Unit,
    onSetFlashcardKnown: (cardId: String, known: Boolean) -> Unit,
    onOpenDiagram: (diagramId: String) -> Unit,
    onStartChapterQuiz: () -> Unit
) {
    val tabs = remember(chapter.id) {
        buildList {
            add("À voir")
            add("Résumé")
            add("Définitions")
            add("Cartes")
            if (chapter.diagramIds.isNotEmpty()) add("Schémas")
            add("Quiz")
        }
    }
    var selectedTab by remember { mutableIntStateOf(initialTab.coerceIn(0, tabs.lastIndex)) }
    val accent = CurriculumRepository.subjectById(chapter.subjectId)?.accentColor ?: MaterialTheme.colorScheme.primary

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(chapter.title, style = MaterialTheme.typography.titleMedium, maxLines = 1)
                        Text(
                            "${chapter.numberLabel} • ${if (chapter.fromPdf) "PDF M. Nabaloum" else "Programme officiel BF"}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("chapter_back_btn")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Retour")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            ScrollableTabRow(selectedTabIndex = selectedTab, edgePadding = 12.dp) {
                tabs.forEachIndexed { idx, label ->
                    Tab(
                        selected = selectedTab == idx,
                        onClick = { selectedTab = idx },
                        text = { Text(label) },
                        modifier = Modifier.testTag("chapter_tab_$idx")
                    )
                }
            }

            when (tabs[selectedTab]) {
                "À voir" -> StudyPointsTab(chapter, checklistMap, accent, onToggleCheck)
                "Résumé" -> SummaryTab(chapter, accent)
                "Définitions" -> DefinitionsTab(chapter, accent)
                "Cartes" -> FlashcardsTab(chapter, flashcardMap, onSetFlashcardKnown)
                "Schémas" -> DiagramsTab(chapter, diagramMap, onOpenDiagram)
                "Quiz" -> ChapterQuizTab(chapter, accent, onStartChapterQuiz)
            }
        }
    }
}

@Composable
private fun StudyPointsTab(
    chapter: Chapter,
    checklistMap: Map<String, Boolean>,
    accent: androidx.compose.ui.graphics.Color,
    onToggleCheck: (String, Boolean) -> Unit
) {
    val done = chapter.studyPoints.count { checklistMap["${chapter.id}:${it.id}"] == true }
    val total = chapter.studyPoints.size
    val frac = if (total > 0) done.toFloat() / total else 0f

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.12f))
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        "Progression : $done / $total points maîtrisés (${(frac * 100).toInt()} %)",
                        style = MaterialTheme.typography.titleSmall,
                        color = accent
                    )
                    LinearProgressIndicator(
                        progress = { frac },
                        color = accent,
                        trackColor = accent.copy(alpha = 0.2f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(999.dp))
                    )
                }
            }
        }

        items(chapter.studyPoints, key = { it.id }) { point ->
            val checked = checklistMap["${chapter.id}:${point.id}"] == true
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = if (checked) SuccessGreen.copy(alpha = 0.10f) else MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(1.dp, if (checked) SuccessGreen.copy(alpha = 0.4f) else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onToggleCheck(point.id, !checked) }
                    .testTag("study_point_${point.id}")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = checked,
                        onCheckedChange = { onToggleCheck(point.id, it) }
                    )
                    Text(
                        point.text,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 8.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun SummaryTab(chapter: Chapter, accent: androidx.compose.ui.graphics.Color) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        items(chapter.summarySections) { section ->
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(section.title, style = MaterialTheme.typography.titleMedium, color = accent)
                    section.bullets.forEach { bullet ->
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.Top) {
                            Text("•", color = accent, fontWeight = FontWeight.Bold)
                            Text(bullet, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                    if (section.highlightNote != null) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.tertiaryContainer
                        ) {
                            Text(
                                section.highlightNote,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }
            }
        }

        if (chapter.situations.isNotEmpty()) {
            item {
                Text(
                    "Situations d'intégration officielles (barème C1/C2/C3)",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
            items(chapter.situations, key = { it.id }) { sit ->
                var showAnswer by remember { mutableStateOf(false) }
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text(sit.title, style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
                            StatusPill(
                                text = "/ ${formatScore(sit.totalPoints)} pts",
                                containerColor = MaterialTheme.colorScheme.secondary,
                                contentColor = MaterialTheme.colorScheme.onSecondary
                            )
                        }
                        Text(sit.context, style = MaterialTheme.typography.bodyMedium)
                        sit.tasks.forEach { Text(it, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium) }
                        OutlinedButton(onClick = { showAnswer = !showAnswer }) {
                            Icon(Icons.Default.Visibility, null, Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(if (showAnswer) "Masquer le corrigé & la grille" else "Voir le corrigé & la grille")
                        }
                        AnimatedVisibility(visible = showAnswer) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                HorizontalDivider()
                                Text("Proposition de corrigé :", style = MaterialTheme.typography.labelLarge, color = accent)
                                Text(sit.modelAnswer, style = MaterialTheme.typography.bodySmall)
                                Text("Grille de correction officielle :", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
                                sit.rubric.forEach { c ->
                                    Text(
                                        "${c.code} — ${c.title} (${formatScore(c.maxPoints)} pt) : ${c.indicator}",
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DefinitionsTab(chapter: Chapter, accent: androidx.compose.ui.graphics.Color) {
    var query by remember { mutableStateOf("") }
    val filtered = remember(query, chapter.definitions) {
        if (query.isBlank()) chapter.definitions
        else chapter.definitions.filter {
            it.term.contains(query, ignoreCase = true) || it.definition.contains(query, ignoreCase = true)
        }
    }
    Column(modifier = Modifier.fillMaxSize()) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            placeholder = { Text("Rechercher un mot-clé...") },
            leadingIcon = { Icon(Icons.Default.Search, null) },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = { query = "" }) {
                        Icon(Icons.Default.Close, contentDescription = "Effacer")
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .testTag("definition_search_input")
        )
        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(filtered, key = { it.id }) { def ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(def.term, style = MaterialTheme.typography.titleMedium, color = accent)
                        Text(def.definition, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
            if (filtered.isEmpty()) {
                item {
                    Text(
                        "Aucune définition trouvée pour « $query ».",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(24.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun FlashcardsTab(
    chapter: Chapter,
    flashcardMap: Map<String, FlashcardProgressEntity>,
    onSetKnown: (String, Boolean) -> Unit
) {
    if (chapter.flashcards.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Aucune carte mémoire pour ce chapitre.")
        }
        return
    }
    var index by remember { mutableIntStateOf(0) }
    var flipped by remember { mutableStateOf(false) }
    val card = chapter.flashcards[index.coerceIn(0, chapter.flashcards.lastIndex)]
    val progress = flashcardMap[card.id]
    val rotation by animateFloatAsState(
        targetValue = if (flipped) 180f else 0f,
        animationSpec = tween(300),
        label = "card_flip"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Text(
            "Carte ${index + 1} / ${chapter.flashcards.size}" +
                if (progress?.known == true) " • Maîtrisée ✓" else "",
            style = MaterialTheme.typography.labelLarge,
            color = if (progress?.known == true) SuccessGreen else MaterialTheme.colorScheme.onSurfaceVariant
        )

        Card(
            shape = RoundedCornerShape(26.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (flipped) MaterialTheme.colorScheme.primaryContainer
                else MaterialTheme.colorScheme.surfaceContainerHigh
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .graphicsLayer {
                    rotationY = rotation
                    cameraDistance = 12f * density
                }
                .clickable { flipped = !flipped }
                .testTag("flashcard_surface")
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp)
                    .graphicsLayer { if (rotation > 90f) rotationY = 180f },
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        if (rotation > 90f) "RÉPONSE" else "QUESTION",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = if (rotation > 90f) card.back else card.front,
                        style = MaterialTheme.typography.headlineMedium,
                        textAlign = TextAlign.Center
                    )
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Icon(Icons.Default.Flip, null, Modifier.size(16.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("Touche pour retourner", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(
                onClick = {
                    onSetKnown(card.id, false)
                    flipped = false
                    index = (index + 1) % chapter.flashcards.size
                },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.Default.Close, null, Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("À revoir")
            }
            Button(
                onClick = {
                    onSetKnown(card.id, true)
                    flipped = false
                    index = (index + 1) % chapter.flashcards.size
                },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.Default.Check, null, Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Maîtrisée")
            }
        }
    }
}

@Composable
private fun DiagramsTab(
    chapter: Chapter,
    diagramMap: Map<String, DiagramProgressEntity>,
    onOpenDiagram: (String) -> Unit
) {
    val diagrams = chapter.diagramIds.mapNotNull { DiagramsCatalog.byId(it) }
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(diagrams, key = { it.id }) { diag ->
            val record = diagramMap[diag.id]?.bestScore ?: 0
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOpenDiagram(diag.id) }
                    .testTag("open_diagram_${diag.id}")
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Icon(Icons.Default.Draw, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(32.dp))
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(diag.title, style = MaterialTheme.typography.titleMedium)
                        Text(diag.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(
                            "${diag.sourcePage} • ${diag.pins.size} légendes • Record : $record/${diag.pins.size}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, null)
                }
            }
        }
    }
}

@Composable
private fun ChapterQuizTab(
    chapter: Chapter,
    accent: androidx.compose.ui.graphics.Color,
    onStartChapterQuiz: () -> Unit
) {
    val questions = remember(chapter.id) { CurriculumRepository.questionsForChapter(chapter.id) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        Text(
            "${questions.size} question${if (questions.size > 1) "s" else ""} disponible${if (questions.size > 1) "s" else ""}",
            style = MaterialTheme.typography.headlineMedium,
            color = accent
        )
        Text(
            "Inclut QCM, Vrai/Faux, réponses écrites, correspondances et questions pièges avec explications détaillées et note sur 20.",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Button(
            onClick = onStartChapterQuiz,
            enabled = questions.isNotEmpty(),
            shape = RoundedCornerShape(16.dp),
            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("chapter_start_quiz_btn")
        ) {
            Icon(Icons.Default.PlayArrow, null)
            Spacer(Modifier.width(8.dp))
            Text("Lancer le quiz du chapitre")
        }
    }
}
