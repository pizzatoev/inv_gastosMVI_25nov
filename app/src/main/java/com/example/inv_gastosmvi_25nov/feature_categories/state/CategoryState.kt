package com.example.inv_gastosmvi_25nov.feature_categories.state

import com.example.inv_gastosmvi_25nov.data.local.entity.CategoryEntity

data class CategoryState(
    val isLoading: Boolean = false,
    val categories: List<CategoryEntity> = emptyList(),
    val showAddDialog: Boolean = false
)
