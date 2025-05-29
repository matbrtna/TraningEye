package cz.cvut.fel.zan

// Uprav podle struktury tvého projektu

import android.content.Context
import android.net.Uri
import androidx.datastore.preferences.core.edit
import cz.cvut.fel.zan.UserPreferencesKeys.PROFILE_PICTURE_URI_KEY
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

import cz.cvut.fel.zan.entity.User
import androidx.core.net.toUri

object UserPreferencesManager {

    suspend fun saveUser(
        context: Context,
        username: String,
        name: String,
        lastName: String,
        weight: Float,
        height: Float
    ) {
        context.dataStore.edit { prefs ->
            prefs[UserPreferencesKeys.USERNAME] = username
            prefs[UserPreferencesKeys.NAME] = name
            prefs[UserPreferencesKeys.LASTNAME] = lastName
            prefs[UserPreferencesKeys.WEIGHT] = weight
            prefs[UserPreferencesKeys.HEIGHT] = height
        }
    }
    suspend fun saveProfilePictureUri(context: Context, uri: String) {
        context.dataStore.edit { preferences ->
            preferences[PROFILE_PICTURE_URI_KEY] = uri.toString()
        }
    }

    fun readProfilePictureUri(context: Context): Flow<Uri?> {
        return context.dataStore.data.map { preferences ->
            preferences[PROFILE_PICTURE_URI_KEY]?.toUri()
        }
    }

    fun readUser(context: Context): Flow<User> {
        return context.dataStore.data.map { prefs ->
            User(
                username = prefs[UserPreferencesKeys.USERNAME] ?: "",
                name = prefs[UserPreferencesKeys.NAME] ?: "",
                lastName = prefs[UserPreferencesKeys.LASTNAME] ?: "",
                weight = prefs[UserPreferencesKeys.WEIGHT] ?: 0f,
                height = prefs[UserPreferencesKeys.HEIGHT] ?: 0f
            )
        }
    }
}
