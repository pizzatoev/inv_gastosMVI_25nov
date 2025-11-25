package com.example.inv_gastosmvi_25nov.data

import android.content.Context
import com.example.inv_gastosmvi_25nov.data.local.database.AppDatabase
import com.example.inv_gastosmvi_25nov.data.repository.CategoryRepository
import com.example.inv_gastosmvi_25nov.data.repository.ExpenseRepository

class AppContainer(context: Context) {

    private val db = AppDatabase.getDatabase(context)

    val categoryRepository = CategoryRepository(db.categoryDao())
    val expenseRepository = ExpenseRepository(db.expenseDao())
}
