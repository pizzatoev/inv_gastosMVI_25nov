package com.example.inv_gastosmvi_25nov.feature_expense_form.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inv_gastosmvi_25nov.MyApp
import com.example.inv_gastosmvi_25nov.feature_expense_form.intent.ExpenseFormIntent
import com.example.inv_gastosmvi_25nov.feature_expense_form.viewmodel.ExpenseFormViewModel
import com.example.inv_gastosmvi_25nov.ui.AppViewModelFactory
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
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

    LaunchedEffect(state.saved) {
        if (state.saved) {
            onBack()
        }
    }

    // Validaciones en tiempo real
    val amountError = remember(state.amount) {
        when {
            state.amount.isBlank() -> null
            state.amount.toDoubleOrNull() == null -> "Ingresa un monto válido"
            state.amount.toDoubleOrNull()!! <= 0 -> "El monto debe ser mayor a 0"
            else -> null
        }
    }
    
    val categoryError = remember(state.selectedCategoryId) {
        if (state.selectedCategoryId == null) "Selecciona una categoría" else null
    }
    
    val isFormValid = amountError == null && categoryError == null && state.amount.isNotBlank()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        "Nuevo Gasto",
                        fontWeight = FontWeight.SemiBold
                    ) 
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Monto
            OutlinedTextField(
                value = state.amount,
                onValueChange = { 
                    // Solo permitir números y punto decimal
                    if (it.isEmpty() || it.matches(Regex("^\\d*\\.?\\d*$"))) {
                        vm.handleIntent(ExpenseFormIntent.OnAmountChange(it))
                    }
                },
                label = { Text("Monto (Bs)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = amountError != null,
                supportingText = amountError?.let { { Text(it) } },
                leadingIcon = {
                    Text(
                        "Bs",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                },
                placeholder = { Text("0.00") }
            )

            // Descripción
            OutlinedTextField(
                value = state.description,
                onValueChange = { vm.handleIntent(ExpenseFormIntent.OnDescriptionChange(it)) },
                label = { Text("Descripción (opcional)") },
                modifier = Modifier.fillMaxWidth(),
                maxLines = 3,
                placeholder = { Text("Ej: Almuerzo en restaurante") }
            )

            // Categoría
            Column {
                Text(
                    "Categoría *",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                DropdownMenuCategories(
                    categories = state.categories,
                    selectedId = state.selectedCategoryId,
                    onSelect = { vm.handleIntent(ExpenseFormIntent.OnCategorySelected(it)) }
                )
                if (categoryError != null) {
                    Text(
                        categoryError,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                    )
                }
            }

            Spacer(Modifier.weight(1f))

            // Mensaje de error general
            state.error?.let { error ->
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        error,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }

            // Botón guardar
            Button(
                onClick = { vm.handleIntent(ExpenseFormIntent.OnSaveClicked) },
                modifier = Modifier.fillMaxWidth(),
                enabled = isFormValid && !state.isSaving
            ) {
                if (state.isSaving) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                    Spacer(Modifier.width(8.dp))
                }
                Text(if (state.isSaving) "Guardando..." else "Guardar")
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ExpenseFormScreenPreview() {
    MaterialTheme {
        ExpenseFormScreen(
            onBack = {}
        )
    }
}
