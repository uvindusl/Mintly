package com.uvindu.budgettracker.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.uvindu.budgettracker.model.Transaction
import com.uvindu.budgettracker.model.TransactionType
import com.uvindu.budgettracker.ui.theme.ExpenseRed
import com.uvindu.budgettracker.ui.theme.IncomeGreen

@Composable
fun TransactionItem(
    transaction: Transaction
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = transaction.title)
        Text(
            text =
                if (transaction.type == TransactionType.EXPENSE)
                    "-$${transaction.amount}"
                else
                    "+$${transaction.amount}",
            color =
                if (transaction.type == TransactionType.EXPENSE)
                    ExpenseRed
                else
                    IncomeGreen
        )
    }
}