package com.example.mvvmapi.data.repository

import com.example.mvvmapi.data.model.User
import kotlinx.coroutines.delay
class UserRepository {

    suspend fun login(email: String, password: String): User? {

        delay(1500)

        return if (email == "test@gmail.com" && password == "123456") {
            User(
                id = 1,
                name = "Lakshmi",
                email = email,
                token = "FakeToken_123ABC",
                )

        } else {
            null
        }
    }
}