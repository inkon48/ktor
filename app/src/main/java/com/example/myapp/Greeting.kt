package com.example.myapp

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText

class Greeting {
    private val client = HttpClient()

    suspend fun greet(): String {
        val response = client.get("https://inkon.pythonanywhere.com/snap/v1/photos/")
        return response.bodyAsText()
    }
}