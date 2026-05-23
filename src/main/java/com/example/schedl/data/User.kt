package com.example.schedl.data

data class User(
    val username: String,
    val password: String,
    var fullName: String = "",
    var email: String = "",
    var birthday: String = ""
)