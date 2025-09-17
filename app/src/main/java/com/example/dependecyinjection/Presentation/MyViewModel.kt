package com.example.dependecyinjection.Presentation

import androidx.lifecycle.ViewModel
import com.example.dependecyinjection.domain.repository.MyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
//we say "hey dagger inject all these dependecies we have into our contructor and check into your modules whether you have them
//dagger hilt check and sees it only has The MyApi instance so we need to create a MyRepository one
//class MyViewModel @Inject constructor(
//    private val repository: MyRepository
//): ViewModel() {
//}

//we can also use lazyInjection which is reducing creation of the object time
//with lazy injection occurs or is created when we need to use it unlike when the app is run
class MyViewModel @Inject constructor(
    private val repository:  Lazy<MyRepository>) :ViewModel(){
        init{
            repository.get()
        }
    }
