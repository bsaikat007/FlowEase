package com.example.flowease.core.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(entities = [DayLogEntity::class, UserSettingsEntity::class], version = 2, exportSchema = false)
@TypeConverters(V2Converters::class)
abstract class AppDatabaseV2 : RoomDatabase() {
    abstract fun dayLogDao(): DayLogDao
    abstract fun userSettingsDao(): UserSettingsDao
}
