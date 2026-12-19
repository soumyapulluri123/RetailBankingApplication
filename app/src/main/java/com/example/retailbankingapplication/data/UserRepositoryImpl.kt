package com.example.retailbankingapplication.data

import com.example.retailbankingapplication.data.dto.toDomainList
import com.example.retailbankingapplication.data.dto.toMaskedNumber
import com.example.retailbankingapplication.domain.UserRepository
import com.example.retailbankingapplication.domain.model.Account
import com.example.retailbankingapplication.domain.model.User
import kotlinx.coroutines.CancellationException
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : UserRepository {

    override suspend fun getUsers(): Result<List<User>> = try {
        val users = apiService.getUsers().toDomainList()
        Result.success(users)
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }

    override suspend fun getAccounts(): List<Account> {
        return listOf(
            Account(
                id = 1,
                name = "Savings",
                maskedNumber = "123456789".toMaskedNumber(),
                balance = 1000.0
            ),
            Account(
                id = 2,
                name = "Current",
                maskedNumber = "123456789".toMaskedNumber(),
                balance = 2000.0
            ),
            Account(
                id = 3,
                name = "Credit",
                maskedNumber = "123456789".toMaskedNumber(),
                balance = 3000.0
            )
        )
    }

}