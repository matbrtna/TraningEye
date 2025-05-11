package cz.cvut.fel.zan.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.RoomWarnings
import cz.cvut.fel.zan.dao.TrainingDAO
import cz.cvut.fel.zan.dao.UserDAO
import cz.cvut.fel.zan.entity.Training
import cz.cvut.fel.zan.entity.User

@Database(
    entities = [Training::class],
    version = 7 ,
    exportSchema = false
)

abstract class TrainingDatabase: RoomDatabase(){
    abstract val dao: TrainingDAO
//    abstract val userDao: UserDAO  // DAO for User entity


    companion object {
        // Singleton prevents multiple instances of database opening at the same time.
        @Volatile
        private var INSTANCE: TrainingDatabase? = null

        fun getDatabase(
            context: Context,
            //scope: CoroutineScope - for coroutines
        ): TrainingDatabase {
            // if the INSTANCE is not null, then return it,
            // if it is, then create the database
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    TrainingDatabase::class.java,
//                    "playground_database"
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