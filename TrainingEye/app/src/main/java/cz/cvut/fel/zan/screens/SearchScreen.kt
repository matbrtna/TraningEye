import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Divider
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import cz.cvut.fel.zan.factorties.SearchViewModelFactory
import cz.cvut.fel.zan.dao.TrainingDAO
import cz.cvut.fel.zan.database.TrainingDatabase
import cz.cvut.fel.zan.entity.Training
import cz.cvut.fel.zan.models.SearchViewModel
import kotlinx.coroutines.flow.StateFlow
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Button
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight


@Composable
fun SearchScreen(navigateToTraining: (Int) -> Unit) {
    val context = LocalContext.current
    val dao = remember {
        TrainingDatabase.getDatabase(context).dao
    }

    val searchViewModel: SearchViewModel = viewModel(
        factory = SearchViewModelFactory(dao)
    )
    val searchText by searchViewModel.searchQueryStateFlow.collectAsState()
    val trainings by searchViewModel.trainingsSearch.collectAsState()
    val selectedTrainings by searchViewModel.selectedTrainings.collectAsState()
//    val trainingsSearch: StateFlow<List<Training>>
//    val trainings by trainingsFlow.collectAsState(initial = emptyList())


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .systemBarsPadding()
    ) {
        TextField(
            value = searchText,
            onValueChange = searchViewModel::onSearchTextChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(text = "Search") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Hlavička
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("ID", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
            Text("Type", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
            Text("Date", modifier = Modifier.weight(2f), fontWeight = FontWeight.Bold)
            Text("Location", modifier = Modifier.weight(2f), fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.weight(0.5f)) // Rezerva pro checkbox
        }

        Divider() // Oddělovač mezi hlavičkou a daty

        Spacer(modifier = Modifier.height(8.dp))


        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            items(trainings) { training ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { navigateToTraining(training.id) }
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(training.id.toString(), modifier = Modifier.weight(1f))
                    Text(training.type, modifier = Modifier.weight(1f))
                    Text(training.date.toString(), modifier = Modifier.weight(2f))
                    Text(training.location, modifier = Modifier.weight(2f))
                    Checkbox(
                        checked = selectedTrainings.contains(training.id),
                        onCheckedChange = { searchViewModel.toggleTrainingSelection(training.id) },
                        modifier = Modifier.weight(0.5f)
                    )
                }
                Divider()
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { searchViewModel.deleteSelectedTrainings() },
            enabled = selectedTrainings.isNotEmpty(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Delete Selected Trainings")
        }
    }
}
