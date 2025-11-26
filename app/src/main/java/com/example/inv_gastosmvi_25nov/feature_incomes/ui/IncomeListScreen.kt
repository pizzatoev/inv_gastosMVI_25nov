package com.example.inv_gastosmvi_25nov.feature_incomes.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inv_gastosmvi_25nov.MyApp
import com.example.inv_gastosmvi_25nov.feature_incomes.intent.IncomeIntent
import com.example.inv_gastosmvi_25nov.feature_incomes.state.IncomeState
import com.example.inv_gastosmvi_25nov.feature_incomes.viewmodel.IncomeViewModel
import com.example.inv_gastosmvi_25nov.ui.AppViewModelFactory
import com.example.inv_gastosmvi_25nov.ui.components.EmptyState
import com.example.inv_gastosmvi_25nov.ui.components.LoadingState
import java.util.Locale

// Colores pastel modernos
private val pastelVerdeMenta = Color(0xFFA8E6CF)
private val fondoGrisClaro = Color(0xFFF8F9FA)
private val fondoBlanco = Color(0xFFFFFFFF)
private val textoOscuro = Color(0xFF2C3E50)
private val textoGris = Color(0xFF7F8C8D)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IncomeListScreen(
    onAddIncome: () -> Unit,
    onBack: () -> Unit = {}
) {
    val context = LocalContext.current.applicationContext as MyApp
    val vm: IncomeViewModel = viewModel(
        factory = AppViewModelFactory(context) { app ->
            IncomeViewModel(app)
        }
    )
    
    val state: IncomeState by vm.state.collectAsState()

    LaunchedEffect(Unit) {
        vm.handleIntent(IncomeIntent.LoadData)
    }

    Scaffold(
        containerColor = fondoGrisClaro,
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        "Mis Ingresos",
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
                onClick = onAddIncome,
                containerColor = pastelVerdeMenta,
                contentColor = Color.White
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Agregar ingreso")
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
            // Card de total - Estilo moderno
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
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        "Total de Ingresos",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = textoOscuro
                    )
                    Text(
                        "Bs ${String.format(Locale.getDefault(), "%.2f", state.total)}",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = pastelVerdeMenta
                    )
                }
            }

            // Contenido principal
            when {
                state.isLoading -> {
                    LoadingState("Cargando ingresos...")
                }
                state.incomes.isEmpty() -> {
                    EmptyState(
                        title = "No tienes ingresos registrados",
                        message = "Comienza agregando tu primer ingreso",
                        actionText = "Agregar ingreso",
                        onAction = onAddIncome
                    )
                }
                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(
                            items = state.incomes,
                            key = { it.id }
                        ) { income ->
                            IncomeCard(
                                description = income.description,
                                amount = income.amount,
                                date = income.dateMillis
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
fun IncomeListScreenPreview() {
    MaterialTheme {
        IncomeListScreen(
            onAddIncome = {},
            onBack = {}
        )
    }
}

