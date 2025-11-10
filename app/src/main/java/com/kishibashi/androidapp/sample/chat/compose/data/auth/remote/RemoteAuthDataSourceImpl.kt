package com.kishibashi.androidapp.sample.chat.compose.data.auth.remote

import jakarta.inject.Inject

class RemoteAuthDataSourceImpl @Inject constructor(
    private val authApi: AuthApi
) : RemoteAuthDataSource {

    override suspend fun auth(username: String, password: String): String {
        val response: AuthResponse = authApi.auth(AuthRequest(username, password))
        return response.authToken
    }
}
