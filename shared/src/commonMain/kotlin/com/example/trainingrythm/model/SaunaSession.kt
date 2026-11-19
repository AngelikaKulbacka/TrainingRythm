package com.example.trainingrythm.model

import kotlinx.datetime.LocalDate

data class SaunaSession(
    val date: LocalDate,
    val rounds: Int,
    val minutesPerRound: Int
) {
    val totalMinutes: Int
        get() = rounds * minutesPerRound
}