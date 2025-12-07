package com.example.flowease.core.data.repository

import com.example.flowease.core.data.local.UserSettingsDao
import com.example.flowease.core.data.local.UserSettingsEntity
import com.example.flowease.core.model.UserSettings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SettingsRepository(
    private val userSettingsDao: UserSettingsDao
) {
    fun observeSettings(): Flow<UserSettings> {
        return userSettingsDao.getSettings().map { entity ->
            entity?.toDomain() ?: UserSettings() // Default if null
        }
    }

    suspend fun saveSettings(settings: UserSettings) {
        userSettingsDao.insertOrUpdate(settings.toEntity())
    }

    private fun UserSettingsEntity.toDomain() = UserSettings(
        id = id,
        typicalCycleLengthDays = typicalCycleLengthDays,
        typicalPeriodLengthDays = typicalPeriodLengthDays,
        discreetNotificationsEnabled = discreetNotificationsEnabled,
        dailyReminderTime = dailyReminderTime,
        periodReminderEnabled = periodReminderEnabled,
        appLockEnabled = appLockEnabled
    )

    private fun UserSettings.toEntity() = UserSettingsEntity(
        id = id,
        typicalCycleLengthDays = typicalCycleLengthDays,
        typicalPeriodLengthDays = typicalPeriodLengthDays,
        discreetNotificationsEnabled = discreetNotificationsEnabled,
        dailyReminderTime = dailyReminderTime,
        periodReminderEnabled = periodReminderEnabled,
        appLockEnabled = appLockEnabled
    )
}
