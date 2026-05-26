package com.exterro.supply.server.controller

import com.exterro.supply.server.entity.AppUser
import com.exterro.supply.server.repository.AppUserRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import kotlin.jvm.optionals.getOrNull

@RestController
@RequestMapping("/internal/users")
class InternalUserController(private val userRepository: AppUserRepository) {

    @GetMapping("/{username}")
    fun getUserByUsername(@PathVariable username: String): ResponseEntity<AppUser> {
        // .getOrNull() is a Kotlin extension that converts Java's Optional to a nullable type
        val user = userRepository.findByUsername(username).getOrNull()

        return if (user != null) {
            ResponseEntity.ok(user)
        } else {
            ResponseEntity.notFound().build()
        }
    }
}