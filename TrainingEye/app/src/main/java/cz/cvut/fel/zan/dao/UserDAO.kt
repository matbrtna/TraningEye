package cz.cvut.fel.zan.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import cz.cvut.fel.zan.entity.User

@Dao
interface UserDAO {
    @Query("SELECT * FROM user WHERE username = :username LIMIT 1")
    fun getUser(username: String): User?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertUser(user: User)

    @Update
    fun updateUser(user: User)

}