package com.example.retailbankingapplication.data.dto

import com.example.retailbankingapplication.domain.model.User
import com.google.gson.annotations.SerializedName

data class UserDto(
    @SerializedName("id") var id: Int? = null,
    @SerializedName("name") var name: String? = null,
    @SerializedName("username") var username: String? = null,
    @SerializedName("email") var email: String? = null,
    @SerializedName("address") var address: Address? = Address(),
    @SerializedName("phone") var phone: String? = null,
    @SerializedName("website") var website: String? = null,
    @SerializedName("company") var company: Company? = Company()
)

data class Address(
    @SerializedName("street") var street: String? = null,
    @SerializedName("suite") var suite: String? = null,
    @SerializedName("city") var city: String? = null,
    @SerializedName("zipcode") var zipcode: String? = null,
    @SerializedName("geo") var geo: Geo? = Geo()

)

data class Company(
    @SerializedName("name") var name: String? = null,
    @SerializedName("catchPhrase") var catchPhrase: String? = null,
    @SerializedName("bs") var bs: String? = null

)

data class Geo(
    @SerializedName("lat") var lat: String? = null,
    @SerializedName("lng") var lng: String? = null

)

fun String.toMaskedNumber(): String = "•••• " + takeLast(4)

fun UserDto.toDomain(): User =
    User(id = id, name = name, username = username, email = email, phone = phone, website = website)

fun List<UserDto>.toDomainList(): List<User> = map { it.toDomain() }