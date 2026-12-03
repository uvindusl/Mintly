package com.uvindu.budgettracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.uvindu.budgettracker.model.User

@Entity(tableName = "user")
data class UserEntity(
    @PrimaryKey(autoGenerate = false)
    val email: String,
    val name: String,
    val summary: String,
    val age: Int,
    val monthlyBudget: Double
)

// database entity -> UI model
fun UserEntity.toModel(): User {
    return User(
        email = email,
        name = name,
        summary = summary,
        age = age,
        monthlyBudget = monthlyBudget
    )
}

// UI model -> database entity
fun User.toEntity(): UserEntity {
    return UserEntity(
        email = email,
        name = name,
        summary = summary,
        age = age,
        monthlyBudget = monthlyBudget
    )
}