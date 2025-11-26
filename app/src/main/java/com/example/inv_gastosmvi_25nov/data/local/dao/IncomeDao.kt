package com.example.inv_gastosmvi_25nov.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.inv_gastosmvi_25nov.data.local.entity.IncomeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface IncomeDao {

    @Query("SELECT * FROM incomes ORDER BY dateMillis DESC")
    fun getAll(): Flow<List<IncomeEntity>>

    @Insert
    suspend fun insert(income: IncomeEntity)

    @Update
    suspend fun update(income: IncomeEntity)

    @Delete
    suspend fun delete(income: IncomeEntity)
}

