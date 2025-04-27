package cz.cvut.fel.zan.models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import cz.cvut.fel.zan.entity.Training
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import java.time.LocalDate


class SearchViewModel :ViewModel() {
    private val searchQuery = MutableStateFlow("")
    val allTrainings = listOf(
        Training(1, "Running","Juliska", LocalDate.of(2024,1,1).toString(),"Basic",200,100),
        Training(2, "Running", "Kotlarka", LocalDate.of(2024,1,1).toString(),"Hard",1000,45),

        Training(3, "Running", "Palmovka", LocalDate.of(2024,1,1).toString(),"Easy",125,110),
    )


    val searchQueryStateFlow = searchQuery.asStateFlow()
    private val isSearching = MutableStateFlow(false)
    val isSearchingStateFlow = isSearching.asStateFlow()
    private val trainings = MutableStateFlow(allTrainings)
    val trainingsSearch = searchQuery.combine(trainings) { text, trainings ->
        if (text.isBlank()) {
            trainings
        } else {
            trainings.filter { it.matchesQuery(text)
            }
        }
    }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            trainings.value
        )


    fun onSearchTextChange(text: String) {
        searchQuery.value = text
    }


}