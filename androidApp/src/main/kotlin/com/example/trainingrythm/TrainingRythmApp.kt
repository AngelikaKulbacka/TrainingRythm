package com.example.trainingrythm

import android.app.Application
import com.example.trainingrythm.data.ProfileRepository
import com.example.trainingrythm.data.createProfileRepository
import com.example.trainingrythm.data.remote.HevyApi
import com.example.trainingrythm.data.remote.createHevyApi

class TrainingRythmApp : Application() {
    val profileRepository: ProfileRepository by lazy {
        createProfileRepository(this)
    }
    val hevyApi: HevyApi by lazy {
        createHevyApi(BuildConfig.HEVY_API_KEY)
    }
}