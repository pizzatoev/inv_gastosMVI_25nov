package com.example.inv_gastosmvi_25nov.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.inv_gastosmvi_25nov.feature_expenses.ui.ExpenseListScreen
import com.example.inv_gastosmvi_25nov.feature_expense_form.ui.ExpenseFormScreen
import com.example.inv_gastosmvi_25nov.feature_categories.ui.CategoryListScreen

@Composable
fun AppNavHost(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = NavigationRoutes.EXPENSE_LIST
    ) {

        // Lista de gastos
        composable(NavigationRoutes.EXPENSE_LIST) {
            ExpenseListScreen(
                onAddExpense = { navController.navigate(NavigationRoutes.EXPENSE_FORM) },
                onCategoriesClick = { navController.navigate(NavigationRoutes.CATEGORY_LIST) }
            )
        }

        // Formulario de gastos
        composable(NavigationRoutes.EXPENSE_FORM) {
            ExpenseFormScreen(
                onBack = { navController.popBackStack() }
            )
        }

        // Categorías
        composable(NavigationRoutes.CATEGORY_LIST) {
            CategoryListScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
