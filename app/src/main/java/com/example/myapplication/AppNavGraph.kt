package com.example.myapplication

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.viewmodel.ExpenseViewModel

@Composable
fun AppNavGraph(modifier: Modifier) {

    val navController = rememberNavController()

    // 🔥 ONE SINGLE INSTANCE (IMPORTANT)
    //val viewModel: ExpenseViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
    val viewModel: ExpenseViewModel = hiltViewModel()
    NavHost(
        navController = navController,
        startDestination = "dashboard",
        modifier = modifier
    ) {

        composable("dashboard") {

            DashboardScreen(
                viewModel = viewModel,
                onAddClick = {
                    navController.navigate("add_expense")
                },
                onEditClick = { id ->
                    navController.navigate("edit_expense/$id")
                },
                onSummaryClick = {
                    navController.navigate("summary")
                }
            )
        }

        composable("summary") {
            SummaryScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable("add_expense") {

            AddExpenseScreenVM(
                viewModel = viewModel,
                onDone = {
                    navController.popBackStack()
                }
            )
        }

        composable("edit_expense/{id}") { backStackEntry ->

            val id = backStackEntry.arguments?.getString("id")!!.toInt()

            EditExpenseScreen(
                viewModel = viewModel,
                expenseId = id,
                onDone = {
                    navController.popBackStack()
                }
            )
        }
    }
}