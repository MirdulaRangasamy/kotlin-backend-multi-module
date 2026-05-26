package com.exterro.supply.server.repository

import com.exterro.supply.server.entity.AppUser
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional

interface AppUserRepository : JpaRepository<AppUser, Long> {
    fun findByUsername(username: String): Optional<AppUser>
}