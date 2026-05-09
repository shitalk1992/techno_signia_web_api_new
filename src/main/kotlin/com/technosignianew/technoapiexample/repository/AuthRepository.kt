package com.technosignianew.technoapiexample.repository

import com.technosignianew.technoapiexample.model.User
import org.springframework.data.mongodb.repository.MongoRepository

interface AuthRepository : MongoRepository<User, String> {

    fun findByEmail(email: String): User?
}