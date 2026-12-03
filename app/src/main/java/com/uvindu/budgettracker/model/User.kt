package com.uvindu.budgettracker.model

data class User(
    val email: String,
    val name: String,
    val summary: String,
    val age: Int,
    val monthlyBudget: Double
)