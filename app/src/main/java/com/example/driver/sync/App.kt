package com.example.driver.sync

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("driver-offline-queue", "engine ready=$ok ($message)") }
    }
}
