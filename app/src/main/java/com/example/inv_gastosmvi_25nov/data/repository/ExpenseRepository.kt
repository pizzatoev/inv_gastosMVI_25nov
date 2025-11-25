package com.example.inv_gastosmvi_25nov.data.repository

import com.example.inv_gastosmvi_25nov.data.local.dao.ExpenseDao
import com.example.inv_gastosmvi_25nov.data.local.entity.ExpenseEntity
import kotlinx.coroutines.flow.Flow

class ExpenseRepository(
    private val dao: ExpenseDao
) {

    fun getAllExpenses(): Flow<List<ExpenseEntity>> =
        dao.getAll()

    fun getExpensesByCategory(categoryId: Int): Flow<List<ExpenseEntity>> =
        dao.getByCategory(categoryId)

    suspend fun insertExpense(expense: ExpenseEntity) =
        dao.insert(expense)

    suspend fun updateExpense(expense: ExpenseEntity) =
        dao.update(expense)

    suspend fun deleteExpense(expense: ExpenseEntity) =
        dao.delete(expense)
}
