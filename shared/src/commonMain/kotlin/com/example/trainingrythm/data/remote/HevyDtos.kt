package com.example.trainingrythm.data.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WorkoutsPageDto(
    val page: Int,
    @SerialName("page_count")
    val pageCount: Int,
    val workouts: List<WorkoutDto> = emptyList()
)

@Serializable
data class WorkoutDto(
    val id: String,
    val title: String? = null,
    @SerialName("start_time")
    val startTime: String,
    @SerialName("end_time")
    val endTime: String,
    val exercises: List<ExerciseDto> = emptyList()
)

@Serializable
data class ExerciseDto(
    val title: String,
    @SerialName("exercise_template_id")
    val exerciseTemplateId: String,
    val sets: List<SetDto> = emptyList()
)

@Serializable
data class SetDto(
    val type: String? = null,
    @SerialName("weight_kg")
    val weightKg: Double? = null,
    val reps: Int? = null,
    @SerialName("distance_meters")
    val distanceMeters: Double? = null,
    @SerialName("duration_seconds")
    val durationSeconds: Double? = null
)