package com.example.retailbankingapplication.domain.usecase

import javax.inject.Inject

class LoginUseCase @Inject constructor() {
    suspend operator fun invoke(username: String, password: String): Result<String> {
        if (username.isEmpty() || password.isEmpty()) {
            return Result.failure(IllegalArgumentException("Username and password cannot be empty"))
        }
        return Result.success("Login successful")

    }
}

