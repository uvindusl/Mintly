package com.uvindu.budgettracker.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.uvindu.budgettracker.ui.components.UserProfileCard
import com.uvindu.budgettracker.ui.theme.BudgetTrackerTheme
import com.uvindu.budgettracker.viewModel.BudgetUiState

@Composable
fun ProfileScreen(
    uiState: BudgetUiState,
    onEditProfile: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
    ) {
        UserProfileCard(
            name = uiState.userName,
            email = uiState.userEmail,
            summary = uiState.userSummary,
            monthlyBudget = uiState.monthlyBudget,
            currency = uiState.currency,
            onEditClick = onEditProfile
        )

        Spacer(modifier = Modifier.height(8.dp))

        FilledTonalButton(
            onClick = onEditProfile,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Icon(imageVector = Icons.Default.Edit, contentDescription = null)
            Text("  Edit Profile")
        }
    }

}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    BudgetTrackerTheme {
        ProfileScreen(
            uiState = BudgetUiState(
                userName = "Uvindu",
                userEmail = "uvindu@example.com",
                userSummary = "Saving for an emergency fund",
                monthlyBudget = 25000.0,
                currency = "LKR"
            ),
            onEditProfile = {}
        )
    }
}