package cz.cvut.fel.zan.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import cz.cvut.fel.zan.dao.TrainingDAO
import cz.cvut.fel.zan.entity.Training

@Database(
    entities = [Training::class],
    version = 7,
    exportSchema = false
)
abstract class TrainingDatabase : RoomDatabase() {
    abstract val dao: TrainingDAO

    companion object {
        @Volatile
        private var INSTANCE: TrainingDatabase? = null

        fun getDatabase(context: Context): TrainingDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    TrainingDatabase::class.java,
                    "trainings.db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also {
                        INSTANCE = it
                    }
            }
        }
    }
}
