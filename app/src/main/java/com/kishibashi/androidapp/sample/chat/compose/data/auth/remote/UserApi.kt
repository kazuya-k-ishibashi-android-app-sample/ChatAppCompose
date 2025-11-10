package com.kishibashi.androidapp.sample.chat.compose.data.auth.remote

import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Path

interface UserApi {

    @GET("users/{userId}")
    suspend fun getUser(
        @Path("userId") userId: String,
        @Header("Authorization") authorization: String
    ): UserResponse
}
