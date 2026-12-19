package com.example.retailbankingapplication.domain.usecase

import com.example.retailbankingapplication.domain.UserRepository
import com.example.retailbankingapplication.domain.model.Account
import javax.inject.Inject

class GetAccountsUseCase @Inject constructor(private val userRepository: UserRepository) {
    suspend operator fun invoke(): List<Account> {
        return userRepository.getAccounts()
    }
}