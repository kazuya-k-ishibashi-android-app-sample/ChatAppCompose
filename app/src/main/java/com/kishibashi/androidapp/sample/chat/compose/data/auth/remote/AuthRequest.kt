package com.kishibashi.androidapp.sample.chat.compose.data.auth.remote

import kotlinx.serialization.Serializable

@Serializable
data class AuthRequest(
    val username: String,
    val password: String
)
