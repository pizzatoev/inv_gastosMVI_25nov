package com.example.inv_gastosmvi_25nov.feature_income_form.intent

sealed class IncomeFormIntent {
    object LoadData : IncomeFormIntent()
    data class OnAmountChange(val value: String) : IncomeFormIntent()
    data class OnDescriptionChange(val value: String) : IncomeFormIntent()
    object OnSaveClicked : IncomeFormIntent()
}

