package com.example.inv_gastosmvi_25nov.feature_incomes.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inv_gastosmvi_25nov.MyApp
import com.example.inv_gastosmvi_25nov.feature_incomes.intent.IncomeIntent
import com.example.inv_gastosmvi_25nov.feature_incomes.state.IncomeState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class IncomeViewModel(app: MyApp) : ViewModel() {

    private val incomeRepo = app.container.incomeRepository

    private val _state = MutableStateFlow(IncomeState())
    val state: StateFlow<IncomeState> = _state

    fun handleIntent(intent: IncomeIntent) {
        when (intent) {
            is IncomeIntent.LoadData -> loadData()
        }
    }

    private fun loadData() {
        _state.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            incomeRepo.getAllIncomes().collect { incomes ->
                _state.update {
                    it.copy(
                        incomes = incomes,
                        total = incomes.sumOf { it.amount },
                        isLoading = false
                    )
                }
            }
        }
    }
}

