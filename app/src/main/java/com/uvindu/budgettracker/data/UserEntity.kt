package com.uvindu.budgettracker.data

import androidx.compose.runtime.currentRecomposeScope
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.uvindu.budgettracker.model.User

@Entity(tableName = "user")
data class UserEntity(
    @PrimaryKey(autoGenerate = false)
    val email: String,
    val name: String,
    val summary: String,
    val monthlyBudget: Double,
    val currency: String
)

// database entity -> UI model
fun UserEntity.toModel(): User {
    return User(
        email = email,
        name = name,
        summary = summary,
        monthlyBudget = monthlyBudget,
        currency = currency
    )
}

// UI model -> database entity
fun User.toEntity(): UserEntity {
    return UserEntity(
        email = email,
        name = name,
        summary = summary,
        monthlyBudget = monthlyBudget,
        currency = currency
    )
}