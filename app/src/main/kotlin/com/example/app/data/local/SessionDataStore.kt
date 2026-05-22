package com.example.app.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.app.domain.model.UserSession
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.sessionDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "uni_portal_session",
)

@Singleton
class SessionDataStore @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private val dataStore = context.sessionDataStore

    val session: Flow<UserSession?> = dataStore.data.map { prefs ->
        val studentId = prefs[Keys.STUDENT_ID] ?: return@map null
        val email = prefs[Keys.EMAIL] ?: return@map null
        val fullName = prefs[Keys.FULL_NAME] ?: return@map null
        UserSession(studentId = studentId, email = email, fullName = fullName)
    }

    suspend fun save(session: UserSession) {
        dataStore.edit { prefs ->
            prefs[Keys.STUDENT_ID] = session.studentId
            prefs[Keys.EMAIL] = session.email
            prefs[Keys.FULL_NAME] = session.fullName
        }
    }

    suspend fun clear() {
        dataStore.edit { it.clear() }
    }

    private object Keys {
        val STUDENT_ID = stringPreferencesKey("student_id")
        val EMAIL = stringPreferencesKey("email")
        val FULL_NAME = stringPreferencesKey("full_name")
    }
}
