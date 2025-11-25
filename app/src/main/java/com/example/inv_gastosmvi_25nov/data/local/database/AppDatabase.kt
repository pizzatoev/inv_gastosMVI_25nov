package com.example.inv_gastosmvi_25nov.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.inv_gastosmvi_25nov.data.local.dao.CategoryDao
import com.example.inv_gastosmvi_25nov.data.local.dao.ExpenseDao

@Database(
    entities = [ExpenseEntity::class, CategoryEntity::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun expenseDao(): ExpenseDao
    abstract fun categoryDao(): CategoryDao

    companion object {

        @Volatile private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "gastos_db"
                ).build().also { INSTANCE = it }
            }
    }
}
