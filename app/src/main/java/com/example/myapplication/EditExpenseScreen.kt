package com.example.myapplication

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.myapplication.viewmodel.ExpenseViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditExpenseScreen(
    viewModel: ExpenseViewModel,
    expenseId: Int,
    onDone: () -> Unit
) {
    val expenses by viewModel.expenses.collectAsState(initial = emptyList())
    val expense = expenses.find { it.id == expenseId }

    if (expense != null) {
        var title by remember { mutableStateOf(expense.title) }
        var amount by remember { mutableStateOf(expense.amount.toString()) }
        var category by remember { mutableStateOf(expense.category) }
        var type by remember { mutableStateOf(expense.type) }
        var paymentMethod by remember { mutableStateOf(expense.paymentMethod) }

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Edit Transaction", fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = onDone) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    }
                )
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .padding(24.dp)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Type Selector
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = type == "EXPENSE",
                        onClick = { type = "EXPENSE" },
                        label = { Text("Expense") },
                        modifier = Modifier.weight(1f),
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = Color(0xFFFFEBEE))
                    )
                    FilterChip(
                        selected = type == "INCOME",
                        onClick = { type = "INCOME" },
                        label = { Text("Income") },
                        modifier = Modifier.weight(1f),
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = Color(0xFFE8F5E9))
                    )
                }

                // Payment Method Selector
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = paymentMethod == "CASH",
                        onClick = { paymentMethod = "CASH" },
                        label = { Text("Cash") },
                        modifier = Modifier.weight(1f)
                    )
                    FilterChip(
                        selected = paymentMethod == "BANK",
                        onClick = { paymentMethod = "BANK" },
                        label = { Text("Bank") },
                        modifier = Modifier.weight(1f)
                    )
                }

                CustomTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = "Title",
                    icon = Icons.Default.Title
                )

                CustomTextField(
                    value = amount,
                    onValueChange = { amount = it },
                    label = "Amount",
                    icon = Icons.Default.AttachMoney,
                    keyboardType = KeyboardType.Number
                )

                CustomTextField(
                    value = category,
                    onValueChange = { category = it },
                    label = "Category",
                    icon = Icons.Default.Category
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = {
                        viewModel.updateExpense(
                            expense.copy(
                                title = title,
                                amount = amount.toDoubleOrNull() ?: 0.0,
                                category = category,
                                type = type,
                                paymentMethod = paymentMethod
                            )
                        )
                        onDone()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    Text("Update Transaction", fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}
