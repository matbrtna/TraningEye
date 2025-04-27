package cz.cvut.fel.zan.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

@Entity(tableName = "trainings")
data class Training(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,

    var type: String = "",
    var location: String = "",
    var date: String = LocalDate.now().toString(),
    var description: String = "",
    var burntCalories: Int = 0,
    var duration: Int = 0
){
    fun matchesQuery(query:String):Boolean{
        val matchingCombination= listOf(
            "$id",
            "$type",
            "$location",
            "$date"
        )
        return matchingCombination.any(){
            it.contains(query, ignoreCase = true)
        }
    }

}


