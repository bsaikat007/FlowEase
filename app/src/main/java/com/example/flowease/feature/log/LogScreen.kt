package com.example.flowease.feature.log

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.flowease.core.model.FlowIntensity
import com.example.flowease.core.model.Mood

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun LogScreen(
    viewModel: LogViewModel,
    onBack: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()
    val availableSymptoms = listOf("Cramps", "Headache", "Bloating", "Fatigue", "Acne", "Back Pain")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Log for ${state.date}") },
                navigationIcon = { Button(onClick = onBack) { Text("Back") } },
                actions = {
                    Button(onClick = { viewModel.saveLog(); onBack() }) {
                        Text("Save")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Period Section
            Text("Period", style = MaterialTheme.typography.titleMedium)
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Text("Period Today?")
                Spacer(modifier = Modifier.width(8.dp))
                Switch(
                    checked = state.isPeriod,
                    onCheckedChange = { viewModel.togglePeriod(it) }
                )
            }

            if (state.isPeriod) {
                Spacer(modifier = Modifier.height(16.dp))
                Text("Flow Intensity", style = MaterialTheme.typography.titleSmall)
                Row {
                    FlowIntensity.values().forEach { intensity ->
                        FilterChip(
                            selected = state.flowIntensity == intensity,
                            onClick = { viewModel.setFlowIntensity(intensity) },
                            label = { Text(intensity.name) },
                            modifier = Modifier.padding(end = 8.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Symptoms Section
            Text("Symptoms", style = MaterialTheme.typography.titleMedium)
            FlowRow(modifier = Modifier.fillMaxWidth()) {
                availableSymptoms.forEach { symptom ->
                    FilterChip(
                        selected = state.selectedSymptoms.contains(symptom),
                        onClick = { viewModel.toggleSymptom(symptom) },
                        label = { Text(symptom) },
                        modifier = Modifier.padding(end = 8.dp, bottom = 8.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Mood Section
            Text("Mood", style = MaterialTheme.typography.titleMedium)
            FlowRow {
                Mood.values().forEach { mood ->
                    FilterChip(
                        selected = state.mood == mood,
                        onClick = { viewModel.setMood(mood) },
                        label = { Text(mood.name.lowercase().capitalize()) },
                         modifier = Modifier.padding(end = 8.dp, bottom = 8.dp)
                    )
                }
            }
        }
    }
}
