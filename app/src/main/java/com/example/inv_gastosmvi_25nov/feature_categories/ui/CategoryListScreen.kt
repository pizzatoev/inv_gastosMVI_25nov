package com.example.inv_gastosmvi_25nov.feature_categories.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inv_gastosmvi_25nov.MyApp
import com.example.inv_gastosmvi_25nov.feature_categories.intent.CategoryIntent
import com.example.inv_gastosmvi_25nov.feature_categories.viewmodel.CategoryViewModel
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inv_gastosmvi_25nov.feature_expenses.viewmodel.ExpenseViewModel
import com.example.inv_gastosmvi_25nov.ui.AppViewModelFactory


@Composable
fun CategoryListScreen(
    onBack: () -> Unit,
    onAdd: () -> Unit,

    val context = LocalContext.current.applicationContext as MyApp
    val vm: ExpenseViewModel = viewModel(
        factory = AppViewModelFactory(context) { app ->
            ExpenseViewModel(app)
        }
    )

) {
    val state by vm.state.collectAsState()

    LaunchedEffect(Unit) {
        vm.handleIntent(CategoryIntent.LoadData)
    }

    var newName by remember { mutableStateOf("") }
    var newColor by remember { mutableStateOf("#FF9800") }
    var showDialog by remember { mutableStateOf(false) }

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(state.categories) { cat ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                elevation = CardDefaults.cardElevation(3.dp)
            ) {
                Row(
                    Modifier
                        .padding(16.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(cat.name, style = MaterialTheme.typography.titleMedium)

                    Button(onClick = {
                        vm.handleIntent(CategoryIntent.DeleteCategory(cat))
                    }) {
                        Text("Eliminar")
                    }
                }
            }
        }
    }


    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Nueva categoría") },
            text = {
                Column {
                    OutlinedTextField(
                        value = newName,
                        onValueChange = { newName = it },
                        label = { Text("Nombre") }
                    )
                    OutlinedTextField(
                        value = newColor,
                        onValueChange = { newColor = it },
                        label = { Text("Color Hex (#FF0000)") }
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    vm.handleIntent(CategoryIntent.AddCategory(newName, newColor))
                    showDialog = false
                }) {
                    Text("Guardar")
                }
            }
        )
    }
}
