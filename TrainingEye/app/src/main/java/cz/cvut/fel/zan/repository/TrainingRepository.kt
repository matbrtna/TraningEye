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
                val body = response.body()
                    ?: return Result.failure(Exception("Empty response body"))
                Result.success(body)
            } else {
                Result.failure(Exception("Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun createTraining(training: Training): Result<Training> {
        return try {
            val request = TrainingRequest(
                type = training.type,
                location = training.location,
                date = training.date,
                description = training.description,
                burntCalories = training.burntCalories,
                duration = training.duration
            )
            val response = ApiClient.api.createTraining(request)
            val body = response.body()
            if (response.isSuccessful && body != null) {
                Result.success(body.toEntity())
            } else {
                Result.failure(Exception("API error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun fetchTrainingById(id: Int): Training {
        val result = getTraining(id)
        return result.getOrElse { throw it }.toEntity()
    }

    suspend fun updateTraining(id: Int, training: TrainingRequest): Result<TrainingResponse> {
        return try {
            val response = ApiClient.api.updateTraining(id, training)
            if (response.isSuccessful) {
                val body = response.body()
                    ?: return Result.failure(Exception("Empty response body"))
                Result.success(body)
            } else {
                Result.failure(Exception("Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
