package com.uvindu.budgettracker.ui.components


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.uvindu.budgettracker.ui.theme.BudgetTrackerTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileSetupDialog(
    onDismiss: () -> Unit,
    onConfirm: (name: String, email: String, monthlyBudget: Double, currency: String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var monthlyBudget by remember { mutableStateOf("") }
    var currency by remember { mutableStateOf("") }

    ModalBottomSheet(
        onDismissRequest = onDismiss
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = {
                    Text("How can we call you")
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = {
                    Text("Enter Your Email")
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = currency,
                onValueChange = { currency = it },
                label = {
                    Text("Enter Your local currency")
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = monthlyBudget,
                onValueChange = { input ->
                    if (input.isEmpty() || input.matches(Regex("^\\d*\\.?\\d*$"))) {
                        monthlyBudget = input
                    }
                },
                label = {
                    Text("Enter Your Monthly Budget")
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    val budget = monthlyBudget.toDoubleOrNull()
                    if (name.isNotBlank() && email.isNotBlank() && budget != null && budget > 0.0) {
                        onConfirm(name, email, budget, currency)
                        onDismiss()
                    }
                }
            ) {
                Text("Save")
            }
        }
    }
}

//    AlertDialog(
//        onDismissRequest = onDismiss,
//        title = { Text("Setup Profile") },
//        text = {
//            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
//                OutlinedTextField(
//                    value = name,
//                    onValueChange = { name = it },
//                    label = {
//                        Text("How can we call you")
//                    },
//                    singleLine = true,
//                    modifier = Modifier.fillMaxWidth()
//                )
//
//                OutlinedTextField(
//                    value = email,
//                    onValueChange = { email = it },
//                    label = {
//                        Text("Enter Your Email")
//                    },
//                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
//                    singleLine = true,
//                    modifier = Modifier.fillMaxWidth()
//                )
//
//                OutlinedTextField(
//                    value = monthlyBudget,
//                    onValueChange = { input ->
//                        if (input.isEmpty() || input.matches(Regex("^\\d*\\.?\\d*$"))) {
//                            monthlyBudget = input
//                        }
//                    },
//                    label = {
//                        Text("Enter Your Monthly Budget")
//                    },
//                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
//                    singleLine = true,
//                    modifier = Modifier.fillMaxWidth()
//                )
//            }
//        },
//        confirmButton = {
//            Button(
//                onClick = {
//                    val budget = monthlyBudget.toDoubleOrNull()
//                    if (name.isNotBlank() && email.isNotBlank() && budget != null && budget > 0.0) {
//                        onConfirm(name, email, budget)
//                        onDismiss()
//                    }
//                }
//            ) {
//                Text("Save")
//            }
//        },
//    )


