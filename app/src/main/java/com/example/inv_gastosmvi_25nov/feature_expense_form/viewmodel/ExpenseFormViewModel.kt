package com.example.inv_gastosmvi_25nov.feature_expense_form.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inv_gastosmvi_25nov.MyApp
import com.example.inv_gastosmvi_25nov.data.local.entity.ExpenseEntity
import com.example.inv_gastosmvi_25nov.feature_expense_form.intent.ExpenseFormIntent
import com.example.inv_gastosmvi_25nov.feature_expense_form.state.ExpenseFormState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ExpenseFormViewModel(app: MyApp) : ViewModel() {

    private val categoryRepo = app.container.categoryRepository
    private val expenseRepo = app.container.expenseRepository

    private val _state = MutableStateFlow(ExpenseFormState())
    val state: StateFlow<ExpenseFormState> = _state

    fun handleIntent(intent: ExpenseFormIntent) {
        when (intent) {
            ExpenseFormIntent.LoadData -> loadData()
            is ExpenseFormIntent.OnAmountChange -> _state.update { it.copy(amount = intent.value) }
            is ExpenseFormIntent.OnDescriptionChange -> _state.update { it.copy(description = intent.value) }
            is ExpenseFormIntent.OnCategorySelected -> _state.update { it.copy(selectedCategoryId = intent.categoryId) }
            ExpenseFormIntent.OnSaveClicked -> save()
        }
    }

    private fun loadData() {
        viewModelScope.launch {
            categoryRepo.getCategories().collect { categories ->
                _state.update {
                    it.copy(
                        categories = categories,
                        selectedCategoryId = categories.firstOrNull()?.id
                    )
                }
            }
        }
    }

    private fun save() {
        val amountDouble = _state.value.amount.toDoubleOrNull()
        val categoryId = _state.value.selectedCategoryId

        if (amountDouble == null || amountDouble <= 0.0 || categoryId == null) {
            _state.update { it.copy(error = "Datos inválidos") }
            return
        }

        viewModelScope.launch {
            _state.update { it.copy(isSaving = true) }

            val expense = ExpenseEntity(
                amount = amountDouble,
                description = _state.value.description,
                dateMillis = System.currentTimeMillis(),
                categoryId = categoryId
            )

            expenseRepo.insertExpense(expense)

            _state.update { it.copy(isSaving = false, saved = true) }
        }
    }
}
