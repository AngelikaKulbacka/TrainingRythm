package com.example.trainingrythm.model

import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalDate
import kotlinx.datetime.minus

data class WeekStats(
    val lifts: Int,
    val restDays: Int,
    val walkingMinutes: Int,
    val saunaMinutes: Int
)

fun weekStats(days: List<DaySummary>, today: LocalDate): WeekStats {
    val from = today.minus(6, DateTimeUnit.DAY)
    val week = days.filter { it.date in from..today }
    val trainingDays = week.count { it.dayType == DayType.TRAINING }

    return WeekStats(
        lifts = week.sumOf { it.workouts.size },
        restDays = 7 - trainingDays,
        walkingMinutes = week.sumOf { day -> day.cardio.sumOf { it.durationMinutes } },
        saunaMinutes = week.sumOf { it.sauna?.totalMinutes ?: 0 }
    )
}