package com.example.inv_gastosmvi_25nov.feature_categories.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inv_gastosmvi_25nov.MyApp
import com.example.inv_gastosmvi_25nov.feature_categories.intent.CategoryIntent
import com.example.inv_gastosmvi_25nov.feature_categories.viewmodel.CategoryViewModel
import com.example.inv_gastosmvi_25nov.ui.AppViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryListScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current.applicationContext as MyApp
    val vm: CategoryViewModel = viewModel(
        factory = AppViewModelFactory(context) { app ->
            CategoryViewModel(app)
        }
    )
    
    val state by vm.state.collectAsState()

    LaunchedEffect(Unit) {
        vm.handleIntent(CategoryIntent.LoadData)
    }

    var newName by remember { mutableStateOf("") }
    var newColor by remember { mutableStateOf("#FF9800") }
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Categorías") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Icon(Icons.Filled.Add, contentDescription = "Agregar categoría")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).padding(16.dp),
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
                    if (newName.isNotBlank()) {
                        vm.handleIntent(CategoryIntent.AddCategory(newName, newColor))
                        newName = ""
                        showDialog = false
                    }
                }) {
                    Text("Guardar")
                }
            }
        )
        }
    }
}
