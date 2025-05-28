package cz.cvut.fel.zan

import android.content.Context
import androidx.datastore.preferences.core.Preferences
//import androidx.datastore.preferences.core.preferencesKey
import androidx.datastore.preferences.preferencesDataStore
// Tady je to místo!
val Context.dataStore by preferencesDataStore(name = "user_prefs")
//val USERNAME_KEY = preferencesKey<String>("username")
