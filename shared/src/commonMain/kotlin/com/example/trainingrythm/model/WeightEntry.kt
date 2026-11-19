package com.example.trainingrythm.model

import kotlinx.datetime.LocalDate

data class WeightEntry(
    val date: LocalDate,
    val weightKg: Double
)