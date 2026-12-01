package com.example.trainingrythm.ui.profile

import com.example.trainingrythm.model.Sex
import com.example.trainingrythm.model.UserProfile

data class ProfileForm(
    val age: String = "",
    val sex: Sex = Sex.FEMALE,
    val heightCm: String = "",
    val weightKg: String = "",
    val targetWeightKg: String = "",
    val error: String? = null
) {
    fun toProfileOrNull(): UserProfile? {
        val age = age.trim().toIntOrNull()?.takeIf { it in 10..120 } ?: return null
        val height = heightCm.trim().toIntOrNull()?.takeIf { it in 100..250 } ?: return null
        val weight = weightKg.trim().toDecimalOrNull()?.takeIf { it in 30.0..300.0 } ?: return null
        val target = if (targetWeightKg.isBlank()) {
            null
        } else {
            targetWeightKg.trim().toDecimalOrNull()?.takeIf { it in 30.0..300.0 } ?: return null
        }
        return UserProfile(
            age = age,
            sex = sex,
            heightCm = height,
            weightKg = weight,
            targetWeightKg = target
        )
    }

    companion object {
        fun from(profile: UserProfile) = ProfileForm(
            age = profile.age.toString(),
            sex = profile.sex,
            heightCm = profile.heightCm.toString(),
            weightKg = profile.weightKg.toString(),
            targetWeightKg = profile.targetWeightKg?.toString() ?: ""
        )
    }
}

private fun String.toDecimalOrNull(): Double? = trim().replace(',', '.').toDoubleOrNull()