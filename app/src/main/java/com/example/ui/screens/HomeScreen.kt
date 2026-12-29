package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.OfflinePin
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.UserPreferences
import com.example.data.content.CurriculumRepository
import com.example.data.db.QuestionStatsEntity
import com.example.data.db.QuizAttemptEntity
import com.example.data.formatScore
import com.example.ui.components.ScoresLineChart
import com.example.ui.components.StatusPill
import com.example.ui.components.SubjectIconCircle
import com.example.ui.theme.TrapPurple
import com.example.ui.theme.WarningAmber

@Composable
fun HomeScreen(
    prefs: UserPreferences,
    dailyDoneToday: Boolean,
    attempts: List<QuizAttemptEntity>,
    stats: List<QuestionStatsEntity>,
    checklistMap: Map<String, Boolean>,
    onStartDaily: () -> Unit,
    onStartWeakPoints: () -> Unit,
    onStartTraps: () -> Unit,
    onStartMockExam: () -> Unit,
    onOpenSubject: (String) -> Unit,
    onOpenReminders: () -> Unit,
    modifier: Modifier = Modifier
) {
    val weakCount = stats.count { it.lastWasWrong || it.wrongCount > it.rightCount }
    val avgScore = if (attempts.isNotEmpty()) attempts.map { it.scoreOn20 }.average().toFloat() else null
    val totalPoints = CurriculumRepository.allChapters.sumOf { it.studyPoints.size }
    val checkedPoints = CurriculumRepository.allChapters.sumOf { ch ->
        ch.studyPoints.count { checklistMap["${ch.id}:${it.id}"] == true }
    }
    val masteryFraction = if (totalPoints > 0) checkedPoints.toFloat() / totalPoints else 0f

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        "OBJECTIF 20 • 4ÈME BF",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        "Bonjour, ${prefs.studentName}",
                        style = MaterialTheme.typography.headlineLarge
                    )
                }
                StatusPill(
                    text = "Hors ligne",
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        // Hero Daily Challenge Card
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(26.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary,
                                Color(0xFF064E3B)
                            )
                        )
                    )
                    .padding(20.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = Color.White.copy(alpha = 0.16f)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    Icons.Default.LocalFireDepartment,
                                    contentDescription = null,
                                    tint = Color(0xFFFDE047),
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    "Série : ${prefs.streakDays} jour${if (prefs.streakDays > 1) "s" else ""}",
                                    color = Color.White,
                                    style = MaterialTheme.typography.labelMedium
                                )
                            }
                        }
                        if (dailyDoneToday) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(Icons.Default.CheckCircle, null, tint = Color(0xFF86EFAC), modifier = Modifier.size(18.dp))
                                Text("Fait !", color = Color(0xFF86EFAC), style = MaterialTheme.typography.labelMedium)
                            }
                        }
                    }

                    Text(
                        "Défi du jour",
                        style = MaterialTheme.typography.displayMedium,
                        color = Color.White
                    )
                    Text(
                        "10 questions mélangées (SVT, Maths, Physique, Langues, Hist-Géo) pour garder le rythme vers le ${prefs.targetGrade}/20.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.90f)
                    )
                    Button(
                        onClick = onStartDaily,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFFACC15),
                            contentColor = Color(0xFF1F2937)
                        ),
                        shape = RoundedCornerShape(16.dp),
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("home_daily_challenge_btn")
                    ) {
                        Icon(Icons.Default.Bolt, null, Modifier.size(20.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(
                            if (dailyDoneToday) "Refaire le défi du jour" else "Lancer le défi (10 questions)",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // KPI Summary Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                MetricMiniCard(
                    label = "Moyenne",
                    value = avgScore?.let { "${formatScore(it)}/20" } ?: "—/20",
                    sub = "${attempts.size} quiz",
                    modifier = Modifier.weight(1f)
                )
                MetricMiniCard(
                    label = "Points maîtrisés",
                    value = "$checkedPoints/$totalPoints",
                    sub = "${(masteryFraction * 100).toInt()} % du prog.",
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Quick Actions Grid (big friendly buttons)
        item {
            Text("Entraînement rapide", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    QuickActionTile(
                        title = "Points faibles",
                        subtitle = if (weakCount > 0) "$weakCount à revoir" else "Aucun pour l'instant",
                        icon = Icons.Default.Psychology,
                        accent = MaterialTheme.colorScheme.secondary,
                        onClick = onStartWeakPoints,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_weak_points_btn")
                    )
                    QuickActionTile(
                        title = "Questions pièges",
                        subtitle = "Astuces & négations",
                        icon = Icons.Default.WarningAmber,
                        accent = TrapPurple,
                        onClick = onStartTraps,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_traps_btn")
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    QuickActionTile(
                        title = "Examen blanc",
                        subtitle = "Chrono 15 min • /20",
                        icon = Icons.Default.Timer,
                        accent = MaterialTheme.colorScheme.primary,
                        onClick = onStartMockExam,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_mock_exam_btn")
                    )
                    QuickActionTile(
                        title = "Rappels cours",
                        subtitle = "Notifications locales",
                        icon = Icons.Default.NotificationsActive,
                        accent = WarningAmber,
                        onClick = onOpenReminders,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_reminders_btn")
                    )
                }
            }
        }

        // Highlight SVT Complete PDF
        item {
            val svt = CurriculumRepository.svtSubject
            val svtTotal = svt.allChapters.sumOf { it.studyPoints.size }
            val svtDone = svt.allChapters.sumOf { ch ->
                ch.studyPoints.count { checklistMap["${ch.id}:${it.id}"] == true }
            }
            val svtFrac = if (svtTotal > 0) svtDone.toFloat() / svtTotal else 0f

            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                border = BorderStroke(1.dp, svt.accentColor.copy(alpha = 0.35f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOpenSubject("svt") }
                    .testTag("home_svt_card")
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        SubjectIconCircle(svt.iconKey, svt.accentColor)
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("SVT — Complet", style = MaterialTheme.typography.titleMedium)
                                Icon(Icons.Default.OfflinePin, null, tint = svt.accentColor, modifier = Modifier.size(16.dp))
                            }
                            Text(
                                "PDF M. Nabaloum • ${svt.allChapters.size} chapitres • 8 schémas interactifs",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, null, tint = svt.accentColor)
                    }
                    LinearProgressIndicator(
                        progress = { svtFrac },
                        color = svt.accentColor,
                        trackColor = svt.accentColor.copy(alpha = 0.14f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(999.dp))
                    )
                    Text(
                        "$svtDone / $svtTotal points maîtrisés • Inclut Situations d'intégration C1/C2/C3",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Progress Line Chart
        item {
            ScoresLineChart(attempts = attempts)
        }

        item { Spacer(Modifier.height(12.dp)) }
    }
}

@Composable
private fun MetricMiniCard(
    label: String,
    value: String,
    sub: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(value, style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onSurface)
            Text(sub, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
private fun QuickActionTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.25f))
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(accent.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = accent, modifier = Modifier.size(22.dp))
            }
            Text(title, style = MaterialTheme.typography.titleSmall, maxLines = 1)
            Text(subtitle, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
        }
    }
}
