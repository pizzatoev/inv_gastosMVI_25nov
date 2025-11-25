package com.example.inv_gastosmvi_25nov.feature_expense_form.intent

sealed class ExpenseFormIntent {
    object LoadData : ExpenseFormIntent()
    data class OnAmountChange(val value: String) : ExpenseFormIntent()
    data class OnDescriptionChange(val value: String) : ExpenseFormIntent()
    data class OnCategorySelected(val categoryId: Int?) : ExpenseFormIntent()
    object OnSaveClicked : ExpenseFormIntent()
}
