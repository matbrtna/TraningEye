package cz.cvut.fel.zan.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.AlertDialog
//noinspection UsingMaterialAndMaterial3Libraries
import androidx.compose.material.Button
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
//noinspection UsingMaterialAndMaterial3Libraries
import androidx.compose.material.MaterialTheme
//noinspection UsingMaterialAndMaterial3Libraries
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Scaffold
//import androidx.compose.material.OutlinedTextField

//noinspection UsingMaterialAndMaterial3Libraries
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Edit
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import cz.cvut.fel.zan.database.TrainingDatabase
import cz.cvut.fel.zan.factorties.TrainingDetailViewModelFactory
import cz.cvut.fel.zan.models.TrainingDetailViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.KeyboardType
import java.time.format.DateTimeParseException

@Composable
fun TrainingDetailScreen(trainingId: Int) {
    val context = LocalContext.current
    val dao = remember { TrainingDatabase.getDatabase(context).dao }
    val viewModel: TrainingDetailViewModel = viewModel(
        factory = TrainingDetailViewModelFactory(dao)
    )

    val trainingState by viewModel.training.collectAsState()
    val training = trainingState
    var showErrorDialog by remember { mutableStateOf(false) }
    // Spustí se při prvním vykreslení
    LaunchedEffect(Unit) {
        viewModel.loadTraining(trainingId)
    }

    if (training != null) {
        // Stavová proměnná pro přepínání mezi zobrazením a editací
        var isEditing by rememberSaveable { mutableStateOf(false) }


        // Stavové proměnné pro editaci
        var type by rememberSaveable { mutableStateOf(training.type) }
        var location by rememberSaveable { mutableStateOf(training.location) }
        var dateText by rememberSaveable { mutableStateOf(training.date) }
        var burntCalories by rememberSaveable { mutableStateOf(training.burntCalories.toString()) }
        var duration by rememberSaveable { mutableStateOf(training.duration.toString()) }
        var description by rememberSaveable { mutableStateOf(training.description) }

        val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")

        Scaffold(
            modifier = Modifier.fillMaxSize().systemBarsPadding(),
//            contentWindowInsets = WindowInsets.systemBars,
            topBar = {
                TopAppBar(
                    title = { Text("Training detail") },
                    actions = {
                        IconButton(onClick = { isEditing = !isEditing }) {
                            Icon(
                                imageVector = if (isEditing) Icons.Default.Check else Icons.Default.Edit,
                                contentDescription = if (isEditing) "Uložit" else "Upravit"
                            )
                        }
                    }
                )
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp)
            ) {
                if (isEditing) {
                    // Editační pole
                    OutlinedTextField(
                        value = type,
                        onValueChange = { type = it },
                        label = { Text("Typ") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = location,
                        onValueChange = { location = it },
                        label = { Text("Místo") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = dateText,
                        onValueChange = { dateText = it },
                        label = { Text("Datum (dd/MM/yyyy)") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = burntCalories,
                        onValueChange = { burntCalories = it },
                        label = { Text("Spálené kalorie") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = duration,
                        onValueChange = { duration = it },
                        label = { Text("Délka (minuty)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = description,
                        onValueChange = { description = it },
                        label = { Text("Poznámky") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            val possibleFormats = listOf("dd/MM/yyyy", "yyyy-MM-dd")
                            var parsedDate: LocalDate? = null

                            for (format in possibleFormats) {
                                try {
                                    val formatter = DateTimeFormatter.ofPattern(format)
                                    parsedDate = LocalDate.parse(dateText, formatter)
                                    break
                                } catch (e: DateTimeParseException) {

                                }
                            }

                            if (parsedDate == null) {
                                showErrorDialog = true
                            }

                            val calories = burntCalories.toIntOrNull()
                            val durationMinutes = duration.toIntOrNull()

                            if (parsedDate != null && calories != null && durationMinutes != null) {
                                val updatedTraining = training.copy(
                                    type = type,
                                    location = location,
                                    date = parsedDate.toString(),
                                    burntCalories = calories,
                                    duration = durationMinutes,
                                    description = description
                                )
                                viewModel.updateTraining(updatedTraining)
                                isEditing = false
                            } else {
                                showErrorDialog = true
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Uložit změny")
                    }
                } else {
                    // Zobrazení údajů
                    Text("Typ: $type", style = MaterialTheme.typography.body1)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Místo: $location", style = MaterialTheme.typography.body1)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Datum: $dateText", style = MaterialTheme.typography.body1)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Spálené kalorie: $burntCalories", style = MaterialTheme.typography.body1)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Délka (minuty): $duration", style = MaterialTheme.typography.body1)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Poznámky: $description", style = MaterialTheme.typography.body1)
                }
            }
        }
    } else {
        Text(
            text = "Trénink nenalezen",
            color = Color.Red,
            modifier = Modifier.padding(24.dp)
        )
    }
    if (showErrorDialog) {
        AlertDialog(
            onDismissRequest = { showErrorDialog = false },
            title = { Text("Chyba") },
            text = { Text("Zadané datum není ve správném formátu. Použijte formát yyyy-mm-dd.") },
            confirmButton = {
                Button(onClick = { showErrorDialog = false }) {
                    Text("OK")
                }
            }
        )
    }
}

