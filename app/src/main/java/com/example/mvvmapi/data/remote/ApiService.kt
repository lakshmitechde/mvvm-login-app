package com.example.mvvmapi.data.remote
import com.example.mvvmapi.data.model.User
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {

    @POST("login")
    suspend fun login(
        @Query("email") email: String,
        @Query("password") password: String
    ): User     // response returned from API

}