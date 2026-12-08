package com.uvindu.budgettracker.model

data class User(
    val id: Int,
    val email: String,
    val name: String,
    val summary: String,
    val monthlyBudget: Double,
    val currency: String
)