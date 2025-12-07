package com.example.flowease.feature.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.flowease.core.data.repository.CycleRepository
import com.example.flowease.core.data.repository.SettingsRepository
import com.example.flowease.core.model.UserSettings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val settingsRepository: SettingsRepository,
    private val cycleRepository: CycleRepository // Added
) : ViewModel() {

    private val _uiState = MutableStateFlow(UserSettings())
    val uiState: StateFlow<UserSettings> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            settingsRepository.observeSettings().collect {
                _uiState.value = it
            }
        }
    }

    fun toggleDiscreetMode(enabled: Boolean) {
        updateSettings { it.copy(discreetNotificationsEnabled = enabled) }
    }
    
    fun togglePeriodReminders(enabled: Boolean) {
        updateSettings { it.copy(periodReminderEnabled = enabled) }
    }
    
    fun toggleAppLock(enabled: Boolean) {
        updateSettings { it.copy(appLockEnabled = enabled) }
    }

    fun wipeData() {
        viewModelScope.launch {
            cycleRepository.clearAllData()
        }
    }

    fun exportData() {
        viewModelScope.launch {
            // Fetch everything
            // Note: In real app we need a way to get *current* value from Flow synchronously or collect first
            // simplified:
            val settings = _uiState.value
            var logs = emptyList<com.example.flowease.core.model.DayLog>()
            cycleRepository.getAllLogs().collect { list -> 
                 logs = list
                 // Create JSON
                 val json = com.example.flowease.core.data.JsonHelper().createExportJson(settings, logs)
                 
                 // For this MVP, we will print to Logcat or save to a known public file.
                 // In real Android app, we'd use Activity Result Launcher to 'Create Document'
                 println("EXPORTED DATA:\n$json")
                 // TODO: Show UI feedback "Exported to Logcat" or save to file
                 
                 return@collect // break
            }
        }
    }

    private fun updateSettings(update: (UserSettings) -> UserSettings) {
        viewModelScope.launch {
            val current = _uiState.value
            val newSettings = update(current)
            settingsRepository.saveSettings(newSettings)
        }
    }
}
