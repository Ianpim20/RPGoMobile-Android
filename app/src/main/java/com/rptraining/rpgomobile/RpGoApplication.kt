package com.rptraining.rpgomobile

import android.app.Application
import com.rptraining.rpgomobile.di.AppContainer
import com.rptraining.rpgomobile.di.DefaultAppContainer

class RpGoApplication : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()

        container = DefaultAppContainer(this)
    }
}