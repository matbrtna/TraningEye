package cz.cvut.fel.zan


import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

object UserPreferencesKeys {
    val USERNAME = stringPreferencesKey("username")
    val NAME = stringPreferencesKey("name")
    val LASTNAME = stringPreferencesKey("lastname")
    val WEIGHT = floatPreferencesKey("weight")
    val HEIGHT = floatPreferencesKey("height")
    val PROFILE_PICTURE_URI_KEY = stringPreferencesKey("profile_picture_uri")
    val PROFILE_PIC_KEY = stringPreferencesKey("profile_picture_path")
}
