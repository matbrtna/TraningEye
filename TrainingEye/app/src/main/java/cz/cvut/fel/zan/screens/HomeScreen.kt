package cz.cvut.fel.zan.screens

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


@Composable
fun HomeScreenView(navigateToTrainingDetail: (Training) -> Unit,trainingViewModel: TrainingViewModel) {

    val trainingsFlow=trainingViewModel.getTrainings()
    val trainings by trainingsFlow.collectAsState(initial = emptyList())


    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp).systemBarsPadding()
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