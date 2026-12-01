package com.example.trainingrythm.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.trainingrythm.model.Sex
import com.example.trainingrythm.model.UserProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ProfileRepository(
    private val dataStore: DataStore<Preferences>
) {
    private object Keys {
        val AGE = intPreferencesKey("age")
        val SEX = stringPreferencesKey("sex")
        val HEIGHT_CM = intPreferencesKey("height_cm")
        val WEIGHT_KG = doublePreferencesKey("weight_kg")
        val TARGET_WEIGHT_KG = doublePreferencesKey("target_weight_kg")
    }

    val profile: Flow<UserProfile?> = dataStore.data.map { prefs ->
        val age = prefs[Keys.AGE] ?: return@map null
        val sex = prefs[Keys.SEX] ?: return@map null
        val height = prefs[Keys.HEIGHT_CM] ?: return@map null
        val weight = prefs[Keys.WEIGHT_KG] ?: return@map null

        UserProfile(
            age = age,
            sex = Sex.valueOf(sex),
            heightCm = height,
            weightKg = weight,
            targetWeightKg = prefs[Keys.TARGET_WEIGHT_KG]
        )
    }

    suspend fun save(profile: UserProfile) {
        dataStore.edit { prefs ->
            prefs[Keys.AGE] = profile.age
            prefs[Keys.SEX] = profile.sex.name
            prefs[Keys.HEIGHT_CM] = profile.heightCm
            prefs[Keys.WEIGHT_KG] = profile.weightKg

            val target = profile.targetWeightKg
            if (target != null) prefs[Keys.TARGET_WEIGHT_KG] = target
            else prefs.remove(Keys.TARGET_WEIGHT_KG)
        }
    }
}