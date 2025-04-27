package cz.cvut.fel.zan.entity


data class User(val username:String,val name: String,val lastName:String,val weight: Float,val height:Float) {
    val bmi:Float=weight/(height*height)
}