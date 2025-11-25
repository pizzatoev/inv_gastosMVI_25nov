package com.example.inv_gastosmvi_25nov.feature_categories.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inv_gastosmvi_25nov.MyApp
import com.example.inv_gastosmvi_25nov.data.local.entity.CategoryEntity
import com.example.inv_gastosmvi_25nov.feature_categories.intent.CategoryIntent
import com.example.inv_gastosmvi_25nov.feature_categories.state.CategoryState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CategoryViewModel(app: MyApp) : ViewModel() {

    private val repo = app.container.categoryRepository

    private val _state = MutableStateFlow(CategoryState())
    val state: StateFlow<CategoryState> = _state

    fun handleIntent(intent: CategoryIntent) {
        when (intent) {
            is CategoryIntent.LoadData -> loadData()
            is CategoryIntent.AddCategory -> addCategory(intent.name, intent.colorHex)
            is CategoryIntent.DeleteCategory -> deleteCategory(intent.category)
        }
    }

    private fun loadData() {
        viewModelScope.launch {
            repo.getCategories().collect { categories ->
                _state.update { it.copy(categories = categories) }
            }
        }
    }

    private fun addCategory(name: String, color: String) {
        viewModelScope.launch {
            repo.insertCategory(CategoryEntity(name = name, colorHex = color))
            _state.update { it.copy(showAddDialog = false) }
        }
    }

    private fun deleteCategory(category: CategoryEntity) {
        viewModelScope.launch {
            repo.deleteCategory(category)
        }
    }
}
