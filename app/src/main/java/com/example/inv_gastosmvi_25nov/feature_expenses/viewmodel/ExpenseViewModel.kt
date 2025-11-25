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

        viewModelScope.launch {
            expenseRepo.getAllExpenses().collect { expenses ->
                _state.update { it.copy(expenses = expenses) }
                calculateTotal(expenses)
            }
        }
    }

    private fun onCategorySelected(catId: Int?) {
        _state.update { it.copy(selectedCategoryId = catId) }

        viewModelScope.launch {
            if (catId == null) {
                expenseRepo.getAllExpenses().collect { expenses ->
                    _state.update { it.copy(expenses = expenses) }
                    calculateTotal(expenses)
                }
            } else {
                expenseRepo.getExpensesByCategory(catId).collect { expenses ->
                    _state.update { it.copy(expenses = expenses) }
                    calculateTotal(expenses)
                }
            }
        }
    }

    private fun calculateTotal(expenses: List<Any>) {
        val totalAmount = expenses.sumOf {
            (it as com.example.inv_gastosmvi_25nov.data.local.entity.ExpenseEntity).amount
        }
        _state.update { it.copy(total = totalAmount) }
    }
}
