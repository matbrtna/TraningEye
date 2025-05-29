package cz.cvut.fel.zan.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
//noinspection UsingMaterialAndMaterial3Libraries
import androidx.compose.material.MaterialTheme
//noinspection UsingMaterialAndMaterial3Libraries
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cz.cvut.fel.zan.TrainingListItem
import cz.cvut.fel.zan.entity.Training
import cz.cvut.fel.zan.models.TrainingViewModel
import java.time.LocalDate
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import cz.cvut.fel.zan.R


@Composable
fun HomeScreenView(navigateToTrainingDetail: (Training) -> Unit,trainingViewModel: TrainingViewModel) {

    val trainingsFlow=trainingViewModel.getTrainingsByDateDesc()
    val trainings by trainingsFlow.collectAsState(initial = emptyList())
    val totalCalories = trainings.sumOf { it.burntCalories }
    val totalDuration = trainings.sumOf { it.duration }
    val trainingCount = trainings.size

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp).systemBarsPadding()
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo_trans), // Nahraď podle názvu tvého obrázku
            contentDescription = "Logo",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 4.dp)
        )
        Text(
            text = "Number of trainings: $trainingCount",
            style = MaterialTheme.typography.h6,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
            text = "Overall burnt calories: $totalCalories kcal",
            style = MaterialTheme.typography.body1,
            modifier = Modifier.padding(bottom = 2.dp)
        )
        Text(
            text = "Overall time spent training: $totalDuration minutes",
            style = MaterialTheme.typography.body1,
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