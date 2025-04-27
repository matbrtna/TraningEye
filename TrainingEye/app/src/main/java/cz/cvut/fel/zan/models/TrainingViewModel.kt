package cz.cvut.fel.zan.models



import TrainingState
import android.util.Log
import android.util.Log.e
import androidx.lifecycle.ViewModel
import cz.cvut.fel.zan.entity.Training
import kotlinx.coroutines.flow.MutableStateFlow
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import androidx.lifecycle.viewModelScope
import cz.cvut.fel.zan.SortType
import cz.cvut.fel.zan.dao.TrainingDAO
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


@OptIn(ExperimentalCoroutinesApi::class)
class TrainingViewModel(private val dao: TrainingDAO):ViewModel() {



    fun addTraining(trainingType: String,
                            location: String="None",
                             trainingDate: String= "01/01/1990",
                            trainingDescription: String="None",

                            burntCalories:Int=0,
                            duration: Int=0
                            ): Boolean {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                if (isFormValid(trainingType, trainingDescription, trainingDate)) {

                    val parsedDate =
                        LocalDate.parse(trainingDate, DateTimeFormatter.ofPattern("dd/MM/yyyy"))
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
                         true
                    } catch (e: Exception) {
                        Log.e("TAG", "CHYBA", e)
                        false
                    }
                }

            }
        }
        return true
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
}
