package cz.cvut.fel.zan.models

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.cvut.fel.zan.dao.TrainingDAO
import cz.cvut.fel.zan.entity.Training
import cz.cvut.fel.zan.repository.TrainingRepository
import cz.cvut.fel.zan.setAlarm
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Calendar

class TrainingViewModel(
    private val dao: TrainingDAO,
    private val repository: TrainingRepository
) : ViewModel() {

    suspend fun addTraining(
        context: Context,
        trainingType: String,
        location: String = "None",
        trainingDate: String = "01/01/1990",
        trainingDescription: String = "None",
        burntCalories: Int = 0,
        duration: Int = 0
    ): Boolean = withContext(Dispatchers.IO) {
        if (!isFormValid(trainingType, location, trainingDate)) return@withContext false
        return@withContext try {
            val parsedDate = LocalDate.parse(trainingDate, DateTimeFormatter.ofPattern("dd/MM/yyyy"))
            val formattedDate = parsedDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
            val training = Training(
                type = trainingType,
                location = location,
                date = formattedDate,
                description = trainingDescription,
                burntCalories = burntCalories,
                duration = duration
            )
            dao.insertTraining(training)
            val calendar = Calendar.getInstance().apply {
                set(parsedDate.year, parsedDate.monthValue - 1, parsedDate.dayOfMonth, 9, 0)
            }
            setAlarm(context, calendar.timeInMillis)
            true
        } catch (e: Exception) {
            Log.e("TrainingViewModel", "Error inserting training: ", e)
            false
        }
    }

    suspend fun addTrainingViaApi(
        trainingType: String,
        location: String = "None",
        trainingDate: String = "01/01/1990",
        trainingDescription: String = "None",
        burntCalories: Int = 0,
        duration: Int = 0,
    ): Boolean = withContext(Dispatchers.IO) {
        if (!isFormValid(trainingType, location, trainingDate)) return@withContext false
        val formattedDate = LocalDate.parse(trainingDate, DateTimeFormatter.ofPattern("dd/MM/yyyy"))
            .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
        val training = Training(
            type = trainingType,
            location = location,
            date = formattedDate,
            description = trainingDescription,
            burntCalories = burntCalories,
            duration = duration
        )
        return@withContext try {
            val result = repository.createTraining(training)
            result.onSuccess { createdTraining ->
                dao.insertTraining(createdTraining)
            }.isSuccess
        } catch (e: Exception) {
            Log.e("TrainingViewModel", "Error calling API", e)
            false
        }
    }

    private val _remoteTraining = MutableStateFlow<Training?>(null)
    val remoteTraining: StateFlow<Training?> = _remoteTraining

    fun loadTrainingFromApi(id: Int) {
        viewModelScope.launch {
            try {
                val training = repository.fetchTrainingById(id)
                _remoteTraining.value = training
                dao.insertTraining(training)
            } catch (e: Exception) {
                Log.e("TrainingViewModel", "API error", e)
            }
        }
    }

    fun isFormValid(trainingType: String, location: String, trainingDate: String): Boolean {
        if (trainingType.isBlank() || location.isBlank() || trainingDate.isBlank()) {
            return false
        }
        return try {
            LocalDate.parse(trainingDate, DateTimeFormatter.ofPattern("dd/MM/yyyy"))
            true
        } catch (e: Exception) {
            false
        }
    }

    fun getTrainings(): Flow<List<Training>> = dao.getTrainingsDSC()

    fun getTrainingsByDateDesc(): Flow<List<Training>> = dao.getTrainingsByDateDesc()
}
