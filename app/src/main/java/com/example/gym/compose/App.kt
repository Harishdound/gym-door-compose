package com.example.gym.compose

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("gym-door-compose", "engine ready=$ok ($message)") }
    }
}
