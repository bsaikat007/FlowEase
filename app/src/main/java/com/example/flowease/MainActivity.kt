package com.example.flowease

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.flowease.feature.home.HomeScreen
import com.example.flowease.feature.home.HomeViewModel
import com.example.flowease.feature.log.LogScreen
import com.example.flowease.feature.log.LogViewModel
import com.example.flowease.feature.analytics.AnalyticsScreen
import com.example.flowease.feature.settings.SettingsScreen
import com.example.flowease.feature.settings.SettingsViewModel
import com.example.flowease.ui.theme.FlowEaseTheme
import java.time.LocalDate

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val container = (application as FlowEaseApplication).container

        setContent {
            FlowEaseTheme {
                val settingsViewModel = remember { SettingsViewModel(container.settingsRepository, container.cycleRepository) }
                val settingsState by settingsViewModel.uiState.collectAsState()
                
                // Simple lock state management
                var isUnlocked by remember { mutableStateOf(false) }
                
                // Effect: If lock disabled, always unlocked
                LaunchedEffect(settingsState.appLockEnabled) {
                    if (!settingsState.appLockEnabled) isUnlocked = true
                }
                
                if (settingsState.appLockEnabled && !isUnlocked) {
                    com.example.flowease.feature.lock.LockScreen(
                        onUnlockSuccess = { isUnlocked = true }
                    )
                } else {
                    FlowEaseAppV2(container, settingsViewModel)
                }
            }
        }
    }
}

@Composable
fun FlowEaseAppV2(
    container: com.example.flowease.di.AppContainer,
    // Pass existing viewModel so we share state source
    settingsViewModel: SettingsViewModel 
) {
    val navController = rememberNavController()
    
    // In a real app with Hilt, we'd use hiltViewModel() inside the composables.
    // Here we manually inject for valid architecture demonstration without build complexity.
    val homeViewModel = remember { HomeViewModel(container.cycleRepository) }
    // settingsViewModel is passed in now

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                viewModel = homeViewModel,
                onNavigateToLog = { date -> navController.navigate("log/${date}") }
            )
        }
        
        composable("log/{date}") { backStackEntry ->
            val dateStr = backStackEntry.arguments?.getString("date") ?: LocalDate.now().toString()
            val date = LocalDate.parse(dateStr)
            val logViewModel = remember(date) { LogViewModel(container.cycleRepository, date) }
            
            LogScreen(
                viewModel = logViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable("analytics") {
            AnalyticsScreen()
        }
        
        composable("settings") {
            SettingsScreen(
                viewModel = settingsViewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
