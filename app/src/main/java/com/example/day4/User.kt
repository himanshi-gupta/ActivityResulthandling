package com.example.day4

import java.io.Serializable

data class User(
    val name: String,
    val email: String,
    val contact: String,
    val password: String
) : Serializable

