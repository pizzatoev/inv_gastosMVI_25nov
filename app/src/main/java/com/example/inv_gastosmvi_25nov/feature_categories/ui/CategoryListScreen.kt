package com.example.inv_gastosmvi_25nov.feature_categories.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inv_gastosmvi_25nov.MyApp
import com.example.inv_gastosmvi_25nov.feature_categories.intent.CategoryIntent
import com.example.inv_gastosmvi_25nov.feature_categories.viewmodel.CategoryViewModel
import com.example.inv_gastosmvi_25nov.ui.AppViewModelFactory
import com.example.inv_gastosmvi_25nov.ui.components.EmptyState
import com.example.inv_gastosmvi_25nov.ui.components.LoadingState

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

    // Colores predeterminados
    val predefinedColors = listOf(
        "#FF5722", // Rojo
        "#FF9800", // Naranja
        "#FFC107", // Ámbar
        "#4CAF50", // Verde
        "#2196F3", // Azul
        "#9C27B0", // Púrpura
        "#E91E63", // Rosa
        "#00BCD4"  // Cian
    )
    
    var newName by remember { mutableStateOf("") }
    var newColor by remember { mutableStateOf(predefinedColors[1]) } // Naranja por defecto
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
        when {
            state.isLoading -> {
                LoadingState("Cargando categorías...")
            }
            state.categories.isEmpty() -> {
                EmptyState(
                    title = "No hay categorías",
                    message = "Crea tu primera categoría para organizar tus gastos",
                    actionText = "Crear categoría",
                    onAction = { showDialog = true }
                )
            }
            else -> {
                LazyColumn(
                    modifier = Modifier.padding(padding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(state.categories) { cat ->
                        val categoryColor = try {
                            Color(android.graphics.Color.parseColor(cat.colorHex))
                        } catch (e: Exception) {
                            MaterialTheme.colorScheme.primary
                        }
                        
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(40.dp)
                                            .background(categoryColor, CircleShape)
                                    )
                                    Column {
                                        Text(
                                            cat.name,
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                        Text(
                                            cat.colorHex,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }

                                IconButton(
                                    onClick = {
                                        vm.handleIntent(CategoryIntent.DeleteCategory(cat))
                                    },
                                    colors = IconButtonDefaults.iconButtonColors(
                                        contentColor = MaterialTheme.colorScheme.error
                                    )
                                ) {
                                    Icon(
                                        Icons.Default.Delete,
                                        contentDescription = "Eliminar categoría"
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Diálogo para agregar categoría
        if (showDialog) {
            AlertDialog(
                onDismissRequest = { 
                    showDialog = false
                    newName = ""
                    newColor = predefinedColors[1] // Naranja por defecto
                },
                title = { 
                    Text(
                        "Nueva Categoría",
                        fontWeight = FontWeight.SemiBold
                    ) 
                },
                text = {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        OutlinedTextField(
                            value = newName,
                            onValueChange = { newName = it },
                            label = { Text("Nombre de la categoría") },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text("Ej: Comida, Transporte, Ocio") },
                            singleLine = true
                        )
                        
                        Column {
                            Text(
                                "Selecciona un color",
                                style = MaterialTheme.typography.labelLarge,
                                modifier = Modifier.padding(bottom = 12.dp)
                            )
                            
                            // Preview del color seleccionado
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(bottom = 12.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .background(
                                            try {
                                                Color(android.graphics.Color.parseColor(newColor))
                                            } catch (e: Exception) {
                                                MaterialTheme.colorScheme.primary
                                            },
                                            CircleShape
                                        )
                                )
                                Text(
                                    text = newColor,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            
                            // Selector de colores con scroll horizontal
                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                items(predefinedColors) { colorHex ->
                                    val isSelected = newColor == colorHex
                                    Box(
                                        modifier = Modifier
                                            .size(48.dp)
                                            .background(
                                                Color(android.graphics.Color.parseColor(colorHex)),
                                                CircleShape
                                            )
                                            .then(
                                                if (isSelected) {
                                                    Modifier
                                                        .border(
                                                            width = 3.dp,
                                                            color = MaterialTheme.colorScheme.primary,
                                                            shape = CircleShape
                                                        )
                                                } else {
                                                    Modifier
                                                }
                                            )
                                            .clickable { newColor = colorHex },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (isSelected) {
                                            Icon(
                                                imageVector = Icons.Filled.CheckCircle,
                                                contentDescription = "Seleccionado",
                                                tint = Color.White,
                                                modifier = Modifier.size(24.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            if (newName.isNotBlank()) {
                                vm.handleIntent(CategoryIntent.AddCategory(newName, newColor))
                                newName = ""
                                newColor = predefinedColors[1] // Naranja por defecto
                                showDialog = false
                            }
                        },
                        enabled = newName.isNotBlank()
                    ) {
                        Text("Guardar")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            showDialog = false
                            newName = ""
                            newColor = predefinedColors[1] // Naranja por defecto
                        }
                    ) {
                        Text("Cancelar")
                    }
                }
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CategoryListScreenPreview() {
    MaterialTheme {
        CategoryListScreen(
            onBack = {}
        )
    }
}
