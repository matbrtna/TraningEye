package cz.cvut.fel.zan.api



import cz.cvut.fel.zan.entity.Training


fun TrainingResponse.toEntity(): Training {
    return Training(
        id = id,
        type = type,
        location = location,
        date = date,
        description = description,
        burntCalories = burntCalories,
        duration = duration
    )
}