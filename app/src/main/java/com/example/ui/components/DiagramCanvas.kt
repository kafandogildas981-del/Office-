package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.DiagramDef
import com.example.data.DiagramPin
import com.example.ui.theme.SuccessGreen
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DiagramInteractiveScreen(
    diagram: DiagramDef,
    bestScore: Int,
    onBack: () -> Unit,
    onSaveScore: (score: Int, total: Int) -> Unit
) {
    var testMode by remember { mutableStateOf(false) }
    var selectedPinId by remember { mutableStateOf(diagram.pins.firstOrNull()?.id) }
    val answers = remember(diagram.id, testMode) { mutableStateMapOf<String, Boolean>() }
    var quizFinished by remember { mutableStateOf(false) }

    val selectedPin = diagram.pins.find { it.id == selectedPinId }
    val choices = remember(selectedPinId, diagram.id) {
        if (selectedPin == null) emptyList()
        else {
            val distractors = diagram.pins.filter { it.id != selectedPin.id }.shuffled().take(3)
            (distractors + selectedPin).shuffled()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(diagram.title, style = MaterialTheme.typography.titleMedium, maxLines = 1)
                        Text(
                            "Source : ${diagram.sourcePage} • Record : $bestScore/${diagram.pins.size}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("diagram_back_btn")) {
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
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilterChip(
                    selected = !testMode,
                    onClick = { testMode = false; quizFinished = false },
                    label = { Text("Apprendre") },
                    leadingIcon = { Icon(Icons.Default.School, null, Modifier.size(18.dp)) },
                    modifier = Modifier.testTag("diagram_mode_learn")
                )
                FilterChip(
                    selected = testMode,
                    onClick = {
                        testMode = true
                        answers.clear()
                        quizFinished = false
                        selectedPinId = diagram.pins.firstOrNull()?.id
                    },
                    label = { Text("Me tester") },
                    leadingIcon = { Icon(Icons.Default.TouchApp, null, Modifier.size(18.dp)) },
                    modifier = Modifier.testTag("diagram_mode_test")
                )
                if (testMode && answers.isNotEmpty()) {
                    Text(
                        "${answers.values.count { it }}/${diagram.pins.size} justes",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // Interactive Canvas Card
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                BoxWithConstraints(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1.05f)
                        .padding(10.dp)
                ) {
                    val widthPx = constraints.maxWidth.toFloat()
                    val heightPx = constraints.maxHeight.toFloat()
                    val halfTouchPx = with(androidx.compose.ui.platform.LocalDensity.current) { 24.dp.roundToPx() }

                    Canvas(modifier = Modifier.fillMaxSize()) {
                        drawSvtDiagram(diagram.id)
                    }

                    diagram.pins.forEach { pin ->
                        val isSelected = pin.id == selectedPinId
                        val result = answers[pin.id]
                        val pinColor = when {
                            result == true -> SuccessGreen
                            result == false -> MaterialTheme.colorScheme.error
                            isSelected -> MaterialTheme.colorScheme.secondary
                            else -> MaterialTheme.colorScheme.primary
                        }
                        val xPx = (pin.normX * widthPx).roundToInt()
                        val yPx = (pin.normY * heightPx).roundToInt()
                        Box(
                            modifier = Modifier
                                .offset { IntOffset(xPx - halfTouchPx, yPx - halfTouchPx) }
                                .size(48.dp)
                                .clickable { selectedPinId = pin.id }
                                .testTag("diagram_pin_${pin.number}"),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(CircleShape)
                                    .background(pinColor)
                                    .border(
                                        width = if (isSelected) 3.dp else 2.dp,
                                        color = Color.White,
                                        shape = CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = pin.number.toString(),
                                    color = Color.White,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Info / Quiz panel
            AnimatedContent(targetState = Pair(testMode, selectedPin), label = "pin_info") { (isTest, pin) ->
                if (pin != null) {
                    if (!isTest) {
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    "Repère n° ${pin.number} : ${pin.label}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Text(
                                    pin.hint,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                                )
                            }
                        }
                    } else if (!quizFinished) {
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                val alreadyAnswered = answers[pin.id]
                                Text(
                                    "Quelle est la légende du repère n° ${pin.number} ?",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                if (alreadyAnswered != null) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Icon(
                                            if (alreadyAnswered) Icons.Default.CheckCircle else Icons.Default.Close,
                                            null,
                                            tint = if (alreadyAnswered) SuccessGreen else MaterialTheme.colorScheme.error
                                        )
                                        Text(
                                            "Réponse : ${pin.label}",
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                    Text(pin.hint, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    val nextUnanswered = diagram.pins.firstOrNull { !answers.containsKey(it.id) }
                                    if (nextUnanswered != null) {
                                        Button(
                                            onClick = { selectedPinId = nextUnanswered.id },
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Text("Repère suivant (n° ${nextUnanswered.number})")
                                        }
                                    } else {
                                        Button(
                                            onClick = {
                                                quizFinished = true
                                                onSaveScore(answers.values.count { it }, diagram.pins.size)
                                            },
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Text("Voir mon score sur ce schéma")
                                        }
                                    }
                                } else {
                                    choices.forEach { option ->
                                        OutlinedButton(
                                            onClick = {
                                                answers[pin.id] = (option.id == pin.id)
                                            },
                                            modifier = Modifier.fillMaxWidth(),
                                            shape = RoundedCornerShape(14.dp),
                                            contentPadding = PaddingValues(vertical = 12.dp, horizontal = 14.dp)
                                        ) {
                                            Text(option.label, textAlign = TextAlign.Center, style = MaterialTheme.typography.bodyMedium)
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        val score = answers.values.count { it }
                        Card(
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    "$score / ${diagram.pins.size}",
                                    style = MaterialTheme.typography.displayMedium,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                                Text(
                                    if (score == diagram.pins.size) "Parfait ! Schéma maîtrisé !" else "Bien joué ! Revois les repères rouges.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                                Button(onClick = {
                                    answers.clear()
                                    quizFinished = false
                                    selectedPinId = diagram.pins.firstOrNull()?.id
                                }) {
                                    Icon(Icons.Default.Refresh, null, Modifier.size(18.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text("Recommencer")
                                }
                            }
                        }
                    }
                }
            }

            // Legend list in learn mode
            if (!testMode) {
                Text("Légende complète", style = MaterialTheme.typography.titleMedium)
                diagram.pins.forEach { pin ->
                    val active = pin.id == selectedPinId
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = if (active) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceContainerLow,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { selectedPinId = pin.id }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(28.dp)
                                    .clip(CircleShape)
                                    .background(if (active) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("${pin.number}", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(pin.label, style = MaterialTheme.typography.titleSmall)
                                Text(pin.hint, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

private fun DrawScope.drawSvtDiagram(id: String) {
    when (id) {
        "diag_terre" -> drawEarthSlice()
        "diag_cycle_roches" -> drawRockCycle()
        "diag_petrole" -> drawOilTrap()
        "diag_volcan" -> drawVolcano()
        "diag_cycle_eau" -> drawWaterCycle()
        "diag_sol" -> drawSoilProfile()
        "diag_appareil_femme" -> drawFemaleSystem()
        "diag_spermatozoide" -> drawSpermCell()
    }
}

private fun DrawScope.drawEarthSlice() {
    val w = size.width; val h = size.height
    drawRect(Color(0xFFEAF4FB))
    // Wedge of Earth
    val path = Path().apply {
        moveTo(w * 0.15f, h * 0.12f)
        lineTo(w * 0.85f, h * 0.12f)
        lineTo(w * 0.50f, h * 0.94f)
        close()
    }
    drawPath(path, Color(0xFFB45309))
    // Layers by bands
    val upperMantle = Path().apply {
        moveTo(w * 0.21f, h * 0.22f); lineTo(w * 0.79f, h * 0.22f)
        lineTo(w * 0.72f, h * 0.36f); lineTo(w * 0.28f, h * 0.36f); close()
    }
    drawPath(upperMantle, Color(0xFFD97706))
    val lowerMantle = Path().apply {
        moveTo(w * 0.28f, h * 0.36f); lineTo(w * 0.72f, h * 0.36f)
        lineTo(w * 0.64f, h * 0.54f); lineTo(w * 0.36f, h * 0.54f); close()
    }
    drawPath(lowerMantle, Color(0xFFC2410C))
    val outerCore = Path().apply {
        moveTo(w * 0.36f, h * 0.54f); lineTo(w * 0.64f, h * 0.54f)
        lineTo(w * 0.56f, h * 0.74f); lineTo(w * 0.44f, h * 0.74f); close()
    }
    drawPath(outerCore, Color(0xFFF59E0B))
    val innerCore = Path().apply {
        moveTo(w * 0.44f, h * 0.74f); lineTo(w * 0.56f, h * 0.74f)
        lineTo(w * 0.50f, h * 0.94f); close()
    }
    drawPath(innerCore, Color(0xFFFDE047))
    // Continental + Oceanic crust
    drawRoundRect(Color(0xFF78716C), Offset(w * 0.14f, h * 0.08f), Size(w * 0.40f, h * 0.09f), CornerRadius(12f, 12f))
    drawRect(Color(0xFF0284C7), Offset(w * 0.54f, h * 0.10f), Size(w * 0.32f, h * 0.06f))
    // Discontinuity dashed lines
    val dash = PathEffect.dashPathEffect(floatArrayOf(12f, 8f), 0f)
    drawLine(Color.White, Offset(w * 0.20f, h * 0.21f), Offset(w * 0.80f, h * 0.21f), strokeWidth = 5f, pathEffect = dash)
    drawLine(Color(0xFF065F46), Offset(w * 0.34f, h * 0.54f), Offset(w * 0.66f, h * 0.54f), strokeWidth = 6f, pathEffect = dash)
    drawLine(Color.White, Offset(w * 0.41f, h * 0.74f), Offset(w * 0.59f, h * 0.74f), strokeWidth = 5f, pathEffect = dash)
    drawPath(path, Color(0xFF1F2937), style = Stroke(width = 4f))
}

private fun DrawScope.drawRockCycle() {
    val w = size.width; val h = size.height
    drawRect(Color(0xFFF8F6F0))
    // Connecting arrows ring
    drawCircle(Color(0xFFD1D5DB), radius = w * 0.35f, center = Offset(w * 0.5f, h * 0.5f), style = Stroke(width = 8f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 10f))))
    // Spokes to magma center
    drawLine(Color(0xFFDC2626), Offset(w * 0.5f, h * 0.5f), Offset(w * 0.5f, h * 0.80f), strokeWidth = 6f)
    drawLine(Color(0xFFDC2626), Offset(w * 0.5f, h * 0.5f), Offset(w * 0.22f, h * 0.5f), strokeWidth = 6f)
    drawLine(Color(0xFF0EA5E9), Offset(w * 0.5f, h * 0.18f), Offset(w * 0.78f, h * 0.46f), strokeWidth = 6f)
    // Nodes
    drawRoundRect(Color(0xFF3B82F6), Offset(w * 0.28f, h * 0.08f), Size(w * 0.44f, h * 0.14f), CornerRadius(24f, 24f))
    drawRoundRect(Color(0xFFF59E0B), Offset(w * 0.69f, h * 0.43f), Size(w * 0.26f, h * 0.14f), CornerRadius(24f, 24f))
    drawCircle(Color(0xFFDC2626), radius = w * 0.13f, center = Offset(w * 0.50f, h * 0.50f))
    drawRoundRect(Color(0xFF059669), Offset(w * 0.05f, h * 0.43f), Size(w * 0.26f, h * 0.14f), CornerRadius(24f, 24f))
    drawRoundRect(Color(0xFFD97706), Offset(w * 0.28f, h * 0.78f), Size(w * 0.44f, h * 0.14f), CornerRadius(24f, 24f))
}

private fun DrawScope.drawOilTrap() {
    val w = size.width; val h = size.height
    drawRect(Color(0xFFDCFCE7), Offset.Zero, Size(w, h * 0.20f))
    // Anticlinal dome layers
    val capRock = Path().apply {
        moveTo(0f, h * 0.35f)
        quadraticTo(w * 0.5f, h * 0.12f, w, h * 0.35f)
        lineTo(w, h * 0.50f)
        quadraticTo(w * 0.5f, h * 0.26f, 0f, h * 0.50f)
        close()
    }
    drawPath(capRock, Color(0xFF64748B))
    val reservoir = Path().apply {
        moveTo(0f, h * 0.50f)
        quadraticTo(w * 0.5f, h * 0.26f, w, h * 0.50f)
        lineTo(w, h * 0.76f)
        lineTo(0f, h * 0.76f)
        close()
    }
    drawPath(reservoir, Color(0xFFFDE68A))
    // Gas, Oil, Water pockets inside anticline
    drawOval(Color(0xFFBAE6FD), Offset(w * 0.30f, h * 0.37f), Size(w * 0.40f, h * 0.10f))
    drawRect(Color(0xFF1E293B), Offset(w * 0.22f, h * 0.46f), Size(w * 0.56f, h * 0.11f))
    drawRect(Color(0xFF0284C7), Offset(w * 0.14f, h * 0.57f), Size(w * 0.72f, h * 0.14f))
    // Source rock bottom
    drawRect(Color(0xFF334155), Offset(0f, h * 0.76f), Size(w, h * 0.24f))
}

private fun DrawScope.drawVolcano() {
    val w = size.width; val h = size.height
    drawRect(Brush.verticalGradient(listOf(Color(0xFFDBEAFE), Color(0xFFFEF3C7))))
    // Smoke cloud
    drawCircle(Color(0xFF6B7280), radius = w * 0.12f, center = Offset(w * 0.50f, h * 0.15f))
    drawCircle(Color(0xFF9CA3AF), radius = w * 0.10f, center = Offset(w * 0.62f, h * 0.13f))
    drawCircle(Color(0xFF4B5563), radius = w * 0.08f, center = Offset(w * 0.42f, h * 0.16f))
    // Ground strata
    drawRect(Color(0xFFA8A29E), Offset(0f, h * 0.70f), Size(w, h * 0.30f))
    drawRect(Color(0xFF78716C), Offset(0f, h * 0.80f), Size(w, h * 0.20f))
    // Cone
    val cone = Path().apply {
        moveTo(w * 0.08f, h * 0.72f)
        lineTo(w * 0.44f, h * 0.28f)
        lineTo(w * 0.56f, h * 0.28f)
        lineTo(w * 0.92f, h * 0.72f)
        close()
    }
    drawPath(cone, Color(0xFF57534E))
    // Magma chamber & chimney
    drawOval(Color(0xFFDC2626), Offset(w * 0.28f, h * 0.75f), Size(w * 0.44f, h * 0.18f))
    drawRect(Color(0xFFEF4444), Offset(w * 0.46f, h * 0.28f), Size(w * 0.08f, h * 0.50f))
    // Lava flows down right flank
    val lava = Path().apply {
        moveTo(w * 0.54f, h * 0.29f)
        lineTo(w * 0.62f, h * 0.38f)
        lineTo(w * 0.76f, h * 0.52f)
        lineTo(w * 0.84f, h * 0.66f)
        lineTo(w * 0.78f, h * 0.66f)
        lineTo(w * 0.66f, h * 0.48f)
        lineTo(w * 0.54f, h * 0.34f)
        close()
    }
    drawPath(lava, Color(0xFFF97316))
}

private fun DrawScope.drawWaterCycle() {
    val w = size.width; val h = size.height
    drawRect(Brush.verticalGradient(listOf(Color(0xFFBAE6FD), Color(0xFFE0F2FE))))
    // Sun
    drawCircle(Color(0xFFFACC15), radius = w * 0.08f, center = Offset(w * 0.84f, h * 0.16f))
    // Cloud
    drawCircle(Color.White, radius = w * 0.10f, center = Offset(w * 0.38f, h * 0.18f))
    drawCircle(Color.White, radius = w * 0.12f, center = Offset(w * 0.48f, h * 0.16f))
    drawCircle(Color.White, radius = w * 0.09f, center = Offset(w * 0.58f, h * 0.19f))
    // Rain
    for (i in 0..4) {
        val rx = w * (0.16f + i * 0.06f)
        drawLine(Color(0xFF0284C7), Offset(rx, h * 0.26f), Offset(rx - 10f, h * 0.42f), strokeWidth = 5f, cap = StrokeCap.Round)
    }
    // Mountain & Land
    val land = Path().apply {
        moveTo(0f, h * 0.44f); lineTo(w * 0.24f, h * 0.48f); lineTo(w * 0.62f, h * 0.66f)
        lineTo(w, h * 0.66f); lineTo(w, h); lineTo(0f, h); close()
    }
    drawPath(land, Color(0xFF84CC16))
    // Underground aquifer
    drawRect(Color(0xFF92400E), Offset(0f, h * 0.72f), Size(w * 0.64f, h * 0.28f))
    drawRoundRect(Color(0xFF0284C7), Offset(w * 0.06f, h * 0.78f), Size(w * 0.54f, h * 0.13f), CornerRadius(18f, 18f))
    // Ocean
    drawRect(Color(0xFF0369A1), Offset(w * 0.62f, h * 0.62f), Size(w * 0.38f, h * 0.38f))
    // Evaporation wavy arrows
    for (i in 0..2) {
        val ex = w * (0.72f + i * 0.09f)
        drawLine(Color(0xFF0EA5E9), Offset(ex, h * 0.58f), Offset(ex, h * 0.32f), strokeWidth = 5f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f)))
    }
}

private fun DrawScope.drawSoilProfile() {
    val w = size.width; val h = size.height
    drawRect(Color(0xFFE0F2FE), Offset.Zero, Size(w, h * 0.11f))
    // Grass tufts
    for (i in 0..12) {
        val gx = w * (0.04f + i * 0.075f)
        drawLine(Color(0xFF15803D), Offset(gx, h * 0.12f), Offset(gx - 6f, h * 0.05f), strokeWidth = 6f, cap = StrokeCap.Round)
    }
    // O, A, B, C, R horizons
    drawRect(Color(0xFF3E2723), Offset(0f, h * 0.12f), Size(w, h * 0.13f))
    drawRect(Color(0xFF5D4037), Offset(0f, h * 0.25f), Size(w, h * 0.20f))
    drawRect(Color(0xFFA16207), Offset(0f, h * 0.45f), Size(w, h * 0.20f))
    drawRect(Color(0xFF9CA3AF), Offset(0f, h * 0.65f), Size(w, h * 0.17f))
    drawRect(Color(0xFF4B5563), Offset(0f, h * 0.82f), Size(w, h * 0.18f))
    // Stones in C
    for (i in 0..5) {
        drawOval(Color(0xFFD1D5DB), Offset(w * (0.08f + i * 0.16f), h * (0.69f + (i % 2) * 0.05f)), Size(w * 0.10f, h * 0.05f))
    }
}

private fun DrawScope.drawFemaleSystem() {
    val w = size.width; val h = size.height
    drawRect(Color(0xFFFFF1F2))
    // Uterus pear shape
    val uterus = Path().apply {
        moveTo(w * 0.34f, h * 0.24f)
        quadraticTo(w * 0.50f, h * 0.18f, w * 0.66f, h * 0.24f)
        lineTo(w * 0.56f, h * 0.58f)
        lineTo(w * 0.44f, h * 0.58f)
        close()
    }
    drawPath(uterus, Color(0xFFE11D48))
    // Inner cavity (endometrium)
    val inner = Path().apply {
        moveTo(w * 0.40f, h * 0.30f)
        lineTo(w * 0.60f, h * 0.30f)
        lineTo(w * 0.50f, h * 0.56f)
        close()
    }
    drawPath(inner, Color(0xFFFDA4AF))
    // Vagina canal
    drawRoundRect(Color(0xFFFB7185), Offset(w * 0.44f, h * 0.58f), Size(w * 0.12f, h * 0.32f), CornerRadius(12f, 12f))
    // Fallopian tubes
    val leftTube = Path().apply {
        moveTo(w * 0.34f, h * 0.26f)
        cubicTo(w * 0.16f, h * 0.16f, w * 0.12f, h * 0.30f, w * 0.20f, h * 0.36f)
    }
    val rightTube = Path().apply {
        moveTo(w * 0.66f, h * 0.26f)
        cubicTo(w * 0.84f, h * 0.16f, w * 0.88f, h * 0.30f, w * 0.80f, h * 0.36f)
    }
    drawPath(leftTube, Color(0xFFBE123C), style = Stroke(width = 16f, cap = StrokeCap.Round))
    drawPath(rightTube, Color(0xFFBE123C), style = Stroke(width = 16f, cap = StrokeCap.Round))
    // Ovaries
    drawOval(Color(0xFFF59E0B), Offset(w * 0.18f, h * 0.34f), Size(w * 0.14f, h * 0.09f))
    drawOval(Color(0xFFF59E0B), Offset(w * 0.68f, h * 0.34f), Size(w * 0.14f, h * 0.09f))
}

private fun DrawScope.drawSpermCell() {
    val w = size.width; val h = size.height
    drawRect(Color(0xFFECFDF5))
    // Flagellum wavy tail
    val tail = Path().apply {
        moveTo(w * 0.42f, h * 0.50f)
        cubicTo(w * 0.56f, h * 0.30f, w * 0.72f, h * 0.70f, w * 0.92f, h * 0.48f)
    }
    drawPath(tail, Color(0xFF0A6846), style = Stroke(width = 14f, cap = StrokeCap.Round))
    // Midpiece
    drawRoundRect(Color(0xFFD97706), Offset(w * 0.30f, h * 0.44f), Size(w * 0.14f, h * 0.12f), CornerRadius(14f, 14f))
    // Head
    drawOval(Color(0xFF10B981), Offset(w * 0.08f, h * 0.32f), Size(w * 0.25f, h * 0.36f))
    drawOval(Color(0xFF065F46), Offset(w * 0.08f, h * 0.32f), Size(w * 0.25f, h * 0.36f), style = Stroke(width = 5f))
    // Nucleus
    drawOval(Color(0xFF0F172A), Offset(w * 0.13f, h * 0.40f), Size(w * 0.14f, h * 0.20f))
}
