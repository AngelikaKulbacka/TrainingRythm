package com.example.trainingrythm.model

import kotlinx.datetime.LocalDateTime

data class Workout(
    val id: String,
    val title: String,
    val startTime: LocalDateTime,
    val endTime: LocalDateTime,
    val exercises: List<Exercise>
)

data class Exercise(
    val id: String,
    val title: String,
    val sets: List<ExerciseSet>
)

data class ExerciseSet(
    val weightKg: Double?,
    val reps: Int?,
    val durationSeconds: Int?,
    val distanceMeters: Int?
)