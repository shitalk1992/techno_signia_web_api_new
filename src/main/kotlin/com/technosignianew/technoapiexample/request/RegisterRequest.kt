package com.technosignianew.technoapiexample.request

data class RegisterRequest(

    val userRole: String,

    val email: String,

    val password: String
)