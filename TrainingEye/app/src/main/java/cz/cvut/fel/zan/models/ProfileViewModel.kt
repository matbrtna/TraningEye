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
import androidx.compose.runtime.collectAsState
import kotlinx.coroutines.launch


class ProfileViewModel(private val context: Context) : ViewModel() {
    val userFlow: StateFlow<User> = UserPreferencesManager.readUser(context)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = User("", "", "", 0f, 0f)
        )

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

    fun saveProfilePictureUri(uri: Uri) {
        viewModelScope.launch {
            UserPreferencesManager.saveProfilePictureUri(context, uri)
        }
    }

    val profilePictureUriFlow: StateFlow<Uri?> =
        UserPreferencesManager.readProfilePictureUri(context)
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)
}