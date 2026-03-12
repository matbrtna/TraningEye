package cz.cvut.fel.zan.models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.cvut.fel.zan.dao.TrainingDAO
import cz.cvut.fel.zan.entity.Training
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SearchViewModel(val dao: TrainingDAO) : ViewModel() {

    private val searchQuery = MutableStateFlow("")
    val searchQueryStateFlow = searchQuery.asStateFlow()

    private val allTrainings: Flow<List<Training>> = dao.getTrainingsDSC()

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

    private val _selectedTrainings = MutableStateFlow<Set<Int>>(emptySet())
    val selectedTrainings: StateFlow<Set<Int>> = _selectedTrainings

    fun toggleTrainingSelection(trainingId: Int) {
        _selectedTrainings.value = _selectedTrainings.value.toMutableSet().apply {
            if (contains(trainingId)) remove(trainingId) else add(trainingId)
        }
    }

    fun deleteSelectedTrainings() {
        viewModelScope.launch(Dispatchers.IO) {
            dao.deleteTrainingsByIds(selectedTrainings.value.toList())
            _selectedTrainings.value = emptySet()
        }
    }
}
