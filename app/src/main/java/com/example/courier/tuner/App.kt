package com.example.courier.tuner

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("courier-outdoor-tuning", "engine ready=$ok ($message)") }
    }
}
