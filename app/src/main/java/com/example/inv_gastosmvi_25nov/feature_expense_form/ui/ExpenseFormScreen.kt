package com.example.inv_gastosmvi_25nov.feature_expense_form.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inv_gastosmvi_25nov.MyApp
import com.example.inv_gastosmvi_25nov.feature_expense_form.intent.ExpenseFormIntent
import com.example.inv_gastosmvi_25nov.feature_expense_form.viewmodel.ExpenseFormViewModel
import com.example.inv_gastosmvi_25nov.ui.AppViewModelFactory

@Composable
fun ExpenseFormScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current.applicationContext as MyApp
    val vm: ExpenseFormViewModel = viewModel(
        factory = AppViewModelFactory(context) { app ->
            ExpenseFormViewModel(app)
        }
    )
    
    val state by vm.state.collectAsState()

    LaunchedEffect(Unit) {
        vm.handleIntent(ExpenseFormIntent.LoadData)
    }

    if (state.saved) {
        onBack()
    }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "Registrar gasto",
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = state.amount,
            onValueChange = { vm.handleIntent(ExpenseFormIntent.OnAmountChange(it)) },
            label = { Text("Monto (Bs)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = state.description,
            onValueChange = { vm.handleIntent(ExpenseFormIntent.OnDescriptionChange(it)) },
            label = { Text("Descripción") },
            modifier = Modifier.fillMaxWidth()
        )

        DropdownMenuCategories(
            categories = state.categories,
            selectedId = state.selectedCategoryId,
            onSelect = { vm.handleIntent(ExpenseFormIntent.OnCategorySelected(it)) }
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = { vm.handleIntent(ExpenseFormIntent.OnSaveClicked) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar")
        }
    }

}
