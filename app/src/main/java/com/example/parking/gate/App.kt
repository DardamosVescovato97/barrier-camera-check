package com.example.parking.gate

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("barrier-camera-check", "engine ready=$ok ($message)") }
    }
}
