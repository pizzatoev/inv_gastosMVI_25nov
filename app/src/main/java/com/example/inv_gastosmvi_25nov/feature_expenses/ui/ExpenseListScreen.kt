package com.example.inv_gastosmvi_25nov.feature_expenses.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Category
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import java.util.Locale
import com.example.inv_gastosmvi_25nov.MyApp
import com.example.inv_gastosmvi_25nov.feature_expenses.intent.ExpenseIntent
import com.example.inv_gastosmvi_25nov.feature_expenses.state.ExpenseState
import com.example.inv_gastosmvi_25nov.feature_expenses.viewmodel.ExpenseViewModel
import com.example.inv_gastosmvi_25nov.ui.AppViewModelFactory
import com.example.inv_gastosmvi_25nov.ui.components.EmptyState
import com.example.inv_gastosmvi_25nov.ui.components.LoadingState

// Colores pastel modernos
private val pastelMorado = Color(0xFFD4A5F5)
private val pastelVerdeMenta = Color(0xFFA8E6CF)
private val fondoGrisClaro = Color(0xFFF8F9FA)
private val fondoBlanco = Color(0xFFFFFFFF)
private val textoOscuro = Color(0xFF2C3E50)
private val textoGris = Color(0xFF7F8C8D)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseListScreen(
    onAddExpense: () -> Unit,
    onCategoriesClick: () -> Unit,
    onBack: () -> Unit = {}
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
        containerColor = fondoGrisClaro,
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        "Mis Gastos",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = textoOscuro
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver",
                            tint = textoOscuro
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = fondoBlanco
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddExpense,
                containerColor = pastelMorado,
                contentColor = Color.White
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Agregar gasto")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(fondoGrisClaro)
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Card de totales - Estilo moderno
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 4.dp,
                        shape = RoundedCornerShape(24.dp),
                        spotColor = Color.Black.copy(alpha = 0.06f)
                    )
                    .clip(RoundedCornerShape(24.dp))
                    .background(fondoBlanco)
                    .padding(24.dp)
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Total general
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Total General",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = textoOscuro
                        )
                        Text(
                            "Bs ${String.format(Locale.getDefault(), "%.2f", state.total)}",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = pastelMorado
                        )
                    }

                    // Total por categoría si hay filtro
                    if (state.selectedCategoryId != null) {
                        Divider(color = fondoGrisClaro)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            val selectedCategory = state.categories.find { it.id == state.selectedCategoryId }
                            val categoryColor = try {
                                Color(android.graphics.Color.parseColor(selectedCategory?.colorHex ?: "#D4A5F5"))
                            } catch (e: Exception) {
                                pastelMorado
                            }
                            Text(
                                "Total ${selectedCategory?.name ?: "Categoría"}",
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.Medium,
                                color = textoGris
                            )
                            Text(
                                "Bs ${String.format(Locale.getDefault(), "%.2f", state.categoryTotal)}",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = categoryColor
                            )
                        }
                    }
                }
            }

            // Botón de Categorías - Estilo moderno
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 4.dp,
                        shape = RoundedCornerShape(20.dp),
                        spotColor = Color.Black.copy(alpha = 0.06f)
                    )
                    .clip(RoundedCornerShape(20.dp))
                    .background(pastelVerdeMenta)
                    .clickable { onCategoriesClick() }
                    .padding(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color.White.copy(alpha = 0.4f))
                                .padding(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Category,
                                contentDescription = null,
                                modifier = Modifier.fillMaxSize(),
                                tint = Color.White
                            )
                        }
                        Text(
                            "Gestionar Categorías",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }

            // Filtros de categorías
            if (state.categories.isNotEmpty()) {
                CategoryChipRow(
                    categories = state.categories,
                    selectedId = state.selectedCategoryId,
                    onSelect = { vm.handleIntent(ExpenseIntent.OnCategorySelected(it)) }
                )
            }

            // Contenido principal
            when {
                state.isLoading -> {
                    LoadingState("Cargando gastos...")
                }
                state.expenses.isEmpty() -> {
                    EmptyState(
                        title = if (state.selectedCategoryId != null) {
                            "No hay gastos en esta categoría"
                        } else {
                            "No tienes gastos registrados"
                        },
                        message = if (state.selectedCategoryId != null) {
                            "Intenta seleccionar otra categoría o agrega un nuevo gasto"
                        } else {
                            "Comienza agregando tu primer gasto para llevar un control de tus finanzas"
                        },
                        actionText = "Agregar gasto",
                        onAction = onAddExpense
                    )
                }
                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(
                            items = state.expenses,
                            key = { it.id }
                        ) { expense ->
                            val category = state.categories.find { it.id == expense.categoryId }
                            ExpenseCard(
                                description = expense.description,
                                amount = expense.amount,
                                date = expense.dateMillis,
                                categoryName = category?.name,
                                categoryColor = category?.colorHex
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ExpenseListScreenPreview() {
    MaterialTheme {
        ExpenseListScreen(
            onAddExpense = {},
            onCategoriesClick = {},
            onBack = {}
        )
    }
}
