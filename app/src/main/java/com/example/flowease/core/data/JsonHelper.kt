package com.example.flowease.core.data

import com.example.flowease.core.model.DayLog
import com.example.flowease.core.model.UserSettings
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import java.time.LocalDate

// Simple wrapper model for export
data class ExportData(
    val exportDate: String = LocalDate.now().toString(),
    val settings: UserSettings?,
    val logs: List<DayLog>
)

class JsonHelper {
    private val gson: Gson = GsonBuilder().setPrettyPrinting().create()

    fun createExportJson(settings: UserSettings?, logs: List<DayLog>): String {
        val data = ExportData(settings = settings, logs = logs)
        return gson.toJson(data)
    }
}
