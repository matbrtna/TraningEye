package cz.cvut.fel.zan.models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.cvut.fel.zan.dao.TrainingDAO
import cz.cvut.fel.zan.entity.Training
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch


class SearchViewModel(val dao: TrainingDAO) : ViewModel() {

    private val searchQuery = MutableStateFlow("")
    val searchQueryStateFlow = searchQuery.asStateFlow()

    private val isSearching = MutableStateFlow(false)
    val isSearchingStateFlow = isSearching.asStateFlow()

    // Proud tréninků načítaný z databáze
    private val allTrainings: Flow<List<Training>> = dao.getTrainingsDSC()

    // Kombinujeme hledaný text + data z DB
    val trainingsSearch: StateFlow<List<Training>> = searchQuery
        .combine(allTrainings) { query, trainings ->
            if (query.isBlank()) {
                trainings
            } else {
                trainings.filter { it.matchesQuery(query) }
            }
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    fun onSearchTextChange(text: String) {
        searchQuery.value = text
    }
    fun getTrainings(): Flow<List<Training>>{
        return dao.getTrainingsDSC()
    }
    private val _selectedTrainings = MutableStateFlow<Set<Int>>(emptySet())
    val selectedTrainings: StateFlow<Set<Int>> = _selectedTrainings

    fun toggleTrainingSelection(trainingId: Int) {
        _selectedTrainings.value = _selectedTrainings.value.toMutableSet().apply {
            if (contains(trainingId)) remove(trainingId) else add(trainingId)
        }
    }

//    fun deleteSelectedTrainings() {
//        viewModelScope.launch {
//            val selected = _selectedTrainings.value.toList()
//            dao.deleteTrainingsByIds(selected)
//            _selectedTrainings.value = emptySet()
//        }
//    }
    fun deleteSelectedTrainings() {
        viewModelScope.launch(Dispatchers.IO) {
            dao.deleteTrainingsByIds(selectedTrainings.value.toList())
            _selectedTrainings.value = emptySet()
        }
    }

}
