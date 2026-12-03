package com.uvindu.budgettracker.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.uvindu.budgettracker.data.AppDatabase
import com.uvindu.budgettracker.data.TransactionEntity
import com.uvindu.budgettracker.data.toEntity
import com.uvindu.budgettracker.data.toModel
import com.uvindu.budgettracker.model.Transaction
import com.uvindu.budgettracker.model.TransactionType
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class BudgetUiState(
    val userName: String = "Uvindu",
    val monthlyBudget: Double = 25000.00,
    val transactions: List<Transaction> = emptyList(),
    val totalIncome: Double = 0.0,
    val totalExpense: Double = 0.0,
    val totalBalance: Double = 0.0,
    val remindingBudget: Double = 25000.00
)
class BudgetViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getDatabase(application).transactionDao()

    private val monthlyBudget = 25000.00

    val uiState: StateFlow<BudgetUiState> = dao.getAllTransaction()
        .map { entities ->
            val transaction = entities.map {it.toModel()}
            val income = transaction
                .filter { it.type == TransactionType.INCOME }
                .sumOf { it.amount }
            val expense = transaction
                .filter {it.type == TransactionType.EXPENSE }
                .sumOf { it.amount }

            BudgetUiState(
                transactions = transaction,
                totalIncome = income,
                totalExpense = expense,
                totalBalance = income - expense,
                remindingBudget = monthlyBudget - (income - expense)
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = BudgetUiState()
        )

    fun addTransaction(
        title: String,
        amount: Double,
        type: TransactionType,
        category: String,
        date: String
    ) {
      if (title.isBlank() || amount <= 0.0) return
        viewModelScope.launch {
            dao.insert(
                TransactionEntity(
                    title = title.trim(),
                    amount = amount,
                    type = type,
                    category = category,
                    date = date
                )
            )
        }
    }

    fun deleteTransaction(transaction: Transaction) {
        viewModelScope.launch {
            dao.delete(transaction.toEntity())
        }
    }
}
