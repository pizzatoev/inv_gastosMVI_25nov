package com.example.inv_gastosmvi_25nov.feature_income_form.state

data class IncomeFormState(
    val amount: String = "",
    val description: String = "",
    val isSaving: Boolean = false,
    val saved: Boolean = false,
    val error: String? = null
)

