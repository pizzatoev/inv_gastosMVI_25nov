package com.example.inv_gastosmvi_25nov.feature_expenses.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inv_gastosmvi_25nov.MyApp
import com.example.inv_gastosmvi_25nov.feature_expenses.intent.ExpenseIntent
import com.example.inv_gastosmvi_25nov.feature_expenses.viewmodel.ExpenseViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseListScreen(
    onAddExpense: () -> Unit,
    onCategoriesClick: () -> Unit,
    vm: ExpenseViewModel = viewModel(
        factory = androidx.lifecycle.viewmodel.initializer {
            ExpenseViewModel(
                (this[androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as MyApp)
            )
        }
    )
) {
    val state by vm.state.collectAsState()

    LaunchedEffect(Unit) {
        vm.handleIntent(ExpenseIntent.LoadData)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mis Gastos") },
                actions = {
                    IconButton(onClick = onCategoriesClick) {
                        Icon(Icons.Default.List, contentDescription = "Categorias")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddExpense) {
                Icon(Icons.Default.Add, contentDescription = "Agregar gasto")
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding).padding(16.dp)) {

            Text(
                "Total: Bs ${state.total}",
                style = MaterialTheme.typography.headlineMedium
            )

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
                    ExpenseCard(
                        description = expense.description,
                        amount = expense.amount,
                        date = expense.dateMillis
                    )
                }
            }
        }
    }
}
