package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.UserPreferences
import com.example.data.content.CurriculumRepository
import com.example.data.db.QuestionStatsEntity
import com.example.data.db.QuizAttemptEntity
import com.example.data.formatScore
import com.example.ui.components.ScoreBadge
import com.example.ui.components.ScoresLineChart
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ProgressScreen(
    prefs: UserPreferences,
    attempts: List<QuizAttemptEntity>,
    stats: List<QuestionStatsEntity>,
    onStartWeakPoints: () -> Unit,
    modifier: Modifier = Modifier
) {
    val avg = if (attempts.isNotEmpty()) attempts.map { it.scoreOn20 }.average().toFloat() else null
    val weakQuestions = stats.filter { it.lastWasWrong || it.wrongCount > it.rightCount }
    val dateFmt = SimpleDateFormat("dd/MM à HH:mm", Locale.FRANCE)

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text("Mes progrès", style = MaterialTheme.typography.headlineLarge)
        }

        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                StatTile("Moyenne", avg?.let { "${formatScore(it)}/20" } ?: "—/20", "${attempts.size} quiz", Icons.Default.School, Modifier.weight(1f))
                StatTile("Série", "${prefs.streakDays} j", "Record : ${prefs.bestStreakDays} j", Icons.Default.LocalFireDepartment, Modifier.weight(1f))
            }
        }

        item {
            ScoresLineChart(attempts = attempts)
        }

        // Weak points banner
        if (weakQuestions.isNotEmpty()) {
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Default.Psychology, null, tint = MaterialTheme.colorScheme.secondary)
                            Text(
                                "${weakQuestions.size} point${if (weakQuestions.size > 1) "s" else ""} faible${if (weakQuestions.size > 1) "s" else ""} détecté${if (weakQuestions.size > 1) "s" else ""}",
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                        Text(
                            "Les questions ratées reviennent automatiquement plus souvent dans tes quiz pour les ancrer.",
                            style = MaterialTheme.typography.bodySmall
                        )
                        Button(
                            onClick = onStartWeakPoints,
                            modifier = Modifier.fillMaxWidth().testTag("progress_practice_weak_btn"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("Réviser mes points faibles")
                        }
                    }
                }
            }
        }

        // Averages per subject
        item {
            Text("Notes moyennes par matière", style = MaterialTheme.typography.titleMedium)
        }
        items(CurriculumRepository.allSubjects, key = { "bar_${it.id}" }) { subject ->
            val subAttempts = attempts.filter { it.subjectId == subject.id }
            val subAvg = if (subAttempts.isNotEmpty()) subAttempts.map { it.scoreOn20 }.average().toFloat() else null
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(subject.shortName, style = MaterialTheme.typography.labelLarge, modifier = Modifier.width(74.dp))
                LinearProgressIndicator(
                    progress = { (subAvg ?: 0f) / 20f },
                    color = subject.accentColor,
                    trackColor = subject.accentColor.copy(alpha = 0.14f),
                    modifier = Modifier.weight(1f).height(9.dp).clip(RoundedCornerShape(999.dp))
                )
                Text(
                    subAvg?.let { "${formatScore(it)}/20" } ?: "—",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.width(50.dp)
                )
            }
        }

        item {
            Text("Historique des évaluations", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(top = 6.dp))
        }

        if (attempts.isEmpty()) {
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
                ) {
                    Text(
                        "Aucun quiz enregistré pour l'instant. Lance le Défi du jour pour commencer ton historique !",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(18.dp)
                    )
                }
            }
        } else {
            items(attempts, key = { it.id }) { att ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f))
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(att.title, style = MaterialTheme.typography.titleSmall, maxLines = 1)
                            Text(
                                "${att.modeLabel} • ${att.correctCount}/${att.totalQuestions} • ${dateFmt.format(Date(att.timestamp))}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(Modifier.width(10.dp))
                        ScoreBadge(att.scoreOn20)
                    }
                }
            }
        }
        item { Spacer(Modifier.height(14.dp)) }
    }
}

@Composable
private fun StatTile(
    label: String,
    value: String,
    sub: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Icon(icon, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(22.dp))
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(value, style = MaterialTheme.typography.headlineMedium)
            Text(sub, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
        }
    }
}
