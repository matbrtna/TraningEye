package cz.cvut.fel.zan.models



import TrainingState
import android.util.Log
import kotlinx.coroutines.flow.Flow

import android.util.Log.e
import androidx.lifecycle.ViewModel
import cz.cvut.fel.zan.entity.Training
import kotlinx.coroutines.flow.MutableStateFlow
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import androidx.lifecycle.viewModelScope
import cz.cvut.fel.zan.SortType
import cz.cvut.fel.zan.dao.TrainingDAO
import cz.cvut.fel.zan.repository.TrainingRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


@OptIn(ExperimentalCoroutinesApi::class)
class TrainingViewModel(private val dao: TrainingDAO,private val repository: TrainingRepository):ViewModel() {



    fun addTraining(
        trainingType: String,
        location: String = "None",
        trainingDate: String = "01/01/1990",
        trainingDescription: String = "None",
        burntCalories: Int = 0,
        duration: Int = 0
    ): Boolean {
        var result = false
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                if (isFormValid(trainingType, trainingDescription, trainingDate)) {

                    val parsedDate = LocalDate.parse(trainingDate, DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                        .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))

                    val training = Training(
                        type = trainingType,
                        location = location,
                        date = parsedDate,
                        description = trainingDescription,
                        burntCalories = burntCalories,
                        duration = duration
                    )

                    try {
                        dao.insertTraining(training)
                        result = true // Successfully inserted
                    } catch (e: Exception) {
                        Log.e("TrainingViewModel", "Error inserting training: ", e)
                        result = false // Insertion failed
                    }
                }
            }
        }
        return result
    }

    private val _remoteTraining = MutableStateFlow<Training?>(null)
    val remoteTraining: StateFlow<Training?> = _remoteTraining

    fun loadTrainingFromApi(id: Int) {
        viewModelScope.launch {
            try {
                val training = repository.fetchTrainingById(id)
                _remoteTraining.value = training

                // Volitelně můžeš rovnou uložit i do Room:
                dao.insertTraining(training)

            } catch (e: Exception) {
                Log.e("TrainingViewModel", "API error", e)
            }
        }
    }


    fun isFormValid(trainingType: String, trainingDescription: String, trainingDate: String): Boolean {
        if (trainingType.isBlank() || trainingDescription.isBlank() || trainingDate.isBlank()) {
            return false
        }

        return try {

            LocalDate.parse(trainingDate, DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
            true
        } catch (e: Exception) {
            false
        }
    }

    fun getTraining(trainingId: Int): Training?{
        return dao.getTrainingById(trainingId)
    }

    fun getTrainings(): Flow<List<Training>>{
        return dao.getTrainingsDSC()
    }
}
