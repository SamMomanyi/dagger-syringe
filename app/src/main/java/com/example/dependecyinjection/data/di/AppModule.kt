package com.example.dependecyinjection.data.di

import android.app.Application
import com.example.dependecyinjection.data.remote.MyApi
import com.example.dependecyinjection.data.repository.MyRepositoryImplementation
import com.example.dependecyinjection.domain.repository.MyRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Named
import javax.inject.Singleton

//annotations from dagger
@Module
//the InstallIn component defines how the module containing the dependencies will live(decides the lifetime) e.g SingletonComponent -> lives as long as the singleton(app)
@InstallIn(SingletonComponent::class)
object AppModule {
    //we need to tell daggerhilt how to create such an API retrofit instance
    //we use provide functions
    //this is how we create a retrofit instance and return it
    //says "you provide APIs"
    //we never call provide functions the are called by daggerHilt behind the scenes
    @Provides
    //if we didn't have the singleton instance , say we had twoClasses requesting myApi, then the instance would be created twice
    //singleton says "hey we only need one(same) instance of this throughout the app
    @Singleton
    fun provideMyApi() : MyApi{
        return Retrofit.Builder()
            .baseUrl("https://test.com")
            .build()
            .create(MyApi::class.java)
    }

    //this is the my repository one
    //we have a better way of inject to an interface or abstract class

//    @Provides
//    @Singleton
//    //we also  need to tell dagger hilt how to create the app instance so we create an application context then pass the app instance
//    fun provideMyRepository(api : MyApi, app: Application,@Named("hello1") hello1 : String): MyRepository{
//        //we need a mYaPI INTANCE TO create an instance of MyImplementation
//        return MyRepositoryImplementation(api,app)
//    }



    //for dagger hilt to know which dependecy to inject into the function above we use Named
    @Provides
    @Singleton
    @Named("hello1")
    fun provideString1() = "hELLO 1"

    @Provides
    @Singleton
    @Named("hello2")
    fun provideString2() = "hELLO 2"
}