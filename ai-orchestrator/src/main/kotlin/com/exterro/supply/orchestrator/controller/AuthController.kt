package com.exterro.supply.orchestrator.controller

import com.exterro.supply.orchestrator.security.JwtUtil
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.web.bind.annotation.*
import org.springframework.web.client.RestClient
import org.springframework.web.client.HttpClientErrorException

@RestController
@RequestMapping("/api")
class AuthController(private val jwtUtil: JwtUtil, private val passwordEncoder: PasswordEncoder) {

    private val restClient = RestClient.create("http://localhost:8080")

    @PostMapping("/login")
    fun login(@RequestParam username: String, @RequestParam password: String): ResponseEntity<*> {
        return try {
            val dbUser = restClient.get()
                .uri("/internal/users/$username")
                .retrieve()
                .body(UserDto::class.java)

            if (dbUser != null && passwordEncoder.matches(password, dbUser.password)) {
                val token = jwtUtil.generateToken(dbUser.username, dbUser.role)
                ResponseEntity.ok(mapOf("token" to token, "role" to dbUser.role))
            } else {
                ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(mapOf("error" to "Invalid credentials"))
            }
        } catch (e: HttpClientErrorException.NotFound) {
            ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(mapOf("error" to "User not found"))
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(mapOf("error" to "Auth Server Down"))
        }
    }
}

data class UserDto(val username: String, val password: String, val role: String)