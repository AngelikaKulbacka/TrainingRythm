package com.example.trainingrythm.model

import kotlinx.datetime.LocalDate

enum class DayType {
    TRAINING,
    REST
}

data class DaySummary(
    val date: LocalDate,
    val workouts: List<Workout>,
    val cardio: List<CardioSession>,
    val sauna: SaunaSession?
) {
    val dayType: DayType
        get() = if (workouts.isNotEmpty()) DayType.TRAINING else DayType.REST

    val totalSteps: Int
        get() = cardio.sumOf { it.steps ?: 0 }

    val saunaText: String
        get() = sauna?.let { "${it.totalMinutes} min" } ?: "None"
}