package cz.cvut.fel.zan.models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.cvut.fel.zan.api.toEntity
import cz.cvut.fel.zan.dao.TrainingDAO
import cz.cvut.fel.zan.entity.Training
import cz.cvut.fel.zan.repository.TrainingRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TrainingDetailViewModel(private val dao: TrainingDAO) : ViewModel() {
    private val _training = MutableStateFlow<Training?>(null)
    val training: StateFlow<Training?> = _training

    fun loadTraining(id: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            _training.value = dao.getTrainingById(id)
        }
    }
    fun updateTraining(training: Training) {
        viewModelScope.launch (Dispatchers.IO){
            dao.update(training)
            _training.value = training
        }
    }
}
//class TrainingDetailViewModel(
//    private val repository: TrainingRepository
//) : ViewModel() {
//
//    private val _training = MutableStateFlow<Training?>(null)
//    val training: StateFlow<Training?> = _training
//
//    fun loadTraining(id: Int) {
//        viewModelScope.launch {
//            val result = repository.getTraining(id)
//            result.onSuccess { response ->
//                _training.value = response.toEntity()
//            }.onFailure { e ->
//                // Můžeš logovat nebo ošetřit chybu
//                e.printStackTrace()
//            }
//        }
//    }
//}
