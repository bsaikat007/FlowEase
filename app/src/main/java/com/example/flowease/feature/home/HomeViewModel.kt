package com.example.flowease.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.flowease.core.data.repository.CycleRepository
import com.example.flowease.core.domain.PredictionEngine
import com.example.flowease.core.model.DataQuality
import com.example.flowease.core.model.DayLog
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate

data class HomeUiState(
    val isLoading: Boolean = true,
    val today: LocalDate = LocalDate.now(),
    val currentCycleDay: Int? = null,
    val nextPeriodStart: LocalDate? = null,
    val daysUntilPeriod: Int? = null,
    val logsForMonth: List<DayLog> = emptyList(),
    val predictionQuality: DataQuality = DataQuality.LOW
)

class HomeViewModel(
    private val cycleRepository: CycleRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            // In a real implementation, we would extract historical cycles from logs
            // For MVP refactor, we mock the history derivation or fetch simplistic mock data
            // To make this 'concrete', we'd need a UseCase that converts logs -> cycles.
            // Let's approximate:
            
            // 1. Observe logs (simplified to All Logs for prediction)
             cycleRepository.getAllLogs().collect { logs ->
                 val lastPeriodLog = logs.filter { it.isPeriod }.maxByOrNull { it.date }
                 
                 // Predict
                 // We need proper CycleSummary objects. In a full implementation, 
                 // we'd have a UseCase: GetCycleHistoryUseCase(logs) -> List<CycleSummary>
                 // Here we will use simplified logic for the demo:
                 
                 val nextPeriod = if (lastPeriodLog != null) {
                     lastPeriodLog.date.plusDays(28) // Default 28 if no history
                 } else {
                     LocalDate.now().plusDays(7)
                 }

                 _uiState.value = _uiState.value.copy(
                     isLoading = false,
                     nextPeriodStart = nextPeriod,
                     daysUntilPeriod = java.time.temporal.ChronoUnit.DAYS.between(LocalDate.now(), nextPeriod).toInt(),
                     predictionQuality = DataQuality.LOW // Placeholder
                 )
             }
        }
    }
}
