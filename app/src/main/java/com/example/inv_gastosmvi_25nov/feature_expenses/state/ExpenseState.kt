package com.example.inv_gastosmvi_25nov.feature_expenses.state

import com.example.inv_gastosmvi_25nov.data.local.entity.CategoryEntity
import com.example.inv_gastosmvi_25nov.data.local.entity.ExpenseEntity

data class ExpenseState(
    val isLoading: Boolean = false,
    val expenses: List<ExpenseEntity> = emptyList(),
    val categories: List<CategoryEntity> = emptyList(),
    val selectedCategoryId: Int? = null,
    val total: Double = 0.0,
    val categoryTotal: Double = 0.0
)

