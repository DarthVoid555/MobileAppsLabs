package com.example.myapplication1

import android.app.Application
import com.example.myapplication1.di.AppContainer

class MyApplication : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer()
    }
}