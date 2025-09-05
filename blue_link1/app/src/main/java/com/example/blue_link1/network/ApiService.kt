package com.example.blue_link1.network

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("/register")
    fun registerUser(@Body userData: UserData): Call<Void>

    @POST("/login")
    fun loginUser(@Body userData: UserData): Call<Void>

}
