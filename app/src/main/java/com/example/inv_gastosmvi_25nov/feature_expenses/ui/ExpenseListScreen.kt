package com.example.inv_gastosmvi_25nov.feature_expenses.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import java.util.Locale
import com.example.inv_gastosmvi_25nov.MyApp
import com.example.inv_gastosmvi_25nov.feature_expenses.intent.ExpenseIntent
import com.example.inv_gastosmvi_25nov.feature_expenses.state.ExpenseState
import com.example.inv_gastosmvi_25nov.feature_expenses.viewmodel.ExpenseViewModel
import com.example.inv_gastosmvi_25nov.ui.AppViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseListScreen(
    onAddExpense: () -> Unit,
    onCategoriesClick: () -> Unit
) {
    val context = LocalContext.current.applicationContext as MyApp
    val vm: ExpenseViewModel = viewModel(
        factory = AppViewModelFactory(context) { app ->
            ExpenseViewModel(app)
        }
    )
    
    val state: ExpenseState by vm.state.collectAsState()

    LaunchedEffect(Unit) {
        vm.handleIntent(ExpenseIntent.LoadData)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mis Gastos") },
                actions = {
                    IconButton(onClick = onCategoriesClick) {
                        Icon(Icons.AutoMirrored.Filled.List, contentDescription = "Categorias")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddExpense) {
                Icon(Icons.Filled.Add, contentDescription = "Agregar gasto")
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding).padding(16.dp)) {

            // Total general
            Text(
                "Total General: Bs ${String.format(Locale.getDefault(), "%.2f", state.total)}",
                style = MaterialTheme.typography.headlineMedium
            )

            // Total por categoría si hay filtro
            if (state.selectedCategoryId != null) {
                Spacer(Modifier.height(4.dp))
                Text(
                    "Total Categoría: Bs ${String.format(Locale.getDefault(), "%.2f", state.categoryTotal)}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(Modifier.height(8.dp))

            CategoryChipRow(
                categories = state.categories,
                selectedId = state.selectedCategoryId,
                onSelect = { vm.handleIntent(ExpenseIntent.OnCategorySelected(it)) }
            )

            Spacer(Modifier.height(16.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(state.expenses) { expense ->
                    val category = state.categories.find { it.id == expense.categoryId }
                    ExpenseCard(
                        description = expense.description,
                        amount = expense.amount,
                        date = expense.dateMillis,
                        categoryName = category?.name
                    )
                }
            }
        }
    }
}
