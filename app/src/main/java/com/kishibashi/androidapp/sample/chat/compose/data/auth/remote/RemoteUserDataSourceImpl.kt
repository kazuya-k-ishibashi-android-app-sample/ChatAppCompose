package com.kishibashi.androidapp.sample.chat.compose.data.auth.remote

import com.kishibashi.androidapp.sample.chat.compose.data.auth.User
import jakarta.inject.Inject

class RemoteUserDataSourceImpl @Inject constructor(
    private val userApi: UserApi
) : RemoteUserDataSource {

    override suspend fun fetchUser(authToken: String): User {
        val response: UserResponse = userApi.getUser(
            userId = authToken,
            authorization = "Bearer $authToken"
        )
        return User(
            id = response.id,
            name = response.name
        )
    }
}
