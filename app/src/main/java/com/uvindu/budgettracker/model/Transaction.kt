package com.uvindu.budgettracker.model

data class Transaction(
    val id: Int,
    val title: String,
    val amount: Double,
    val type: TransactionType,
    val category: String,
    val date: String
)

val sampleTransactions = listOf(
    Transaction(1, "Salary", 2500.0, TransactionType.INCOME, "Income", "2026.10.11"),
    Transaction(2, "Groceries", 65.50, TransactionType.EXPENSE, "Food", "2026.10.12"),
    Transaction(3, "Coffee", 4.75, TransactionType.EXPENSE, "Food", "2026.10.12"),
)
