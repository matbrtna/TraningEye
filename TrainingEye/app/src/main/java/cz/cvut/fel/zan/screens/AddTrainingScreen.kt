package cz.cvut.fel.zan.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import cz.cvut.fel.zan.models.TrainingViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException

@Composable
fun AddTrainingScreen(
    trainingViewModel: TrainingViewModel
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var trainingType by rememberSaveable { mutableStateOf("") }
    var trainingLocation by rememberSaveable { mutableStateOf("") }
    var trainingDate by rememberSaveable { mutableStateOf("") }
    var trainingDescription by rememberSaveable { mutableStateOf("None") }
    var trainingBurntCalories by rememberSaveable { mutableStateOf("0") }
    var trainingDuration by rememberSaveable { mutableStateOf("0") }
    var toastMessage by remember { mutableStateOf<String?>(null) }

    fun isValidDate(date: String): Boolean {
        return try {
            LocalDate.parse(date, DateTimeFormatter.ofPattern("dd/MM/yyyy"))
            true
        } catch (_: DateTimeParseException) {
            false
        }
    }

    LaunchedEffect(toastMessage) {
        toastMessage?.let {
            Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
            toastMessage = null
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .systemBarsPadding()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Add new training",
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = trainingType,
            onValueChange = { trainingType = it },
            label = { Text("Type of training") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = trainingLocation,
            onValueChange = { trainingLocation = it },
            label = { Text("Location of training") },
            modifier = Modifier.fillMaxWidth(),
            maxLines = 3
        )

        OutlinedTextField(
            value = trainingDate,
            onValueChange = { trainingDate = it },
            label = { Text("Date of training (DD/MM/YYYY)") },
            modifier = Modifier.fillMaxWidth(),
            isError = trainingDate.isNotEmpty() && !isValidDate(trainingDate),
            keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Done)
        )

        OutlinedTextField(
            value = trainingBurntCalories,
            onValueChange = { trainingBurntCalories = it },
            label = { Text("Burnt Calories") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number),
            singleLine = true
        )

        OutlinedTextField(
            value = trainingDuration,
            onValueChange = { trainingDuration = it },
            label = { Text("Duration (minutes)") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number),
            singleLine = true
        )

        OutlinedTextField(
            value = trainingDescription,
            onValueChange = { trainingDescription = it },
            label = { Text("Description of training") },
            modifier = Modifier.fillMaxWidth(),
            maxLines = 6
        )

        if (trainingDate.isNotEmpty() && !isValidDate(trainingDate)) {
            Text(
                text = "Not a valid format",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                val burntCaloriesInt = trainingBurntCalories.toIntOrNull() ?: 0
                val durationInt = trainingDuration.toIntOrNull() ?: 0
                scope.launch {
                    val success = trainingViewModel.addTraining(
                        context,
                        trainingType,
                        trainingLocation,
                        trainingDate,
                        trainingDescription,
                        burntCaloriesInt,
                        durationInt
                    )
                    if (success) {
                        toastMessage = "Training added!"
                        trainingType = ""
                        trainingLocation = ""
                        trainingDate = ""
                        trainingBurntCalories = "0"
                        trainingDuration = "0"
                        trainingDescription = "None"
                    } else {
                        toastMessage = "Fill the fields correct way!"
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = trainingViewModel.isFormValid(trainingType, trainingLocation, trainingDate)
        ) {
            Text("Add training")
        }
    }
}
