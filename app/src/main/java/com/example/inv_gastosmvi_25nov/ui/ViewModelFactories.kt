package com.example.inv_gastosmvi_25nov.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.inv_gastosmvi_25nov.MyApp

class AppViewModelFactory(
    private val app: MyApp,
    private val creator: (MyApp) -> ViewModel
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return creator(app) as T
    }
}
