package com.example.inv_gastosmvi_25nov.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.inv_gastosmvi_25nov.ui.screens.DashboardScreen
import com.example.inv_gastosmvi_25nov.feature_expenses.ui.ExpenseListScreen
import com.example.inv_gastosmvi_25nov.feature_expense_form.ui.ExpenseFormScreen
import com.example.inv_gastosmvi_25nov.feature_categories.ui.CategoryListScreen
import com.example.inv_gastosmvi_25nov.feature_incomes.ui.IncomeListScreen
import com.example.inv_gastosmvi_25nov.feature_income_form.ui.IncomeFormScreen

@Composable
fun AppNavHost(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = NavigationRoutes.DASHBOARD
    ) {

        // Dashboard - Pantalla principal
        composable(NavigationRoutes.DASHBOARD) {
            DashboardScreen(
                onNavigateToExpenses = { navController.navigate(NavigationRoutes.EXPENSE_LIST) },
                onNavigateToIncomes = { navController.navigate(NavigationRoutes.INCOME_LIST) }
            )
        }

        // Lista de gastos
        composable(NavigationRoutes.EXPENSE_LIST) {
            ExpenseListScreen(
                onAddExpense = { navController.navigate(NavigationRoutes.EXPENSE_FORM) },
                onCategoriesClick = { navController.navigate(NavigationRoutes.CATEGORY_LIST) },
                onBack = { navController.navigate(NavigationRoutes.DASHBOARD) }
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

        // Lista de ingresos
        composable(NavigationRoutes.INCOME_LIST) {
            IncomeListScreen(
                onAddIncome = { navController.navigate(NavigationRoutes.INCOME_FORM) },
                onBack = { navController.navigate(NavigationRoutes.DASHBOARD) }
            )
        }

        // Formulario de ingresos
        composable(NavigationRoutes.INCOME_FORM) {
            IncomeFormScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
