package com.example.inv_gastosmvi_25nov.feature_incomes.state

import com.example.inv_gastosmvi_25nov.data.local.entity.IncomeEntity

data class IncomeState(
    val isLoading: Boolean = false,
    val incomes: List<IncomeEntity> = emptyList(),
    val total: Double = 0.0
)

