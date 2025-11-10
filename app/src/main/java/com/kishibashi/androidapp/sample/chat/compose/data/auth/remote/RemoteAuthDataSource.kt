package com.kishibashi.androidapp.sample.chat.compose.data.auth.remote

interface RemoteAuthDataSource {
    suspend fun auth(username: String, password: String): String
}
