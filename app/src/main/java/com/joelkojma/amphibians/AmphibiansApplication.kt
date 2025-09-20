package com.joelkojma.amphibians

import android.app.Application
import com.joelkojma.amphibians.data.AppContainer
import com.joelkojma.amphibians.data.DefaultAppContainer

class AmphibiansApplication : Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }


}