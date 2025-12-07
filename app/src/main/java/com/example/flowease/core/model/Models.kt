package com.example.flowease.core.model

import java.time.LocalDate
import java.time.LocalTime

// Enums
enum class FlowIntensity {
    LIGHT, MEDIUM, HEAVY
}

enum class Mood {
    HAPPY, SAD, ANXIOUS, IRRITABLE, CALM, NEUTRAL, ENERGETIC, TIRED
}

enum class DataQuality {
    LOW, MEDIUM, HIGH
}

// Data Models
data class DayLog(
    val date: LocalDate,
    val isPeriod: Boolean = false,
    val flowIntensity: FlowIntensity? = null,
    val symptoms: List<String> = emptyList(),
    val mood: Mood? = null,
    val energyLevel: Int? = null, // 0-10
    val notes: String? = null
)

data class CycleSummary(
    val id: Long = 0,
    val startDate: LocalDate,
    val endDate: LocalDate,
    val lengthInDays: Int
    // averageFlowLevel could be derived on demand
)

data class PredictedCycle(
    val nextPeriodStart: LocalDate,
    val ovulationDate: LocalDate,
    val fertileWindowStart: LocalDate,
    val fertileWindowEnd: LocalDate,
    val dataQuality: DataQuality
)

data class UserSettings(
    val id: Int = 1,
    val typicalCycleLengthDays: Int = 28,
    val typicalPeriodLengthDays: Int = 5,
    val discreetNotificationsEnabled: Boolean = false,
    val dailyReminderTime: LocalTime? = null,
    val periodReminderEnabled: Boolean = true,
    val appLockEnabled: Boolean = false
)
