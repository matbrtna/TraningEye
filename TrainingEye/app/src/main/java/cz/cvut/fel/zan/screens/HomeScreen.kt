package cz.cvut.fel.zan.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cz.cvut.fel.zan.TrainingListItem
import cz.cvut.fel.zan.entity.Training
import cz.cvut.fel.zan.models.TrainingViewModel
import java.time.LocalDate
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.graphicsLayer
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
//        Image(
//            painter = painterResource(id = R.drawable.logo_trans), // Nahraď podle názvu tvého obrázku
//            contentDescription = "Logo",
//            contentScale = ContentScale.Fit,
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(bottom = 4.dp)
//        )
        AnimatedLogo()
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
                AnimatedTrainingItem(training = training, navigateToProfile = navigateToTrainingDetail)
            }
        }
    }
}
@Composable
fun AnimatedTrainingItem(training: Training, navigateToProfile: (Training) -> Unit) {
    var visible by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        visible = true
    }

    AnimatedVisibility(
        visible = visible,
        enter = slideInVertically(
            initialOffsetY = { it }
        ) + fadeIn(
            animationSpec = tween(durationMillis = 300)
        )
    ) {
        TrainingListItem(training = training, navigateToProfile = navigateToProfile)
    }
}
@Composable
fun AnimatedLogo() {
    // Stav pro velikost (škálování)
    var visible by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (visible) 1f else 1.5f,
        animationSpec = tween(durationMillis = 600)
    )

    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(durationMillis = 600)
    )

    LaunchedEffect(Unit) {
        visible = true
    }

    Image(
        painter = painterResource(id = R.drawable.logo_trans),
        contentDescription = "Logo",
        contentScale = ContentScale.Fit,
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 4.dp)
            .graphicsLayer(
                scaleX = scale,
                scaleY = scale,
                alpha = alpha
            )
    )
}