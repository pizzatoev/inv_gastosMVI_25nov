package com.example.inv_gastosmvi_25nov.feature_income_form.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inv_gastosmvi_25nov.MyApp
import com.example.inv_gastosmvi_25nov.data.local.entity.IncomeEntity
import com.example.inv_gastosmvi_25nov.feature_income_form.intent.IncomeFormIntent
import com.example.inv_gastosmvi_25nov.feature_income_form.state.IncomeFormState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class IncomeFormViewModel(app: MyApp) : ViewModel() {

    private val incomeRepo = app.container.incomeRepository

    private val _state = MutableStateFlow(IncomeFormState())
    val state: StateFlow<IncomeFormState> = _state

    fun handleIntent(intent: IncomeFormIntent) {
        when (intent) {
            IncomeFormIntent.LoadData -> { /* No hay datos que cargar */ }
            is IncomeFormIntent.OnAmountChange -> _state.update { it.copy(amount = intent.value) }
            is IncomeFormIntent.OnDescriptionChange -> _state.update { it.copy(description = intent.value) }
            IncomeFormIntent.OnSaveClicked -> save()
        }
    }

    private fun save() {
        val amountDouble = _state.value.amount.toDoubleOrNull()

        if (amountDouble == null || amountDouble <= 0.0) {
            _state.update { it.copy(error = "Ingresa un monto válido mayor a 0") }
            return
        }

        viewModelScope.launch {
            _state.update { it.copy(isSaving = true, error = null) }

            val income = IncomeEntity(
                amount = amountDouble,
                description = _state.value.description,
                dateMillis = System.currentTimeMillis()
            )

            incomeRepo.insertIncome(income)

            _state.update { it.copy(isSaving = false, saved = true) }
        }
    }
}

