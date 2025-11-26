package com.example.inv_gastosmvi_25nov.feature_expenses.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inv_gastosmvi_25nov.MyApp
import com.example.inv_gastosmvi_25nov.feature_expenses.intent.ExpenseIntent
import com.example.inv_gastosmvi_25nov.feature_expenses.state.ExpenseState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ExpenseViewModel(
    app: MyApp
) : ViewModel() {

    private val expenseRepo = app.container.expenseRepository
    private val categoryRepo = app.container.categoryRepository

    private val _state = MutableStateFlow(ExpenseState())
    val state: StateFlow<ExpenseState> = _state

    fun handleIntent(intent: ExpenseIntent) {
        when (intent) {
            is ExpenseIntent.LoadData -> loadData()
            is ExpenseIntent.OnCategorySelected -> onCategorySelected(intent.categoryId)
        }
    }

    private fun loadData() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }

            // Cargar categorías
            categoryRepo.getCategories().collect { categories ->
                _state.update { it.copy(categories = categories) }
            }
        }

        // Cargar todos los gastos para calcular el total general
        viewModelScope.launch {
            expenseRepo.getAllExpenses().collect { allExpenses ->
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
                        }
                    )
                }
            }
        }
    }

    private fun onCategorySelected(catId: Int?) {
        _state.update { it.copy(selectedCategoryId = catId) }

        viewModelScope.launch {
            expenseRepo.getAllExpenses().collect { allExpenses ->
                val filteredExpenses = if (catId == null) {
                    allExpenses
                } else {
                    allExpenses.filter { it.categoryId == catId }
                }
                
                _state.update { 
                    it.copy(
                        expenses = filteredExpenses,
                        total = allExpenses.sumOf { it.amount },
                        categoryTotal = if (catId != null) {
                            filteredExpenses.sumOf { it.amount }
                        } else {
                            0.0
                        }
                    )
                }
            }
        }
    }
}
