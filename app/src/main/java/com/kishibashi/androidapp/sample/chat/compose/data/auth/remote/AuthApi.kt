package com.kishibashi.androidapp.sample.chat.compose.data.auth.remote

import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {

    @POST("auth")
    suspend fun auth(
        @Body request: AuthRequest
    ): AuthResponse
}
