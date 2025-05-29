import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import  cz.cvut.fel.zan.models.ProfileViewModel
import cz.cvut.fel.zan.R
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import cz.cvut.fel.zan.entity.User
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.graphicsLayer
import coil.compose.rememberAsyncImagePainter


@Composable
fun ProfileView() {
    val context = LocalContext.current
    val viewModel = remember { ProfileViewModel(context) }
    val user by viewModel.userFlow.collectAsState()
//    val profileUri by viewModel.profilePictureUriFlow.collectAsState()
    val profileUri by viewModel.profilePictureUriFlow
        .collectAsState(initial = null)

    var isEditing by rememberSaveable { mutableStateOf(false) }

    var username by rememberSaveable { mutableStateOf(user.username) }
    var name by rememberSaveable { mutableStateOf(user.name) }
    var lastName by rememberSaveable { mutableStateOf(user.lastName) }
    var weight by rememberSaveable { mutableStateOf(user.weight.toString()) }
    var height by rememberSaveable { mutableStateOf(user.height.toString()) }
    var imageUri by rememberSaveable { mutableStateOf<Uri?>(profileUri) }
//    val imagePickerLauncher = rememberLauncherForActivityResult(
//        contract = ActivityResultContracts.GetContent()
//    ) { uri: Uri? ->
//        uri?.let {
//            viewModel.saveProfilePictureUri(it)
//        }
//    }
    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            viewModel.saveProfilePictureUri(it)
        }
    }

    var visible by remember { mutableStateOf(false) }

    // Animace opacity a scale
    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(durationMillis = 800)
    )
    val scale by animateFloatAsState(
        targetValue = if (visible) 1f else 0.95f,
        animationSpec = tween(durationMillis = 800)
    )

    // Spustit animaci při prvním zobrazení
    LaunchedEffect(Unit) {
        visible = true
    }

// Launcher pro výběr obrázku

    Surface(
        modifier = Modifier.fillMaxSize().systemBarsPadding().graphicsLayer(
            alpha = alpha,
            scaleX = scale,
            scaleY = scale,),
            color = MaterialTheme.colorScheme.background
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("User profile", style = MaterialTheme.typography.headlineMedium)
                    Spacer(Modifier.height(16.dp))

                    if (profileUri != null) {
                        Image(
                            painter = rememberAsyncImagePainter(profileUri),
                            contentDescription = "Profile Picture",
                            modifier = Modifier
                                .size(120.dp)
                                .clip(CircleShape)
                        )
                    } else {
                        Image(
                            painter = painterResource(R.drawable.profile_picture), // záložní obrázek
                            contentDescription = "Default Profile Picture",
                            modifier = Modifier
                                .size(120.dp)
                                .clip(CircleShape)
                        )
                    }

                    Spacer(Modifier.height(8.dp))

                    Button(onClick = {
                        imagePickerLauncher.launch("image/*")
                    }) {
                        Text("Change profile picture")
                    }
                    Spacer(Modifier.height(24.dp))

                    if (isEditing) {
                        // EDIT MODE
                        OutlinedTextField(
                            value = username,
                            onValueChange = { username = it },
                            label = { Text("Username") })
                        OutlinedTextField(
                            value = name,
                            onValueChange = { name = it },
                            label = { Text("Name") })
                        OutlinedTextField(
                            value = lastName,
                            onValueChange = { lastName = it },
                            label = { Text("Last Name") })
                        OutlinedTextField(
                            value = weight,
                            onValueChange = { weight = it },
                            label = { Text("Weight (kg)") })
                        OutlinedTextField(
                            value = height,
                            onValueChange = { height = it },
                            label = { Text("Height (m)") })

                        Spacer(Modifier.height(16.dp))
                        Button(onClick = {
                            val w = weight.toFloatOrNull() ?: 0f
                            val h = height.toFloatOrNull() ?: 0f
                            val updatedUser = User(username, name, lastName, w, h)
                            viewModel.saveUser(updatedUser)
                            isEditing = false
                        }) {
                            Text("Save")
                        }
                    } else {
                        // READ-ONLY MODE
                        Text("Username: ${user.username}", fontSize = 18.sp)
                        Spacer(Modifier.height(8.dp))
                        Text("Name: ${user.name} ${user.lastName}", fontSize = 18.sp)
                        Spacer(Modifier.height(8.dp))
                        Text("Weight: ${user.weight} kg", fontSize = 18.sp)
                        Spacer(Modifier.height(8.dp))
                        Text("Height: ${user.height} m", fontSize = 18.sp)
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "BMI: ${String.format("%.2f", user.bmi)}",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(Modifier.height(16.dp))
                        Button(onClick = {
                            // Přepnout do editačního režimu
                            username = user.username
                            name = user.name
                            lastName = user.lastName
                            weight = user.weight.toString()
                            height = user.height.toString()
                            isEditing = true
                        }) {
                            Text("Edit")
                        }
                    }
                }
            }
        }
}
