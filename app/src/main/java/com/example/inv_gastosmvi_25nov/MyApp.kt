package com.example.inv_gastosmvi_25nov

import android.app.Application
import com.example.inv_gastosmvi_25nov.data.AppContainer

class MyApp : Application() {

    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
