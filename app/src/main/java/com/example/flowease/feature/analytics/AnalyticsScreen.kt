package com.example.flowease.feature.analytics

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AnalyticsScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Insights", style = MaterialTheme.typography.headlineMedium)
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Card(modifier = Modifier.fillMaxWidth()) {
           Column(modifier = Modifier.padding(16.dp)) {
               Text("Cycle History", style = MaterialTheme.typography.titleMedium)
               Spacer(modifier = Modifier.height(16.dp))
               // Placeholder for chart
               Box(
                   modifier = Modifier
                       .fillMaxWidth()
                       .height(150.dp)
                       .background(MaterialTheme.colorScheme.surfaceVariant),
                   contentAlignment = androidx.compose.ui.Alignment.Center
               ) {
                   Text("Cycle Length Chart Info")
               }
           }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Card(modifier = Modifier.weight(1f)) {
                 Column(modifier = Modifier.padding(16.dp)) {
                     Text("Avg Cycle", style = MaterialTheme.typography.labelMedium)
                     Text("28d", style = MaterialTheme.typography.headlineSmall)
                 }
            }
            Card(modifier = Modifier.weight(1f)) {
                 Column(modifier = Modifier.padding(16.dp)) {
                     Text("Avg Period", style = MaterialTheme.typography.labelMedium)
                     Text("5d", style = MaterialTheme.typography.headlineSmall)
                 }
            }
        }
    }
}
