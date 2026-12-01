package com.example.trainingrythm.data

import android.content.Context

fun createProfileRepository(context: Context): ProfileRepository =
    ProfileRepository(
        createDataStore {
            context.filesDir.resolve(DATA_STORE_FILE_NAME).absolutePath
        }
    )