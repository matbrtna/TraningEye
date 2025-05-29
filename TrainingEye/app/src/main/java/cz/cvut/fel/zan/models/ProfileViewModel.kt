package cz.cvut.fel.zan.models

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.cvut.fel.zan.UserPreferencesManager
import cz.cvut.fel.zan.entity.User
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import cz.cvut.fel.zan.UserPreferencesKeys.PROFILE_PIC_KEY
import cz.cvut.fel.zan.dataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.File


class ProfileViewModel(private val context: Context) : ViewModel() {
    val userFlow: StateFlow<User> = UserPreferencesManager.readUser(context)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = User("", "", "", 0f, 0f)
        )

    val retrofit = Retrofit.Builder()
        .baseUrl("https://tvuj.server.cz/api/") // Změň na vlastní endpoint
        .addConverterFactory(GsonConverterFactory.create())
        .build()

//    val trainingApi = retrofit.create(TrainingApiService::class.java)
    fun saveUser(user: User) {
        viewModelScope.launch {
            UserPreferencesManager.saveUser(
                context,
                user.username,
                user.name,
                user.lastName,
                user.weight,
                user.height
            )
        }
    }

//    fun saveProfilePictureUri(uri: Uri) {
//        viewModelScope.launch {
//            UserPreferencesManager.saveProfilePictureUri(context, uri)
//        }
//    }
    fun saveProfilePictureUri(uri: Uri) {
    viewModelScope.launch {
        val inputStream = context.contentResolver.openInputStream(uri)
        val file = File(context.filesDir, "profile.jpg")
        inputStream?.use { input ->
            file.outputStream().use { output ->
                input.copyTo(output)
            }
        }

        // Save path (can be just name, depending on your needs)
        UserPreferencesManager.saveProfilePictureUri(context, file.toURI().toString())
    }
}
    fun readProfilePictureUri(context: Context): Flow<Uri?> = flow {
        val uriString = context.dataStore.data.map { it[PROFILE_PIC_KEY] ?: "" }.first()
        val file = File(context.filesDir, "profile.jpg")
        emit(if (file.exists()) Uri.fromFile(file) else null)
    }

    val profilePictureUriFlow: StateFlow<Uri?> =
        UserPreferencesManager.readProfilePictureUri(context)
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)
}