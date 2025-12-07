package com.example.flowease.core.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

@Dao
interface DayLogDao {
    @Query("SELECT * FROM day_logs WHERE date = :date")
    suspend fun getLog(date: LocalDate): DayLogEntity?

    @Query("SELECT * FROM day_logs WHERE date BETWEEN :start AND :end ORDER BY date ASC")
    fun getLogsBetween(start: LocalDate, end: LocalDate): Flow<List<DayLogEntity>>

    @Query("SELECT * FROM day_logs ORDER BY date DESC")
    fun getAllLogs(): Flow<List<DayLogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdate(log: DayLogEntity)
    
    @Query("DELETE FROM day_logs WHERE date = :date")
    suspend fun deleteLog(date: LocalDate)

    @Query("DELETE FROM day_logs")
    suspend fun clearAll()
}

@Dao
interface UserSettingsDao {
    @Query("SELECT * FROM user_settings_v2 WHERE id = 1")
    fun getSettings(): Flow<UserSettingsEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdate(settings: UserSettingsEntity)

    @Query("DELETE FROM user_settings_v2")
    suspend fun clearAll()
}
