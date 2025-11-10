package com.kishibashi.androidapp.sample.chat.compose.data.auth

import kotlinx.coroutines.flow.Flow

interface LoginRepository {
    val loginSession: Flow<LoginSession?>

    suspend fun login(username: String, password: String)
    suspend fun logout()
    suspend fun refreshUser()
}
