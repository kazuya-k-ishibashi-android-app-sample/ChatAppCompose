package com.kishibashi.androidapp.sample.chat.compose.data.auth.remote

import com.kishibashi.androidapp.sample.chat.compose.data.auth.User

interface RemoteUserDataSource {
    suspend fun fetchUser(authToken: String): User
}
