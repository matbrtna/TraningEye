package cz.cvut.fel.zan.factorties

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import cz.cvut.fel.zan.dao.TrainingDAO
import cz.cvut.fel.zan.models.TrainingViewModel
import cz.cvut.fel.zan.repository.TrainingRepository

class TrainingViewModelFactory(
    private val dao: TrainingDAO
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(TrainingViewModel::class.java)) {
            TrainingViewModel(
                dao,
                repository = TrainingRepository()
            ) as T
        } else {
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}