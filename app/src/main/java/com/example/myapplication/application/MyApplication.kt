package com.example.myapplication.application

import com.google.android.libraries.places.api.Places

class MyApplication: android.app.Application() {

    override fun onCreate() {
        super.onCreate()
        Places.initialize(this, BuildConfig.PLACES_API_KEY)
    }
}