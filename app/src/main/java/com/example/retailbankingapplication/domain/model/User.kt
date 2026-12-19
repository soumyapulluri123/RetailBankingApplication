package com.example.retailbankingapplication.domain.model

import androidx.compose.runtime.Immutable


@Immutable
data class User(
    var id: Int? = null,
    var name: String? = null,
    var username: String? = null,
    var email: String? = null,
    var phone: String? = null,
    var website: String? = null,
)