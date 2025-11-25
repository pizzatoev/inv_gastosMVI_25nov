package com.example.inv_gastosmvi_25nov.data.repository

import com.example.inv_gastosmvi_25nov.data.local.dao.CategoryDao
import com.example.inv_gastosmvi_25nov.data.local.entity.CategoryEntity
import kotlinx.coroutines.flow.Flow

class CategoryRepository(
    private val dao: CategoryDao
) {

    fun getCategories(): Flow<List<CategoryEntity>> =
        dao.getAll()

    suspend fun insertCategory(category: CategoryEntity) =
        dao.insert(category)

    suspend fun deleteCategory(category: CategoryEntity) =
        dao.delete(category)
}
