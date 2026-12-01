package com.example.trainingrythm.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.parameter
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

private const val BASE_URL = "https://api.hevyapp.com/v1"

internal val hevyJson = Json { ignoreUnknownKeys = true }

class HevyApi(
    private val apiKey: String,
    private val client: HttpClient
) {
    suspend fun getWorkouts(page: Int, pageSize: Int = 10): WorkoutsPageDto =
        client.get("$BASE_URL/workouts") {
            header("api-key", apiKey)
            parameter("page", page)
            parameter("pageSize", pageSize)
        }.body()

    suspend fun getAllWorkouts(): List<WorkoutDto> {
        val result = mutableListOf<WorkoutDto>()
        var page = 1
        do {
            val response = getWorkouts(page)
            result += response.workouts
            page++
        } while (page <= response.pageCount)
        return result
    }
}

fun createHevyApi(apiKey: String): HevyApi {
    val client = HttpClient {
        expectSuccess = true
        install(ContentNegotiation) {
            json(hevyJson)
        }
    }
    return HevyApi(apiKey, client)
}