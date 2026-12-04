package com.uvindu.budgettracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.uvindu.budgettracker.ui.HomeScreen
import com.uvindu.budgettracker.ui.theme.BudgetTrackerTheme
import com.uvindu.budgettracker.viewModel.BudgetViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: BudgetViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)

        splashScreen.setKeepOnScreenCondition {
            viewModel.uiState.value.isLoading
        }

        enableEdgeToEdge()
        setContent {
            BudgetTrackerTheme {
                HomeScreen(viewModel = viewModel)
            }
        }
    }
}
