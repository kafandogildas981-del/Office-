package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.db.QuizAttemptEntity
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.WarningAmber

fun subjectIcon(iconKey: String): ImageVector = when (iconKey) {
    "biotech" -> Icons.Default.Biotech
    "calculate" -> Icons.Default.Calculate
    "science" -> Icons.Default.Science
    "menu_book" -> Icons.Default.MenuBook
    "translate" -> Icons.Default.Translate
    "language" -> Icons.Default.Language
    "public" -> Icons.Default.Public
    else -> Icons.Default.MenuBook
}

@Composable
fun StatusPill(
    text: String,
    containerColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(999.dp),
        color = containerColor
    ) {
        Text(
            text = text,
            color = contentColor,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun ScoreBadge(scoreOn20: Float, modifier: Modifier = Modifier) {
    val bgColor = when {
        scoreOn20 >= 16f -> SuccessGreen.copy(alpha = 0.14f)
        scoreOn20 >= 10f -> WarningAmber.copy(alpha = 0.16f)
        else -> MaterialTheme.colorScheme.errorContainer
    }
    val fgColor = when {
        scoreOn20 >= 16f -> SuccessGreen
        scoreOn20 >= 10f -> WarningAmber
        else -> MaterialTheme.colorScheme.error
    }
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = bgColor
    ) {
        Text(
            text = "${com.example.data.formatScore(scoreOn20)}/20",
            color = fgColor,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
        )
    }
}

@Composable
fun ScoresLineChart(
    attempts: List<QuizAttemptEntity>,
    modifier: Modifier = Modifier
) {
    val ordered = attempts.take(12).reversed()
    val primary = MaterialTheme.colorScheme.primary
    val tertiary = MaterialTheme.colorScheme.tertiary
    val outline = MaterialTheme.colorScheme.outlineVariant

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        border = BorderStroke(1.dp, outline.copy(alpha = 0.6f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Évolution des notes /20", style = MaterialTheme.typography.titleMedium)
                Text("${ordered.size} récentes", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Spacer(Modifier.height(12.dp))
            if (ordered.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(130.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "Fais ton premier quiz pour voir ta courbe de progression !",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                ) {
                    val w = size.width
                    val h = size.height
                    val topPad = 14f
                    val botPad = 18f
                    val usableH = h - topPad - botPad

                    // 20/20 target & 10/20 average reference lines
                    val dash = PathEffect.dashPathEffect(floatArrayOf(10f, 8f), 0f)
                    val y20 = topPad
                    val y10 = topPad + usableH * 0.5f
                    val y0 = topPad + usableH

                    drawLine(tertiary.copy(alpha = 0.6f), Offset(0f, y20), Offset(w, y20), strokeWidth = 2f, pathEffect = dash)
                    drawLine(outline, Offset(0f, y10), Offset(w, y10), strokeWidth = 2f, pathEffect = dash)
                    drawLine(outline.copy(alpha = 0.5f), Offset(0f, y0), Offset(w, y0), strokeWidth = 2f)

                    val stepX = if (ordered.size > 1) w / (ordered.size - 1) else 0f
                    val points = ordered.mapIndexed { idx, item ->
                        val x = if (ordered.size == 1) w / 2f else idx * stepX
                        val norm = (item.scoreOn20 / 20f).coerceIn(0f, 1f)
                        val y = topPad + usableH * (1f - norm)
                        Offset(x, y)
                    }

                    if (points.size > 1) {
                        val area = Path().apply {
                            moveTo(points.first().x, y0)
                            points.forEach { lineTo(it.x, it.y) }
                            lineTo(points.last().x, y0)
                            close()
                        }
                        drawPath(area, Brush.verticalGradient(listOf(primary.copy(alpha = 0.25f), Color.Transparent)))

                        val line = Path().apply {
                            moveTo(points.first().x, points.first().y)
                            points.drop(1).forEach { lineTo(it.x, it.y) }
                        }
                        drawPath(line, primary, style = Stroke(width = 6f, cap = StrokeCap.Round))
                    }

                    points.forEach { pt ->
                        drawCircle(Color.White, radius = 9f, center = pt)
                        drawCircle(primary, radius = 6f, center = pt)
                    }
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("0/20", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("Moy. 10/20", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("Objectif 20", style = MaterialTheme.typography.labelSmall, color = tertiary)
                }
            }
        }
    }
}

@Composable
fun SubjectIconCircle(
    iconKey: String,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(48.dp)
            .background(accentColor.copy(alpha = 0.14f), RoundedCornerShape(14.dp)),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = subjectIcon(iconKey),
            contentDescription = null,
            tint = accentColor,
            modifier = Modifier.size(26.dp)
        )
    }
}
