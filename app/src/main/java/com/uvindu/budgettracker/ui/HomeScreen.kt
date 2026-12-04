package com.uvindu.budgettracker.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.uvindu.budgettracker.model.sampleTransactions
import com.uvindu.budgettracker.ui.components.AddTransactionDialog
import com.uvindu.budgettracker.ui.components.BalanceSummaryCard
import com.uvindu.budgettracker.ui.components.BottomBar
import com.uvindu.budgettracker.ui.components.TransactionItem
import com.uvindu.budgettracker.ui.components.UserProfileCard
import com.uvindu.budgettracker.ui.theme.BudgetTrackerTheme
import com.uvindu.budgettracker.viewModel.BudgetUiState
import com.uvindu.budgettracker.viewModel.BudgetViewModel
import java.time.LocalDate

@Composable
fun HomeScreen(viewModel: BudgetViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableStateOf(0) }

    when {
        uiState.isLoading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
        !uiState.isProfileSetup -> {
            WelcomeScreen(
                onProfileSaved = { name, email, monthlyBudget, currency ->
                    viewModel.saveUserProfile(name, email, monthlyBudget, currency)
                }
            )
        }
        else -> {
            HomeContent(
                uiState = uiState,
                onAddClick = { showAddDialog = true },
                onDeleteClick = { id -> viewModel.deleteTransaction(id) },
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it },
            )

            if (showAddDialog) {
                AddTransactionDialog(
                    onDismiss = { showAddDialog = false },
                    onConfirm = { title, amount, type, note ->
                        viewModel.addTransaction(
                            title = title,
                            amount = amount,
                            type = type,
                            note = note,
                            date = LocalDate.now().toString()
                        )
                    },
                    currency = uiState.currency
                )
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeContent(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit,
    uiState: BudgetUiState,
    onAddClick: () -> Unit,
    onDeleteClick: (Int) -> Unit
    ) {

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = if (selectedTab == 0) "Mintly" else "Profile",
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            )
        },
        floatingActionButton = {
            if (selectedTab == 0) {
                FloatingActionButton(onClick = onAddClick) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = "Add transaction")
                }
            }
        },
        bottomBar = {
            BottomBar(
                selectedTab = selectedTab,
                onTabSelected = onTabSelected
            )
        }
    ) { innerPadding ->
        when (selectedTab) {
            0 -> {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(innerPadding)
                ) {
                    BalanceSummaryCard(
                        balance = uiState.totalBalance,
                        income = uiState.totalIncome,
                        expense = uiState.totalExpense,
                        monthlyBudget = uiState.monthlyBudget,
                        currency = uiState.currency
                    )

                    Text(
                        text = "Recent Transactions",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )

                    LazyColumn(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(uiState.transactions, key = {
                            it.id }) {
                                transaction ->
                            TransactionItem(
                                transaction = transaction,
                                onClick = { onDeleteClick(transaction.id) },
                                currency = uiState.currency
                            )
                            HorizontalDivider()
                        }
                    }
                }
            }
            1 -> {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(innerPadding)
                ) {
                    UserProfileCard(
                        name = uiState.userName,
                        monthlyBudget = uiState.monthlyBudget,
                        currency = uiState.currency
                    )
                }
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    BudgetTrackerTheme {
        HomeContent(
            uiState = BudgetUiState(
                transactions = sampleTransactions,
                totalIncome = 2500.0,
                totalExpense = 70.25,
                totalBalance = 2429.75
            ),
            onAddClick = {},
            onDeleteClick = {},
            selectedTab = 0,
            onTabSelected = {},
        )
    }
}