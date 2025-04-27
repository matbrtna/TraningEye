package cz.cvut.fel.zan.entity

import java.time.LocalDate


object DataProvider{
    val trainings = listOf(
        Training(1, "Running","Juliska", LocalDate.of(2024,1,1).toString(),"Basic",200,120),
        Training(2, "Running", "Kotlarka",LocalDate.of(2024,1,1).toString(),"Hard",1000,100),

        Training(3, "Running", "Palmovka",LocalDate.of(2024,1,1).toString(),"Easy",125,45),
    )
}