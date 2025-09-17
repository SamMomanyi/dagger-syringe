package com.example.dependecyinjection

import android.content.Intent
import android.os.IBinder
import com.example.dependecyinjection.domain.repository.MyRepository
import dagger.hilt.android.AndroidEntryPoint
import java.security.Provider
import java.security.Provider.Service
import javax.inject.Inject

//@AndroidEntryPoint
////e.g if you had a service and wanted to inject a dependecy you would use @Inject constructor but we can't since we can't pass a constructor  to a service
////we can use field injection instead
//
//@Inject
//lateinit var repository: MyRepository
////the value will be passed to the variable then we can then use it
//class MyService : Service() {
//
//    override fun onCreate(){
//        super.onCreate()
//        repository.doNetworkCalll()
//    }
//    override fun onBind(p0: Intent?): IBinder?{
//        return null
//    }
//}