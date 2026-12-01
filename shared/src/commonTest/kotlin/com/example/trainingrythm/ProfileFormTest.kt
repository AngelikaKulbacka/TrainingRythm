package com.example.trainingrythm

import com.example.trainingrythm.model.Sex
import com.example.trainingrythm.ui.profile.ProfileForm
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

class ProfileFormTest {

    @Test
    fun validFormBecomesProfile() {
        val form = ProfileForm(
            age = "28",
            sex = Sex.FEMALE,
            heightCm = "168",
            weightKg = "59,5",
            targetWeightKg = "55"
        )
        val profile = form.toProfileOrNull()
        assertEquals(
            expected = 59.5,
            actual = profile?.weightKg
        )
        assertEquals(
            expected = 55.0,
            actual = profile?.targetWeightKg
        )
    }

    @Test
    fun emptyTargetIsAllowed() {
        val form = ProfileForm(
            age = "28",
            sex = Sex.FEMALE,
            heightCm = "168",
            weightKg = "50"
        )
        val profile = form.toProfileOrNull()
        assertNotNull(actual = profile)
        assertNull(
            actual = form.toProfileOrNull()?.targetWeightKg
        )
    }

    @Test
    fun missingAgeIsInvalid() {
        val form = ProfileForm(
            age = "",
            heightCm = "168",
            weightKg = "60"
        )
        assertNull(
            actual = form.toProfileOrNull()
        )
    }
}