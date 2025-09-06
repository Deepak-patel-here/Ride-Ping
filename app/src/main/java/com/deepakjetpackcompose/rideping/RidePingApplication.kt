package com.deepakjetpackcompose.rideping

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class RidePingApplication: Application() {

    override fun onCreate() {
        super.onCreate()
    }


}