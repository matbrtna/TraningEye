package cz.cvut.fel.zan.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cz.cvut.fel.zan.entity.Training
import java.time.LocalDate
import java.time.format.DateTimeFormatter
@Composable
fun TrainingDetailScreen(trainingId: Int) {
    // Ukázkový seznam tréninků
    val trainings = listOf(
        Training(1, "Running", "Juliska", LocalDate.of(2024, 1, 1).toString(), "Basic", 200,100),
        Training(2, "Running", "Kotlarka", LocalDate.of(2024, 1, 1).toString(), "Hard", 1000,100),
        Training(3, "Running", "Palmovka", LocalDate.of(2024, 1, 1).toString(), "Easy", 125,120),
    )

    // Vybereme trénink podle ID (v tuto chvíli předpokládáme, že trainingId je platné číslo)
    val training = trainings.getOrNull(trainingId) // Zajistíme, že index není mimo rozsah seznamu

    if (training != null) {
        // Detailní zobrazení tréninku
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(
                text = "Training Detail",
                style = MaterialTheme.typography.h5,  // Starší verze používá h5 místo headlineMedium
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // Název tréninku (typ + místo)
            Text(
                text = "Type: ${training.type}",
                style = MaterialTheme.typography.h6,  // Starší verze používá h6 místo titleLarge
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Location: ${training.location}",
                style = MaterialTheme.typography.body1  // Starší verze používá body1 místo bodyLarge
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Date: ${training.date.format(DateTimeFormatter.ofPattern("dd MMM yyyy"))}",
                style = MaterialTheme.typography.body1
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Intenzita tréninku
            Text(
                text = "Burnt calories: ${training.burntCalories}",
                style = MaterialTheme.typography.body1
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Délka tréninku nebo další informace
            Text(
                text = "Duration: ${training.duration} minutes",
                style = MaterialTheme.typography.body1
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Délka tréninku nebo další informace
            Text(
                text = "My notes: ${training.description}",
                style = MaterialTheme.typography.body1
            )
        }
    } else {
        // Pokud je trainingId neplatné (mimo rozsah seznamu), zobrazí se chybová hláška
        Text(
            text = "Training not found",
            style = MaterialTheme.typography.body1,
            color = Color.Red,  // Starší verze nemá MaterialTheme.colorScheme.error
            modifier = Modifier.padding(24.dp)
        )
    }
}