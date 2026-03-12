package cz.cvut.fel.zan.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import cz.cvut.fel.zan.database.TrainingDatabase
import cz.cvut.fel.zan.factories.TrainingDetailViewModelFactory
import cz.cvut.fel.zan.models.TrainingDetailViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrainingDetailScreen(trainingId: Int) {
    val context = LocalContext.current
    val dao = remember { TrainingDatabase.getDatabase(context).dao }
    val viewModel: TrainingDetailViewModel = viewModel(factory = TrainingDetailViewModelFactory(dao))

    val trainingState by viewModel.training.collectAsState()
    val training = trainingState
    var showErrorDialog by remember { mutableStateOf(false) }
    var visible by remember { mutableStateOf(false) }

    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(durationMillis = 600)
    )
    val scale by animateFloatAsState(
        targetValue = if (visible) 1f else 0.95f,
        animationSpec = tween(durationMillis = 600)
    )

    LaunchedEffect(Unit) {
        viewModel.loadTraining(trainingId)
        visible = true
    }

    if (training != null) {
        var isEditing by rememberSaveable { mutableStateOf(false) }
        var type by rememberSaveable { mutableStateOf(training.type) }
        var location by rememberSaveable { mutableStateOf(training.location) }
        var dateText by rememberSaveable { mutableStateOf(training.date) }
        var burntCalories by rememberSaveable { mutableStateOf(training.burntCalories.toString()) }
        var duration by rememberSaveable { mutableStateOf(training.duration.toString()) }
        var description by rememberSaveable { mutableStateOf(training.description) }

        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .graphicsLayer(alpha = alpha, scaleX = scale, scaleY = scale),
            topBar = {
                TopAppBar(
                    title = { Text("Training Detail", style = MaterialTheme.typography.titleLarge) },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        titleContentColor = MaterialTheme.colorScheme.onPrimary,
                        actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    actions = {
                        IconButton(onClick = { isEditing = !isEditing }) {
                            Icon(
                                imageVector = if (isEditing) Icons.Default.Check else Icons.Default.Edit,
                                contentDescription = if (isEditing) "Save" else "Edit"
                            )
                        }
                    }
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(20.dp)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.Top
            ) {
                if (isEditing) {
                    TrainingTextField("Type of training", type) { type = it }
                    TrainingTextField("Place", location) { location = it }
                    TrainingTextField("Date (dd/MM/yyyy)", dateText) { dateText = it }
                    TrainingTextField("Burnt calories", burntCalories, KeyboardType.Number) { burntCalories = it }
                    TrainingTextField("Duration (minutes)", duration, KeyboardType.Number) { duration = it }
                    TrainingTextField("Notes", description, multiline = true) { description = it }

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = {
                            val parsedDate = try {
                                LocalDate.parse(dateText, DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                            } catch (e: DateTimeParseException) {
                                null
                            }
                            val calories = burntCalories.toIntOrNull()
                            val durationMinutes = duration.toIntOrNull()

                            if (parsedDate != null && calories != null && durationMinutes != null) {
                                val updated = training.copy(
                                    type = type,
                                    location = location,
                                    date = parsedDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                                    burntCalories = calories,
                                    duration = durationMinutes,
                                    description = description
                                )
                                viewModel.updateTraining(updated)
                                isEditing = false
                            } else {
                                showErrorDialog = true
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                    ) {
                        Text("Save Changes", style = MaterialTheme.typography.titleLarge)
                    }
                } else {
                    DetailItem("Type", type)
                    DetailItem("Place", location)
                    DetailItem("Date", dateText)
                    DetailItem("Calories", burntCalories)
                    DetailItem("Duration (min)", duration)
                    DetailItem("Notes", description)
                }
                Spacer(modifier = Modifier.height(32.dp))
                AnimatedLogo()
            }
        }
    } else {
        Text(
            text = "Training not found",
            color = Color.Red,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(24.dp)
        )
    }

    if (showErrorDialog) {
        AlertDialog(
            onDismissRequest = { showErrorDialog = false },
            title = { Text("Invalid input", style = MaterialTheme.typography.titleLarge) },
            text = { Text("Please use format: dd/MM/yyyy and enter only valid numbers.") },
            confirmButton = {
                Button(onClick = { showErrorDialog = false }) {
                    Text("OK")
                }
            }
        )
    }
}

@Composable
fun TrainingTextField(
    label: String,
    value: String,
    keyboardType: KeyboardType = KeyboardType.Text,
    multiline: Boolean = false,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, style = MaterialTheme.typography.titleMedium) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .height(if (multiline) 120.dp else 64.dp),
        keyboardOptions = KeyboardOptions.Default.copy(keyboardType = keyboardType),
        singleLine = !multiline,
        textStyle = MaterialTheme.typography.bodyLarge.copy(fontSize = 18.sp)
    )
}

@Composable
fun DetailItem(title: String, value: String) {
    Column(modifier = Modifier.padding(vertical = 6.dp)) {
        Text(text = "$title:", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Text(text = value, fontSize = 17.sp)
        Spacer(modifier = Modifier.height(6.dp))
    }
}
