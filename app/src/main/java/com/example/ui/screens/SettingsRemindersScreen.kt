package com.example.ui.screens

import android.Manifest
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAlert
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.OfflinePin
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.UserPreferences
import com.example.data.content.CurriculumRepository
import com.example.data.db.ReminderEntity
import com.example.notifications.NotificationHelper
import com.example.notifications.ReminderScheduler

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SettingsRemindersScreen(
    prefs: UserPreferences,
    darkThemeEffective: Boolean,
    reminders: List<ReminderEntity>,
    onToggleDarkMode: (Boolean) -> Unit,
    onUpdateName: (String) -> Unit,
    onUpdateTarget: (Int) -> Unit,
    onAddReminder: (subjectId: String, hour: Int, minute: Int, daysMask: Int) -> Unit,
    onToggleReminder: (ReminderEntity, Boolean) -> Unit,
    onDeleteReminder: (ReminderEntity) -> Unit,
    onResetProgress: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var showAddDialog by remember { mutableStateOf(false) }
    var showResetConfirm by remember { mutableStateOf(false) }
    var nameInput by remember(prefs.studentName) { mutableStateOf(prefs.studentName) }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            NotificationHelper.showReminderNotification(
                context,
                9999,
                "Objectif 20 — Notifications activées !",
                "Tu recevras tes rappels de révision 4ème BF même hors ligne."
            )
            Toast.makeText(context, "Notification de test envoyée !", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(context, "Autorise les notifications pour recevoir tes rappels.", Toast.LENGTH_SHORT).show()
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text("Rappels & Réglages", style = MaterialTheme.typography.headlineLarge)
        }

        // Notifications section
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(Icons.Default.NotificationsActive, null, tint = MaterialTheme.colorScheme.primary)
                        Text("Rappels de révision hors ligne", style = MaterialTheme.typography.titleMedium)
                    }
                    Text(
                        "Programme des rappels quotidiens par matière pour ne jamais rater une séance de SVT, Maths, Physique ou Langues.",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        Button(
                            onClick = { showAddDialog = true },
                            modifier = Modifier.weight(1f).testTag("add_reminder_btn"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(Icons.Default.AddAlert, null, Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Ajouter")
                        }
                        OutlinedButton(
                            onClick = {
                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !NotificationHelper.hasPermission(context)) {
                                    notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                } else {
                                    NotificationHelper.showReminderNotification(
                                        context,
                                        9999,
                                        "Objectif 20 — C'est l'heure !",
                                        "Rappel test : révise un chapitre de SVT (PDF M. Nabaloum) pendant 10 minutes."
                                    )
                                    Toast.makeText(context, "Notification envoyée !", Toast.LENGTH_SHORT).show()
                                }
                            },
                            modifier = Modifier.weight(1f).testTag("test_notification_btn"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("Tester notif.")
                        }
                    }
                }
            }
        }

        if (reminders.isEmpty()) {
            item {
                Text(
                    "Aucun rappel programmé. Touche « Ajouter » pour créer un rappel quotidien.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
            }
        } else {
            items(reminders, key = { it.id }) { rem ->
                val subj = CurriculumRepository.subjectById(rem.subjectId)
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                String.format("%02d:%02d — %s", rem.hour, rem.minute, subj?.shortName ?: "Cours"),
                                style = MaterialTheme.typography.titleMedium
                            )
                            val daysText = (0..6).filter { (rem.daysMask and (1 shl it)) != 0 }
                                .joinToString(" ") { ReminderScheduler.dayBitLabel(it) }
                            Text(daysText, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(
                            checked = rem.enabled,
                            onCheckedChange = { enabled ->
                                if (enabled && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !NotificationHelper.hasPermission(context)) {
                                    notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                }
                                onToggleReminder(rem, enabled)
                            }
                        )
                        IconButton(onClick = { onDeleteReminder(rem) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Supprimer ce rappel")
                        }
                    }
                }
            }
        }

        // Theme & profile
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Icon(Icons.Default.DarkMode, null, tint = MaterialTheme.colorScheme.primary)
                            Text("Mode sombre", style = MaterialTheme.typography.titleMedium)
                        }
                        Switch(
                            checked = darkThemeEffective,
                            onCheckedChange = onToggleDarkMode,
                            modifier = Modifier.testTag("dark_mode_switch")
                        )
                    }

                    OutlinedTextField(
                        value = nameInput,
                        onValueChange = {
                            nameInput = it
                            onUpdateName(it)
                        },
                        label = { Text("Ton prénom (affiché sur l'accueil)") },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text("Objectif de moyenne : ${prefs.targetGrade} / 20", style = MaterialTheme.typography.labelLarge)
                    Slider(
                        value = prefs.targetGrade.toFloat(),
                        onValueChange = { onUpdateTarget(it.toInt()) },
                        valueRange = 10f..20f,
                        steps = 9
                    )
                }
            }
        }

        // About offline & sources
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.OfflinePin, null, tint = MaterialTheme.colorScheme.primary)
                        Text("100 % Hors Ligne & Données locales", style = MaterialTheme.typography.titleSmall)
                    }
                    Text(
                        "• SVT : cours complet vérifié de M. NABALOUM Cyrille (PDF 86 pages, nouveau programme 4ème APC Burkina Faso).\n• Maths, Physique-Chimie, Français, Anglais, Allemand, Histoire-Géographie : fiches et quiz alignés sur le programme officiel 4ème BF (APC/API).\n• Tes notes, points cochés, cartes et rappels sont enregistrés localement sur ton téléphone.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedButton(
                        onClick = { showResetConfirm = true },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(Icons.Default.RestartAlt, null, Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Réinitialiser mes résultats")
                    }
                }
            }
        }
        item { Spacer(Modifier.height(14.dp)) }
    }

    if (showAddDialog) {
        var subjectId by remember { mutableStateOf("svt") }
        var hour by remember { mutableIntStateOf(18) }
        var minute by remember { mutableIntStateOf(0) }
        var daysMask by remember { mutableIntStateOf(0b0111110) }

        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { Text("Nouveau rappel de cours") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Matière :", style = MaterialTheme.typography.labelLarge)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        CurriculumRepository.allSubjects.forEach { s ->
                            FilterChip(
                                selected = subjectId == s.id,
                                onClick = { subjectId = s.id },
                                label = { Text(s.shortName) }
                            )
                        }
                    }
                    Text("Heure : ${String.format("%02d:%02d", hour, minute)}", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = { hour = (hour + 23) % 24 }, modifier = Modifier.weight(1f)) { Text("−1h") }
                        OutlinedButton(onClick = { hour = (hour + 1) % 24 }, modifier = Modifier.weight(1f)) { Text("+1h") }
                        OutlinedButton(onClick = { minute = (minute + 15) % 60 }, modifier = Modifier.weight(1f)) { Text("+15m") }
                    }
                    Text("Jours :", style = MaterialTheme.typography.labelLarge)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        for (bit in listOf(1, 2, 3, 4, 5, 6, 0)) {
                            val selected = (daysMask and (1 shl bit)) != 0
                            FilterChip(
                                selected = selected,
                                onClick = {
                                    daysMask = if (selected) daysMask and (1 shl bit).inv() else daysMask or (1 shl bit)
                                },
                                label = { Text(ReminderScheduler.dayBitLabel(bit)) }
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !NotificationHelper.hasPermission(context)) {
                            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                        }
                        onAddReminder(subjectId, hour, minute, if (daysMask == 0) 0b1111111 else daysMask)
                        showAddDialog = false
                    }
                ) { Text("Enregistrer") }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) { Text("Annuler") }
            }
        )
    }

    if (showResetConfirm) {
        AlertDialog(
            onDismissRequest = { showResetConfirm = false },
            title = { Text("Effacer tous les progrès ?") },
            text = { Text("Cette action supprimera ton historique de quiz, tes cases cochées, tes cartes maîtrisées et ta série de jours. Les cours resteront intacts.") },
            confirmButton = {
                Button(onClick = {
                    onResetProgress()
                    showResetConfirm = false
                    Toast.makeText(context, "Progrès réinitialisés.", Toast.LENGTH_SHORT).show()
                }) { Text("Confirmer") }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirm = false }) { Text("Annuler") }
            }
        )
    }
}
