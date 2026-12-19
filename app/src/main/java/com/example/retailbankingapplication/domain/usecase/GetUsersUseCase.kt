package com.example.retailbankingapplication.domain.usecase

import com.example.retailbankingapplication.domain.UserRepository
import com.example.retailbankingapplication.domain.model.User
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(private val userRepository: UserRepository) {
    suspend operator fun invoke(): Result<List<User>> {
        return userRepository.getUsers()
    }
}
