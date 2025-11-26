package com.example.inv_gastosmvi_25nov.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.inv_gastosmvi_25nov.data.local.dao.CategoryDao
import com.example.inv_gastosmvi_25nov.data.local.dao.ExpenseDao
import com.example.inv_gastosmvi_25nov.data.local.dao.IncomeDao
import com.example.inv_gastosmvi_25nov.data.local.entity.CategoryEntity
import com.example.inv_gastosmvi_25nov.data.local.entity.ExpenseEntity
import com.example.inv_gastosmvi_25nov.data.local.entity.IncomeEntity

@Database(
    entities = [ExpenseEntity::class, CategoryEntity::class, IncomeEntity::class],
    version = 2
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun expenseDao(): ExpenseDao
    abstract fun categoryDao(): CategoryDao
    abstract fun incomeDao(): IncomeDao

    companion object {

        @Volatile private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "gastos_db"
                )
                .fallbackToDestructiveMigration() // Permite recrear la BD si cambia la versión
                .build().also { INSTANCE = it }
            }
    }
}
