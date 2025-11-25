package com.example.inv_gastosmvi_25nov.feature_expenses.intent

sealed class ExpenseIntent {
    object LoadData : ExpenseIntent()
    data class OnCategorySelected(val categoryId: Int?) : ExpenseIntent()
}
