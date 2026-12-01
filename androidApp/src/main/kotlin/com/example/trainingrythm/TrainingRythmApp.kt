package com.example.trainingrythm

import android.app.Application
import com.example.trainingrythm.data.ProfileRepository
import com.example.trainingrythm.data.createProfileRepository

class TrainingRythmApp : Application() {
    val profileRepository: ProfileRepository by lazy {
        createProfileRepository(this)
    }
}