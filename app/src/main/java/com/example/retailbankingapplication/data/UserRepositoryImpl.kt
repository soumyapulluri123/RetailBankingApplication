package com.example.retailbankingapplication.data

import com.example.retailbankingapplication.data.dto.toDomain
import com.example.retailbankingapplication.data.dto.toDomainList
import com.example.retailbankingapplication.domain.UserRepository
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

}