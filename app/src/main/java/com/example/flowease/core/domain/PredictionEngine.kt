package com.example.flowease.core.domain

import com.example.flowease.core.model.CycleSummary
import com.example.flowease.core.model.DataQuality
import com.example.flowease.core.model.PredictedCycle
import java.time.LocalDate
import java.time.temporal.ChronoUnit
import kotlin.math.pow
import kotlin.math.sqrt

object PredictionEngine {

    fun predictNextCycle(
        history: List<CycleSummary>,
        typicalCycleLength: Int = 28
    ): PredictedCycle {
        
        // 1. Calculate Average Cycle Length
        val cycleLengths = history.map { it.lengthInDays }
        val (averageLength, stdDev) = if (cycleLengths.isNotEmpty()) {
            calculateStats(cycleLengths)
        } else {
            Pair(typicalCycleLength.toDouble(), 0.0)
        }

        // 2. Determine Data Quality
        val dataQuality = when {
            history.size < 3 -> DataQuality.LOW
            stdDev > 5.0 -> DataQuality.LOW // Highly irregular
            stdDev > 2.0 -> DataQuality.MEDIUM
            else -> DataQuality.HIGH
        }

        // 3. Predict Dates
        val lastPeriodStart = history.maxByOrNull { it.startDate }?.startDate ?: LocalDate.now()
        val nextPeriodStart = lastPeriodStart.plusDays(averageLength.toLong())
        
        val ovulationDate = nextPeriodStart.minusDays(14)
        val fertileStart = ovulationDate.minusDays(5)
        val fertileEnd = ovulationDate.plusDays(1)

        return PredictedCycle(
            nextPeriodStart = nextPeriodStart,
            ovulationDate = ovulationDate,
            fertileWindowStart = fertileStart,
            fertileWindowEnd = fertileEnd,
            dataQuality = dataQuality
        )
    }

    private fun calculateStats(numbers: List<Int>): Pair<Double, Double> {
        if (numbers.isEmpty()) return Pair(0.0, 0.0)
        
        val mean = numbers.average()
        val variance = numbers.map { (it - mean).pow(2) }.average()
        val stdDev = sqrt(variance)
        
        return Pair(mean, stdDev)
    }
    
    // Helper to extract periods from raw logs and create CycleSummaries
    // This would typically live in a UseCase, but putting here for logic proximity
}
