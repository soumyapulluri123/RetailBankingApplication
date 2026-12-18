package com.example.retailbankingapplication.data

import com.example.retailbankingapplication.data.dto.UserDto
import retrofit2.http.GET

interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<UserDto>
}