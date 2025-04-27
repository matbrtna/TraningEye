package cz.cvut.fel.zan.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
//noinspection UsingMaterialAndMaterial3Libraries
import androidx.compose.material.MaterialTheme
//noinspection UsingMaterialAndMaterial3Libraries
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cz.cvut.fel.zan.TrainingListItem
import cz.cvut.fel.zan.entity.Training
import java.time.LocalDate


@Composable
fun HomeScreenView(navigateToTrainingDetail: (Training) -> Unit) {
    val trainings = listOf(
        Training(1, "Running", "Juliska", LocalDate.of(2024,1,1).toString(), "Basic", 200,120),
        Training(2, "Running", "Kotlarka", LocalDate.of(2024,1,1).toString(), "Hard", 1000,100),
        Training(3, "Running", "Palmovka", LocalDate.of(2024,1,1).toString(), "Easy", 125,60),
    )


    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)
    ) {
        Text(
            text = "All Trainings",
            style = MaterialTheme.typography.h3,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(
            modifier = Modifier.fillMaxWidth()
        ) {
            items(trainings) { training ->
                TrainingListItem(training = training, navigateToProfile = navigateToTrainingDetail)
            }
        }
    }
}