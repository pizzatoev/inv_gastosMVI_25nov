package com.example.inv_gastosmvi_25nov.feature_expenses.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inv_gastosmvi_25nov.MyApp
import com.example.inv_gastosmvi_25nov.feature_expenses.intent.ExpenseIntent
import com.example.inv_gastosmvi_25nov.feature_expenses.state.ExpenseState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.Job

class ExpenseViewModel(
    app: MyApp
) : ViewModel() {

    private val expenseRepo = app.container.expenseRepository
    private val categoryRepo = app.container.categoryRepository

    private val _state = MutableStateFlow(ExpenseState())
    val state: StateFlow<ExpenseState> = _state
    
    private var expensesJob: Job? = null
    private var categoriesJob: Job? = null

    fun handleIntent(intent: ExpenseIntent) {
        when (intent) {
            is ExpenseIntent.LoadData -> loadData()
            is ExpenseIntent.OnCategorySelected -> onCategorySelected(intent.categoryId)
        }
    }

    private fun loadData() {
        _state.update { it.copy(isLoading = true) }

        // Cancelar trabajos anteriores si existen
        expensesJob?.cancel()
        categoriesJob?.cancel()

        // Cargar categorías
        categoriesJob = viewModelScope.launch {
            categoryRepo.getCategories().collect { categories ->
                _state.update { 
                    it.copy(categories = categories)
                }
            }
        }

        // Cargar todos los gastos
        expensesJob = viewModelScope.launch {
            expenseRepo.getAllExpenses().collect { allExpenses ->
                updateExpensesList(allExpenses)
            }
        }
    }
    
    private fun updateExpensesList(allExpenses: List<com.example.inv_gastosmvi_25nov.data.local.entity.ExpenseEntity>) {
        val selectedCategoryId = _state.value.selectedCategoryId
        val filteredExpenses = if (selectedCategoryId != null) {
            allExpenses.filter { it.categoryId == selectedCategoryId }
        } else {
            allExpenses
        }
        
        _state.update { 
            it.copy(
                expenses = filteredExpenses,
                total = allExpenses.sumOf { it.amount },
                categoryTotal = if (selectedCategoryId != null) {
                    filteredExpenses.sumOf { it.amount }
                } else {
                    0.0
                },
                isLoading = false
            )
        }
    }

    private fun onCategorySelected(catId: Int?) {
        _state.update { it.copy(selectedCategoryId = catId) }
        // Forzar actualización inmediata con los gastos actuales
        // El Flow se actualizará automáticamente cuando haya cambios en la BD
        viewModelScope.launch {
            expenseRepo.getAllExpenses().first().let { allExpenses ->
                updateExpensesList(allExpenses)
            }
        }
    }
}
