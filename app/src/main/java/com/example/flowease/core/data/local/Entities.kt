package com.example.flowease.core.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate
import java.time.LocalTime

@Entity(tableName = "day_logs")
data class DayLogEntity(
    @PrimaryKey val date: LocalDate,
    val isPeriod: Boolean,
    val flowIntensity: String?, // Stored as Enum name
    val symptoms: String, // Stored as JSON or csv
    val mood: String?, // Stored as Enum name
    val energyLevel: Int?,
    val notes: String?
)

@Entity(tableName = "user_settings_v2")
data class UserSettingsEntity(
    @PrimaryKey val id: Int = 1,
    val typicalCycleLengthDays: Int,
    val typicalPeriodLengthDays: Int,
    val discreetNotificationsEnabled: Boolean,
    val dailyReminderTime: LocalTime?,
    val periodReminderEnabled: Boolean,
    val appLockEnabled: Boolean
)
