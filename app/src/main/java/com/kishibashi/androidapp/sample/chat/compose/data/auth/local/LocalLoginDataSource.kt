package com.kishibashi.androidapp.sample.chat.compose.data.auth.local

import com.kishibashi.androidapp.sample.chat.compose.data.auth.LoginSession
import kotlinx.coroutines.flow.Flow

interface LocalLoginDataSource {
    val loginSession: Flow<LoginSession?>
    suspend fun saveLoginSession(loginSession: LoginSession)
    suspend fun clearLoginSession()
}
