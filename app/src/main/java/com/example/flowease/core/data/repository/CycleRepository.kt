package com.example.flowease.core.data.repository

import com.example.flowease.core.data.local.DayLogDao
import com.example.flowease.core.data.local.DayLogEntity
import com.example.flowease.core.model.DayLog
import com.example.flowease.core.model.FlowIntensity
import com.example.flowease.core.model.Mood
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate

class CycleRepository(
    private val dayLogDao: DayLogDao
) {
    fun getDayLog(date: LocalDate): Flow<DayLog?> {
        // Since DAO returns suspend function for single item, we might need to adjust or just check existence
        // For Flow observance, we usually query list or specific item as Flow.
        // Let's rely on getAllLogs and map, or add a specific Flow query to DAO if needed for specific date.
        // For now, let's just expose a suspend function for single retrieval or flow for range.
        return kotlinx.coroutines.flow.flow { 
            // Simplified: in real app, add Flow return to DAO for getLog
            emit(dayLogDao.getLog(date)?.toDomain()) 
        }
    }
    
    fun observeLogsForMonth(year: Int, month: Int): Flow<List<DayLog>> {
        val start = LocalDate.of(year, month, 1)
        val end = start.withDayOfMonth(start.lengthOfMonth())
        return dayLogDao.getLogsBetween(start, end).map { list ->
            list.map { it.toDomain() }
        }
    }
    
    fun getAllLogs(): Flow<List<DayLog>> = dayLogDao.getAllLogs().map { list ->
        list.map { it.toDomain() }
    }

    suspend fun saveLog(log: DayLog) {
        dayLogDao.insertOrUpdate(log.toEntity())
    }

    suspend fun deleteLog(date: LocalDate) {
        dayLogDao.deleteLog(date)
    }

    suspend fun clearAllData() {
        dayLogDao.clearAll()
    }

    // Mappers
    private fun DayLogEntity.toDomain() = DayLog(
        date = date,
        isPeriod = isPeriod,
        flowIntensity = flowIntensity?.let { FlowIntensity.valueOf(it) },
        symptoms = symptoms.split(",").filter { it.isNotBlank() },
        mood = mood?.let { Mood.valueOf(it) },
        energyLevel = energyLevel,
        notes = notes
    )

    private fun DayLog.toEntity() = DayLogEntity(
        date = date,
        isPeriod = isPeriod,
        flowIntensity = flowIntensity?.name,
        symptoms = symptoms.joinToString(","),
        mood = mood?.name,
        energyLevel = energyLevel,
        notes = notes
    )
}
