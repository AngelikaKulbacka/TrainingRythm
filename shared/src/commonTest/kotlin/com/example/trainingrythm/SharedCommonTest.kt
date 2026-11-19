package com.example.trainingrythm

import com.example.trainingrythm.model.DaySummary
import com.example.trainingrythm.model.DayType
import com.example.trainingrythm.model.SaunaSession
import com.example.trainingrythm.model.Workout
import com.example.trainingrythm.model.weekStats
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlin.test.Test
import kotlin.test.assertEquals

class SharedCommonTest {

    private fun workoutOn(date: LocalDate) = Workout(
        id = date.toString(),
        title = "Test",
        startTime = LocalDateTime(date.year, date.month, date.day, 10, 0),
        endTime = LocalDateTime(date.year, date.month, date.day, 11, 0),
        exercises = emptyList()
    )

    private fun trainingDay(date: LocalDate) = DaySummary(
        date = date,
        workouts = listOf(workoutOn(date)),
        cardio = emptyList(),
        sauna = null
    )

    @Test
    fun weekStatsCountsOnlyLast7Days() {
        val today = LocalDate(2026, 11, 19)

        val days = listOf(
            trainingDay(LocalDate(2026, 11, 19)), //today -> counts
            trainingDay(LocalDate(2026, 11, 13)), //6 days ago -> counts
            trainingDay(LocalDate(2026, 11, 12)), //7 days ago -> ignored
            DaySummary(
                date = LocalDate(2026, 11, 15),
                workouts = emptyList(),
                cardio = emptyList(),
                sauna = SaunaSession(
                    date = LocalDate(2026, 11, 15),
                    rounds = 3,
                    minutesPerRound = 15
                )
            )
        )

        val stats = weekStats(days, today)

        assertEquals(2, stats.lifts)
        assertEquals(5, stats.restDays)
        assertEquals(45, stats.saunaMinutes)
    }

    @Test
    fun dayWithoutWorkoutIsRestDay() {
        val day = DaySummary(
            date = LocalDate(2026, 11, 19),
            workouts = emptyList(),
            cardio = emptyList(),
            sauna = null
        )

        assertEquals(DayType.REST, day.dayType)
        assertEquals("None", day.saunaText)
    }
}