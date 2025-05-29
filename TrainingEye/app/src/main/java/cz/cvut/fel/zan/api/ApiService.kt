package cz.cvut.fel.zan.api

import cz.cvut.fel.zan.entity.Training
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {

    @GET("trainings/{id}")
    suspend fun getTraining(@Path("id") id: Int): Response<TrainingResponse>

    @POST("trainings")
    suspend fun createTraining(@Body training: TrainingRequest): Response<TrainingResponse>

    @PUT("trainings/{id}")
    suspend fun updateTraining(
        @Path("id") id: Int,
        @Body training: TrainingRequest
    ): Response<TrainingResponse>
}