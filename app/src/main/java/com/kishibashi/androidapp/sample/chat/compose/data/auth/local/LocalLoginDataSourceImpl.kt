package com.kishibashi.androidapp.sample.chat.compose.data.auth.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.kishibashi.androidapp.sample.chat.compose.data.auth.LoginSession
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json

class LocalLoginDataSourceImpl @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : LocalLoginDataSource {

    private val KEY_LOGIN_SESSION = stringPreferencesKey("login_session")
    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

    override val loginSession: Flow<LoginSession?>
        get() =
            dataStore.data.map { prefs ->
                prefs[KEY_LOGIN_SESSION]?.let { json.decodeFromString<LoginSession>(it) }
            }

    override suspend fun saveLoginSession(loginSession: LoginSession) {
        dataStore.edit { prefs ->
            prefs[KEY_LOGIN_SESSION] = json.encodeToString(loginSession)
        }
    }

    override suspend fun clearLoginSession() {
        dataStore.edit { it.remove(KEY_LOGIN_SESSION) }
    }
}
