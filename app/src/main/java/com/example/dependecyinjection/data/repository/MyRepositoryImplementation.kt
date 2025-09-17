package com.example.dependecyinjection.data.repository

import android.app.Application
import android.util.Log
import com.example.dependecyinjection.R
import com.example.dependecyinjection.data.remote.MyApi
import com.example.dependecyinjection.domain.repository.MyRepository
import javax.inject.Inject

//here we want to make our API Call which comes from our API interface
//we need to pass the my API Interface into this class using the constructor
class MyRepositoryImplementation @Inject constructor(
    private val api: MyApi,
    private val appContext: Application
): MyRepository {

    init{
        //this is what we would need the appContext for
        val appName = appContext.getString(R.string.app_name)
        //confirmation statements
        println("Hello form the repository. The app name is $appName")
        Log.d("runner","Hello from the repository . The app name is $appName")
    }
    override suspend fun doNetworkCalll() {
        TODO("Not yet implemented")
    }

}