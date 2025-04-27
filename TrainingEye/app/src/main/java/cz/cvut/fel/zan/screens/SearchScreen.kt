import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Divider
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import cz.cvut.fel.zan.models.SearchViewModel

@Composable
fun SearchScreen(viewModel: SearchViewModel = viewModel(), navigateToTraining: (Int) -> Unit) {
    val searchText by viewModel.searchQueryStateFlow.collectAsState()
    val trainings by viewModel.trainingsSearch.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        TextField(
            value = searchText,
            onValueChange = viewModel::onSearchTextChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(text = "Search") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Hlavička
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "ID", modifier = Modifier.weight(1f))
            Text(text = "Type", modifier = Modifier.weight(2f))
            Text(text = "Date", modifier = Modifier.weight(2f))
        }

        Divider() // Oddělovač mezi hlavičkou a daty

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier.fillMaxWidth().weight(1f)
        ) {
            items(trainings) { training ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { navigateToTraining(training.id) }
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = training.id.toString(), modifier = Modifier.weight(1f))
                    Text(text = training.type, modifier = Modifier.weight(2f))
                    Text(text = training.date.toString(), modifier = Modifier.weight(2f))
                }
                Divider() // oddělovač mezi položkami
            }
        }
    }
}