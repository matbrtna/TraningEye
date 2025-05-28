package cz.cvut.fel.zan.repository


import cz.cvut.fel.zan.api.ApiClient
import cz.cvut.fel.zan.api.TrainingRequest
import cz.cvut.fel.zan.api.TrainingResponse
import cz.cvut.fel.zan.api.toEntity
import cz.cvut.fel.zan.entity.Training

class TrainingRepository {

    suspend fun getTraining(id: Int): Result<TrainingResponse> {
        return try {
            val response = ApiClient.api.getTraining(id)
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Chyba: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun createTraining(trainingRequest: TrainingRequest): Result<TrainingResponse> {
        return try {
            val response = ApiClient.api.createTraining(trainingRequest)
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Chyba při vytváření: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun fetchTrainingById(id: Int): Training {
        val result = getTraining(id)
        return result.getOrElse {
            throw it // nebo můžeš vrátit fallback hodnotu
        }.toEntity()
    }
}