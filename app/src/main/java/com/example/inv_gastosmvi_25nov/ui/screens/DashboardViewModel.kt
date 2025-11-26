package com.example.inv_gastosmvi_25nov.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inv_gastosmvi_25nov.MyApp
import com.example.inv_gastosmvi_25nov.data.local.entity.CategoryEntity
import com.example.inv_gastosmvi_25nov.data.local.entity.ExpenseEntity
import com.example.inv_gastosmvi_25nov.data.local.entity.IncomeEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Calendar

data class CategoryExpenseData(
    val category: CategoryEntity,
    val amount: Double,
    val percentage: Float
)

data class DashboardState(
    val isLoading: Boolean = false,
    val expenses: List<ExpenseEntity> = emptyList(),
    val incomes: List<IncomeEntity> = emptyList(),
    val categories: List<CategoryEntity> = emptyList(),
    val categoryExpenses: List<CategoryExpenseData> = emptyList(),
    val total: Double = 0.0,
    val totalIncomes: Double = 0.0,
    val barChartData: List<com.example.inv_gastosmvi_25nov.ui.components.BarChartData> = emptyList()
)

class DashboardViewModel(app: MyApp) : ViewModel() {

    private val expenseRepo = app.container.expenseRepository
    private val incomeRepo = app.container.incomeRepository
    private val categoryRepo = app.container.categoryRepository

    private val _state = MutableStateFlow(DashboardState())
    val state: StateFlow<DashboardState> = _state

    init {
        loadData()
    }

    private fun loadData() {
        _state.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            // Cargar categorías
            categoryRepo.getCategories().collect { categories ->
                _state.update { it.copy(categories = categories) }
                calculateCategoryExpenses()
                calculateBarChartData()
            }
        }

        viewModelScope.launch {
            // Cargar gastos
            expenseRepo.getAllExpenses().collect { expenses ->
                _state.update { 
                    it.copy(
                        expenses = expenses,
                        total = expenses.sumOf { it.amount },
                        isLoading = false
                    )
                }
                calculateCategoryExpenses()
                calculateBarChartData()
            }
        }

        viewModelScope.launch {
            // Cargar ingresos
            incomeRepo.getAllIncomes().collect { incomes ->
                _state.update {
                    it.copy(
                        incomes = incomes,
                        totalIncomes = incomes.sumOf { it.amount }
                    )
                }
                calculateBarChartData()
            }
        }
    }

    private fun calculateCategoryExpenses() {
        val expenses = _state.value.expenses
        val categories = _state.value.categories
        val total = _state.value.total

        if (expenses.isEmpty() || categories.isEmpty() || total == 0.0) {
            _state.update { it.copy(categoryExpenses = emptyList()) }
            return
        }

        val categoryMap = categories.associateBy { it.id }
        val categoryAmounts = expenses.groupBy { it.categoryId }
            .mapValues { (_, expenseList) -> expenseList.sumOf { it.amount } }

        val categoryExpenses = categoryAmounts.mapNotNull { (categoryId, amount) ->
            categoryMap[categoryId]?.let { category ->
                CategoryExpenseData(
                    category = category,
                    amount = amount,
                    percentage = ((amount / total) * 100).toFloat()
                )
            }
        }.sortedByDescending { it.amount }

        _state.update { it.copy(categoryExpenses = categoryExpenses) }
    }

    private fun calculateBarChartData() {
        val expenses = _state.value.expenses
        val incomes = _state.value.incomes

        // Agrupar por día del mes actual
        val calendar = Calendar.getInstance()
        val currentMonth = calendar.get(Calendar.MONTH)
        val currentYear = calendar.get(Calendar.YEAR)
        
        // Obtener el primer y último día del mes actual
        calendar.set(Calendar.YEAR, currentYear)
        calendar.set(Calendar.MONTH, currentMonth)
        calendar.set(Calendar.DAY_OF_MONTH, 1)
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        
        val monthStart = calendar.timeInMillis
        calendar.add(Calendar.MONTH, 1)
        val monthEnd = calendar.timeInMillis
        
        // Obtener el número de días en el mes actual
        calendar.add(Calendar.MONTH, -1)
        val daysInMonth = calendar.getActualMaximum(Calendar.DAY_OF_MONTH)
        
        val daysData = mutableListOf<com.example.inv_gastosmvi_25nov.ui.components.BarChartData>()

        // Agrupar por semana del mes (4 semanas)
        val weeksInMonth = 4
        val daysPerWeek = daysInMonth / weeksInMonth
        
        for (week in 0 until weeksInMonth) {
            val weekStartDay = (week * daysPerWeek) + 1
            val weekEndDay = if (week == weeksInMonth - 1) daysInMonth else (week + 1) * daysPerWeek
            
            val weekStartCalendar = Calendar.getInstance().apply {
                set(Calendar.YEAR, currentYear)
                set(Calendar.MONTH, currentMonth)
                set(Calendar.DAY_OF_MONTH, weekStartDay)
                set(Calendar.HOUR_OF_DAY, 0)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }
            
            val weekEndCalendar = Calendar.getInstance().apply {
                set(Calendar.YEAR, currentYear)
                set(Calendar.MONTH, currentMonth)
                set(Calendar.DAY_OF_MONTH, weekEndDay)
                set(Calendar.HOUR_OF_DAY, 23)
                set(Calendar.MINUTE, 59)
                set(Calendar.SECOND, 59)
                set(Calendar.MILLISECOND, 999)
            }
            
            val weekStart = weekStartCalendar.timeInMillis
            val weekEnd = weekEndCalendar.timeInMillis + 1 // Incluir el último día completo

            val weekExpenses = expenses
                .filter { it.dateMillis >= weekStart && it.dateMillis < weekEnd }
                .sumOf { it.amount }

            val weekIncomes = incomes
                .filter { it.dateMillis >= weekStart && it.dateMillis < weekEnd }
                .sumOf { it.amount }

            daysData.add(
                com.example.inv_gastosmvi_25nov.ui.components.BarChartData(
                    label = "Sem ${week + 1}",
                    expenses = weekExpenses,
                    incomes = weekIncomes
                )
            )
        }

        _state.update { it.copy(barChartData = daysData) }
    }
}

