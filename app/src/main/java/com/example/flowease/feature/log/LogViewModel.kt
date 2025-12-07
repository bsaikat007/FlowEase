package com.example.flowease.feature.log

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.flowease.core.data.repository.CycleRepository
import com.example.flowease.core.model.DayLog
import com.example.flowease.core.model.FlowIntensity
import com.example.flowease.core.model.Mood
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate

data class LogUiState(
    val date: LocalDate = LocalDate.now(),
    val isPeriod: Boolean = false,
    val flowIntensity: FlowIntensity? = null,
    val mood: Mood? = null,
    val selectedSymptoms: List<String> = emptyList(),
    val energyLevel: Int = 5,
    val notes: String = ""
)

class LogViewModel(
    private val cycleRepository: CycleRepository,
    private val date: LocalDate // Passed via Factory or SavedStateHandle usually
) : ViewModel() {

    private val _uiState = MutableStateFlow(LogUiState(date = date))
    val uiState: StateFlow<LogUiState> = _uiState.asStateFlow()

    init {
        loadLog(date)
    }

    private fun loadLog(date: LocalDate) {
        viewModelScope.launch {
             // In real app, collect the Flow or singular get
             cycleRepository.getDayLog(date).collect { log ->
                 if (log != null) {
                     _uiState.value = _uiState.value.copy(
                         isPeriod = log.isPeriod,
                         flowIntensity = log.flowIntensity,
                         mood = log.mood,
                         selectedSymptoms = log.symptoms,
                         energyLevel = log.energyLevel ?: 5,
                         notes = log.notes ?: ""
                     )
                 }
             }
        }
    }

    fun togglePeriod(isPeriod: Boolean) {
        _uiState.value = _uiState.value.copy(isPeriod = isPeriod)
        if (!isPeriod) {
            _uiState.value = _uiState.value.copy(flowIntensity = null)
        }
    }

    fun setFlowIntensity(intensity: FlowIntensity) {
        _uiState.value = _uiState.value.copy(flowIntensity = intensity, isPeriod = true)
    }

    fun toggleSymptom(symptom: String) {
        val current = _uiState.value.selectedSymptoms.toMutableList()
        if (current.contains(symptom)) {
            current.remove(symptom)
        } else {
            current.add(symptom)
        }
        _uiState.value = _uiState.value.copy(selectedSymptoms = current)
    }

    fun setMood(mood: Mood) {
        _uiState.value = _uiState.value.copy(mood = mood)
    }

    fun saveLog() {
        viewModelScope.launch {
            val state = _uiState.value
            val log = DayLog(
                date = state.date,
                isPeriod = state.isPeriod,
                flowIntensity = state.flowIntensity,
                symptoms = state.selectedSymptoms,
                mood = state.mood,
                energyLevel = state.energyLevel,
                notes = state.notes
            )
            cycleRepository.saveLog(log)
        }
    }
}
