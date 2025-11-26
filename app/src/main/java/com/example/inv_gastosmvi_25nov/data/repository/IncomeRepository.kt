package com.example.inv_gastosmvi_25nov.data.repository

import com.example.inv_gastosmvi_25nov.data.local.dao.IncomeDao
import com.example.inv_gastosmvi_25nov.data.local.entity.IncomeEntity
import kotlinx.coroutines.flow.Flow

class IncomeRepository(
    private val dao: IncomeDao
) {

    fun getAllIncomes(): Flow<List<IncomeEntity>> =
        dao.getAll()

    suspend fun insertIncome(income: IncomeEntity) =
        dao.insert(income)

    suspend fun updateIncome(income: IncomeEntity) =
        dao.update(income)

    suspend fun deleteIncome(income: IncomeEntity) =
        dao.delete(income)
}

