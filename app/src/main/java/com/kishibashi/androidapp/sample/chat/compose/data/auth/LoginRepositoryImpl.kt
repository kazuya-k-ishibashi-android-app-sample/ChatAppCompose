package com.kishibashi.androidapp.sample.chat.compose.data.auth

import com.kishibashi.androidapp.sample.chat.compose.data.auth.local.LocalLoginDataSource
import com.kishibashi.androidapp.sample.chat.compose.data.auth.remote.RemoteAuthDataSource
import com.kishibashi.androidapp.sample.chat.compose.data.auth.remote.RemoteUserDataSource
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class LoginRepositoryImpl @Inject constructor(
    private val remoteAuthDataSource: RemoteAuthDataSource,
    private val remoteUserDataSource: RemoteUserDataSource,
    private val localLoginDataSource: LocalLoginDataSource
) : LoginRepository {

    override val loginSession: Flow<LoginSession?> =
        localLoginDataSource.loginSession

    override suspend fun login(username: String, password: String) {
        val token = remoteAuthDataSource.auth(username, password)
        val user = remoteUserDataSource.fetchUser(token)
        localLoginDataSource.saveLoginSession(LoginSession(authToken = token, user = user))
    }

    override suspend fun logout() {
        localLoginDataSource.clearLoginSession()
    }

    override suspend fun refreshUser() {
        val session = loginSession.first() ?: return    // 未ログイン時は何もしない

        val updatedUser = remoteUserDataSource.fetchUser(session.authToken)
        localLoginDataSource.saveLoginSession(session.copy(user = updatedUser))
    }
}
