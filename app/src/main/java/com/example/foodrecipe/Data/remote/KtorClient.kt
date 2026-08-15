package com.example.foodrecipe.Data.remote

import androidx.compose.ui.text.style.TextDirection.Companion.Content
import io.ktor.client.HttpClient
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.HttpRequestRetry
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

// content negotiation kaa use hota he server se jobhi json data aata he vuse automatically model me convert kardena
object KtorClient {

    val client = HttpClient(Android) {
        install(ContentNegotiation) {
            json(
                Json {
                    ignoreUnknownKeys = true
                }
            )
        }
        
        install(HttpTimeout) {
            requestTimeoutMillis = 20000
            connectTimeoutMillis = 20000
            socketTimeoutMillis = 20000
        }

        install(HttpRequestRetry) {
            retryOnException(maxRetries = 3)
            exponentialDelay()
        }
    }

    const val BASE_URL = "https://dummyjson.com/"
//    const val RECIPIE = "$BASE_URL/recipes"

}