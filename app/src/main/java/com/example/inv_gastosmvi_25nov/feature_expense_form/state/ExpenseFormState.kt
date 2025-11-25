package com.example.inv_gastosmvi_25nov.feature_expense_form.state

import com.example.inv_gastosmvi_25nov.data.local.entity.CategoryEntity

data class ExpenseFormState(
    val amount: String = "",
    val description: String = "",
    val categories: List<CategoryEntity> = emptyList(),
    val selectedCategoryId: Int? = null,
    val isSaving: Boolean = false,
    val saved: Boolean = false,
    val error: String? = null
)
