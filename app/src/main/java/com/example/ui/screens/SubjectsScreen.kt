package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.Subject
import com.example.data.SubjectSource
import com.example.data.content.CurriculumRepository
import com.example.ui.components.StatusPill
import com.example.ui.components.SubjectIconCircle
import com.example.ui.theme.TrapPurple

@Composable
fun SubjectsScreen(
    checklistMap: Map<String, Boolean>,
    onSelectSubject: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("Matières • 4ème BF", style = MaterialTheme.typography.headlineLarge)
                Text(
                    "SVT est issu de ton PDF complet (M. Nabaloum). Les autres matières suivent le programme officiel APC/API du Burkina Faso.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(Modifier.height(6.dp))
        }

        items(CurriculumRepository.allSubjects, key = { it.id }) { subject ->
            val totalPts = subject.allChapters.sumOf { it.studyPoints.size }
            val donePts = subject.allChapters.sumOf { ch ->
                ch.studyPoints.count { checklistMap["${ch.id}:${it.id}"] == true }
            }
            val frac = if (totalPts > 0) donePts.toFloat() / totalPts else 0f

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                border = BorderStroke(
                    width = 1.dp,
                    color = if (subject.source == SubjectSource.PDF_COMPLET) subject.accentColor.copy(alpha = 0.45f)
                    else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSelectSubject(subject.id) }
                    .testTag("subject_card_${subject.id}")
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        SubjectIconCircle(subject.iconKey, subject.accentColor)
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Text(subject.name, style = MaterialTheme.typography.titleMedium)
                            StatusPill(
                                text = subject.source.label,
                                containerColor = if (subject.source == SubjectSource.PDF_COMPLET)
                                    subject.accentColor.copy(alpha = 0.14f)
                                else MaterialTheme.colorScheme.secondaryContainer,
                                contentColor = if (subject.source == SubjectSource.PDF_COMPLET)
                                    subject.accentColor
                                else MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowForwardIos,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Text(
                        subject.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        LinearProgressIndicator(
                            progress = { frac },
                            color = subject.accentColor,
                            trackColor = subject.accentColor.copy(alpha = 0.14f),
                            modifier = Modifier
                                .weight(1f)
                                .height(7.dp)
                                .clip(RoundedCornerShape(999.dp))
                        )
                        Text(
                            "$donePts/$totalPts pts",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
        item { Spacer(Modifier.height(10.dp)) }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectDetailScreen(
    subject: Subject,
    checklistMap: Map<String, Boolean>,
    onBack: () -> Unit,
    onOpenChapter: (String) -> Unit,
    onStartSubjectQuiz: () -> Unit,
    onStartSubjectTraps: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(subject.name, style = MaterialTheme.typography.titleLarge) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("subject_back_btn")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Retour")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = subject.accentColor.copy(alpha = 0.10f),
                    border = BorderStroke(1.dp, subject.accentColor.copy(alpha = 0.30f))
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(Icons.Default.Info, null, tint = subject.accentColor, modifier = Modifier.size(20.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(subject.source.label, style = MaterialTheme.typography.labelLarge, color = subject.accentColor)
                            Text(subject.sourceNote, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }

            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    Button(
                        onClick = onStartSubjectQuiz,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("subject_quiz_btn"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(Icons.Default.Quiz, null, Modifier.size(18.dp))
                        Spacer(Modifier.size(6.dp))
                        Text("Quiz ${subject.shortName}")
                    }
                    OutlinedButton(
                        onClick = onStartSubjectTraps,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("subject_traps_btn"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(Icons.Default.WarningAmber, null, tint = TrapPurple, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.size(6.dp))
                        Text("Pièges")
                    }
                }
            }

            subject.themes.forEach { theme ->
                item {
                    Text(
                        theme.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = subject.accentColor,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 6.dp)
                    )
                }
                items(theme.chapters, key = { it.id }) { chapter ->
                    val done = chapter.studyPoints.count { checklistMap["${chapter.id}:${it.id}"] == true }
                    val total = chapter.studyPoints.size
                    val frac = if (total > 0) done.toFloat() / total else 0f

                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenChapter(chapter.id) }
                            .testTag("chapter_card_${chapter.id}")
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                StatusPill(
                                    text = chapter.numberLabel,
                                    containerColor = subject.accentColor.copy(alpha = 0.14f),
                                    contentColor = subject.accentColor
                                )
                                Text(
                                    "$done/$total maîtrisés",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Text(chapter.title, style = MaterialTheme.typography.titleMedium)
                            Text(
                                chapter.subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                if (chapter.diagramIds.isNotEmpty()) {
                                    StatusPill(
                                        text = "${chapter.diagramIds.size} schéma${if (chapter.diagramIds.size > 1) "s" else ""}",
                                        containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                                        contentColor = MaterialTheme.colorScheme.onTertiaryContainer
                                    )
                                }
                                if (chapter.situations.isNotEmpty()) {
                                    StatusPill(
                                        text = "Intégration C1/C2/C3",
                                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                }
                            }
                            LinearProgressIndicator(
                                progress = { frac },
                                color = subject.accentColor,
                                trackColor = subject.accentColor.copy(alpha = 0.12f),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(999.dp))
                            )
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(14.dp)) }
        }
    }
}
