package com.example.retailbankingapplication.domain.model

import androidx.compose.runtime.Immutable

@Immutable
data class Account(val id: Int, val name: String, val maskedNumber : String, val balance: Double)
