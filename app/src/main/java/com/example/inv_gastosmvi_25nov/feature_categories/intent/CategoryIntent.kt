package com.example.inv_gastosmvi_25nov.feature_categories.intent

import com.example.inv_gastosmvi_25nov.data.local.entity.CategoryEntity

sealed class CategoryIntent {
    object LoadData : CategoryIntent()
    data class AddCategory(val name: String, val colorHex: String) : CategoryIntent()
    data class DeleteCategory(val category: CategoryEntity) : CategoryIntent()
}
