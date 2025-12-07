package com.example.flowease.feature.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.time.LocalDate

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onNavigateToLog: (LocalDate) -> Unit
) {
    val state by viewModel.uiState.collectAsState()

    if (state.isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
            CircularProgressIndicator()
        }
    } else {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text(
                "Welcome Back",
                style = MaterialTheme.typography.headlineMedium
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Next Period In", style = MaterialTheme.typography.labelLarge)
                    Text(
                        "${state.daysUntilPeriod ?: "?"} Days", 
                        style = MaterialTheme.typography.displayMedium
                    )
                    Text(
                        "Predicted: ${state.nextPeriodStart}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = { onNavigateToLog(LocalDate.now()) },
                modifier = Modifier.fillMaxWidth().height(56.dp)
            ) {
                Text("Log Today")
            }
        }
    }
}
