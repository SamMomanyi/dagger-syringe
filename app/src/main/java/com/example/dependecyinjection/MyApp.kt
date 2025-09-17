package com.example.dependecyinjection

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

//we add HiltAndroidApp , then register it in our manifest, this is an Application context class created each time the app is run
@HiltAndroidApp
class MyApp : Application() {

}