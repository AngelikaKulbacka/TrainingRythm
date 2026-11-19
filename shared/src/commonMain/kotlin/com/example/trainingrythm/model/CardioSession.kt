package com.example.trainingrythm.model

import kotlinx.datetime.LocalDateTime

enum class CardioType {
    TREADMILL,
    WALKING
}

data class CardioSession(
    val id: String,
    val type: CardioType,
    val startTime: LocalDateTime,
    val durationMinutes: Int,
    val distanceMeters: Int?,
    val steps: Int?,
    val caloriesKcal: Int?
)