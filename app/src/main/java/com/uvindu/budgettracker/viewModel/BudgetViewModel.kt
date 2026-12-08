package com.uvindu.budgettracker.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.uvindu.budgettracker.data.AppDatabase
import com.uvindu.budgettracker.data.TransactionEntity
import com.uvindu.budgettracker.data.UserEntity
import com.uvindu.budgettracker.data.toModel
import com.uvindu.budgettracker.model.Transaction
import com.uvindu.budgettracker.model.TransactionType
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class BudgetUiState(
    val isLoading: Boolean = true,
    val isProfileSetup: Boolean = false,
    val userName: String = "",
    val userEmail: String = "",
    val userSummary: String = "",
    val monthlyBudget: Double = 0.00,
    val availableBudget: Double = 0.00,
    val transactions: List<Transaction> = emptyList(),
    val totalIncome: Double = 0.00,
    val totalExpense: Double = 0.00,
    val totalBalance: Double = 0.00,
    val currency: String = ""
)
class BudgetViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getDatabase(application)
    private val transactionDao = db.transactionDao()
    private val userDao = db.userDao()

    val uiState: StateFlow<BudgetUiState> = combine(
        transactionDao.getAllTransaction(),
        userDao.getUserDetails()
    ) { entities, user ->
        val transactions = entities.map { it.toModel() }
        val income = transactions
            .filter { it.type == TransactionType.INCOME }
            .sumOf { it.amount }
        val expense = transactions
            .filter { it.type == TransactionType.EXPENSE }
            .sumOf { it.amount }
        val budget = user?.monthlyBudget ?: 0.0
        val currency = user?.currency ?: "$"
        val availableBudget = budget + income

        BudgetUiState(
            isLoading = false,
            isProfileSetup = user != null,
            userName = user?.name ?: "",
            userEmail = user?.email ?: "",
            userSummary = user?.summary ?: "",
            monthlyBudget = budget,
            availableBudget = availableBudget,
            currency = currency,
            transactions = transactions,
            totalIncome = income,
            totalExpense = expense,
            totalBalance = budget + income - expense,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = BudgetUiState()
    )

    fun saveUserProfile(
        name: String,
        email: String,
        monthlyBudget: Double,
        currency: String,
        summary: String = ""
    ) {
        if (name.isBlank() || email.isBlank() || monthlyBudget <= 0.0) return

        viewModelScope.launch {
            userDao.insert(
                UserEntity(
                    email = email.trim(),
                    name = name.trim(),
                    summary = summary.trim(),
                    monthlyBudget = monthlyBudget,
                    currency = currency
                )
            )
        }
    }

    fun addTransaction(
        title: String,
        amount: Double,
        type: TransactionType,
        note: String,
        date: String
    ) {
      if (title.isBlank() || amount <= 0.0) return
        viewModelScope.launch {
            transactionDao.insert(
                TransactionEntity(
                    title = title.trim(),
                    amount = amount,
                    type = type,
                    note = note,
                    date = date
                )
            )
        }
    }

    fun deleteTransaction(id: Int) {
        viewModelScope.launch {
            transactionDao.deleteById(id)
        }
    }
}
