package cz.cvut.fel.zan.factorties

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import cz.cvut.fel.zan.dao.TrainingDAO
import cz.cvut.fel.zan.models.TrainingDetailViewModel

class TrainingDetailViewModelFactory (private val dao: TrainingDAO) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return TrainingDetailViewModel(dao) as T
    }
}