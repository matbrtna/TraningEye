package cz.cvut.fel.zan.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import androidx.room.Upsert
import cz.cvut.fel.zan.entity.Training
import kotlinx.coroutines.flow.Flow

@Dao
interface TrainingDAO{

    @Insert()
    fun insertTraining(training: Training)

    @Delete()
    fun deleteTraining(training: Training)

    @Query("SELECT * FROM trainings ORDER BY id ASC")
    fun getTrainingsASC(): Flow<List<Training>>

    @Query("SELECT * FROM trainings ORDER BY id DESC")
    fun getTrainingsDSC(): Flow<List<Training>>

//    @Query("SELECT * FROM trainings WHERE id = :trainingId")
//    fun getTrainingById(trainingId: Int): Training?
    @Query("SELECT * FROM trainings WHERE id = :id")
    fun getTrainingById(id: Int): Training?


    @Query("SELECT * FROM trainings ORDER BY date DESC")
    fun getTrainingsByDateDesc(): Flow<List<Training>>

    @Query("DELETE FROM trainings WHERE id IN (:ids)")
    fun deleteTrainingsByIds(ids: List<Int>): Unit

    @Update
    fun update(training: Training)
}