package cz.cvut.fel.zan.entity

import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey

//@Entity(tableName = "user")
data class User(
//    @PrimaryKey(autoGenerate = true)
//    var id: Int = 0,

    var username:String="ZanUser",
    var name: String="Matous",
    var lastName:String="Brnta",
    var weight: Float=80f,
    var height:Float=180f) {
//    @Ignore
    var bmi:Float=weight/(height*height)
}