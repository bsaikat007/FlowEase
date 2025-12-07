package com.example.flowease.feature.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel,
    onBack: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = { Button(onClick = onBack) { Text("Back") } }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Text("Privacy & Notifications", style = MaterialTheme.typography.titleMedium)
            
            ListItem(
                headlineContent = { Text("Period Reminders") },
                trailingContent = {
                    Switch(
                        checked = state.periodReminderEnabled,
                        onCheckedChange = { viewModel.togglePeriodReminders(it) }
                    )
                }
            )
            
            ListItem(
                headlineContent = { Text("Discreet Mode") },
                supportingContent = { Text("Hide sensitive text in notifications") },
                trailingContent = {
                    Switch(
                        checked = state.discreetNotificationsEnabled,
                        onCheckedChange = { viewModel.toggleDiscreetMode(it) }
                    )
                }
            )
            
            ListItem(
                headlineContent = { Text("App Lock") },
                supportingContent = { Text("Require biometrics to open") },
                trailingContent = {
                    Switch(
                        checked = state.appLockEnabled,
                        onCheckedChange = { viewModel.toggleAppLock(it) }
                    )
                }
            )

            Spacer(modifier = Modifier.height(24.dp))
            
            Button(onClick = { viewModel.exportData() }, modifier = Modifier.fillMaxWidth()) {
                Text("Export Data to JSON")
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Button(
                onClick = { viewModel.wipeData() },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Wipe All Data")
            }
        }
    }
}
