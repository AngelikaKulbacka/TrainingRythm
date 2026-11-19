package com.example.trainingrythm.model

import kotlin.math.abs

enum class Sex {
    FEMALE,
    MALE
}

data class UserProfile(
    val age: Int,
    val sex: Sex,
    val heightCm: Int,
    val weightKg: Double,
    val targetWeightKg: Double?
) {
    fun kgToGoal(currentWeightKg: Double): Double? =
        targetWeightKg?.let { abs(currentWeightKg - it) }
}