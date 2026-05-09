package com.technosignianew.technoapiexample.controller

import com.technosignianew.technoapiexample.model.User
import com.technosignianew.technoapiexample.repository.AuthRepository
import com.technosignianew.technoapiexample.request.RegisterRequest
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val authRepository: AuthRepository
) {

    @PostMapping("/register")
    fun registerUser(
        @RequestBody request: RegisterRequest
    ): ResponseEntity<Any> {

        // Check email already exists
        val existingUser = authRepository.findByEmail(request.email)

        if (existingUser != null) {
            return ResponseEntity.badRequest()
                .body("Email already registered")
        }

        // Save user
        val user = User(
            userRole = request.userRole,
            email = request.email,
        )

        authRepository.save(user)

        return ResponseEntity.ok("User Registered Successfully")
    }
}