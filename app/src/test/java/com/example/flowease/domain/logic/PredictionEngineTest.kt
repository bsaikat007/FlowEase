package com.example.flowease.core.domain

import com.example.flowease.core.model.CycleSummary
import com.example.flowease.core.model.DataQuality
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate

class PredictionEngineTest {

    @Test
    fun predictNextCycle_withRegularHistory_returnsHighQuality() {
        val today = LocalDate.now()
        val history = listOf(
            CycleSummary(startDate = today.minusDays(90), endDate = today.minusDays(62), lengthInDays = 28),
            CycleSummary(startDate = today.minusDays(62), endDate = today.minusDays(34), lengthInDays = 28),
            CycleSummary(startDate = today.minusDays(34), endDate = today.minusDays(6), lengthInDays = 28)
        )

        val result = PredictionEngine.predictNextCycle(history)

        assertEquals(28, (result.nextPeriodStart.toEpochDay() - history.last().startDate.toEpochDay()).toInt())
        assertEquals(DataQuality.HIGH, result.dataQuality)
    }

    @Test
    fun predictNextCycle_withIrregularHistory_returnsLowQuality() {
        val today = LocalDate.now()
        val history = listOf(
            CycleSummary(startDate = today.minusDays(100), endDate = today.minusDays(70), lengthInDays = 30),
            CycleSummary(startDate = today.minusDays(70), endDate = today.minusDays(45), lengthInDays = 25), // Variable
            CycleSummary(startDate = today.minusDays(45), endDate = today.minusDays(10), lengthInDays = 35)  // Variable
        )

        val result = PredictionEngine.predictNextCycle(history)

        assertEquals(DataQuality.LOW, result.dataQuality)
    }

    @Test
    fun predictNextCycle_withInsufficientHistory_returnsLowQuality() {
        val history = emptyList<CycleSummary>()
        
        val result = PredictionEngine.predictNextCycle(history, typicalCycleLength = 28)
        
        assertEquals(DataQuality.LOW, result.dataQuality)
    }
}
