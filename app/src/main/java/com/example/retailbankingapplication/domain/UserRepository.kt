package com.example.retailbankingapplication.domain

import com.example.retailbankingapplication.domain.model.User

interface UserRepository {

    suspend fun getUsers(): Result<List<User>>

}