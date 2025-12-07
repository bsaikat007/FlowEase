package com.example.flowease.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.flowease.ui.theme.FertileTeal
import com.example.flowease.ui.theme.PeriodRed
import com.example.flowease.ui.theme.SageGreen40
import java.time.LocalDate
import java.time.YearMonth

@Composable
fun CalendarView(
    currentMonth: YearMonth,
    selectedDate: LocalDate,
    periodDays: List<LocalDate>,
    fertileDays: List<LocalDate>,
    onDateSelected: (LocalDate) -> Unit
) {
    Column {
        // Month Header
        Text(
            text = "${currentMonth.month.name} ${currentMonth.year}",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        // Days Header (S M T W T F S)
        Row(modifier = Modifier.fillMaxWidth()) {
            listOf("S", "M", "T", "W", "T", "F", "S").forEach { day ->
                Text(
                    text = day,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Calendar Grid
        val daysInMonth = currentMonth.lengthOfMonth()
        val firstDayOfWeek = currentMonth.atDay(1).dayOfWeek.value % 7 // Sunday=0, Monday=1... Adjust logic if needed

        LazyVerticalGrid(
            columns = GridCells.Fixed(7),
            modifier = Modifier.height(300.dp) // Fixed height for simplicity
        ) {
            // Empty slots for start of month
            items(firstDayOfWeek) {
                Box(modifier = Modifier.size(40.dp))
            }

            // Days
            items(daysInMonth) { day ->
                val date = currentMonth.atDay(day + 1)
                val isSelected = date == selectedDate
                val isPeriod = periodDays.contains(date)
                val isFertile = fertileDays.contains(date) && !isPeriod

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(40.dp)
                        .padding(2.dp)
                        .clip(CircleShape)
                        .background(
                            when {
                                isSelected -> MaterialTheme.colorScheme.primary
                                isPeriod -> PeriodRed
                                isFertile -> FertileTeal
                                else -> Color.Transparent
                            }
                        )
                        .clickable { onDateSelected(date) }
                ) {
                    Text(
                        text = (day + 1).toString(),
                        color = if (isSelected || isPeriod || isFertile) Color.White else MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}
