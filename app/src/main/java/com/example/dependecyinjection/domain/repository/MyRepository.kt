package com.example.dependecyinjection.domain.repository

interface MyRepository {
    suspend fun doNetworkCalll()
}