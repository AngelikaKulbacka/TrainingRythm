package com.example.trainingrythm

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform