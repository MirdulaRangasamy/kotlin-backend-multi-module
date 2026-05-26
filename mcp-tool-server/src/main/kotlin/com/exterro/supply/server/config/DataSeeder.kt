package com.exterro.supply.server.config

import com.exterro.supply.domain.ShipmentStatus
import com.exterro.supply.server.entity.AppUser
import com.exterro.supply.server.entity.ShipmentEntity
import com.exterro.supply.server.repository.AppUserRepository
import com.exterro.supply.server.repository.ShipmentRepository
import org.springframework.boot.CommandLineRunner
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.stereotype.Component

@Component
class DataSeeder(
    private val userRepository: AppUserRepository,
    private val shipmentRepository: ShipmentRepository
) : CommandLineRunner {

    override fun run(vararg args: String) {
        val encoder = BCryptPasswordEncoder()

        if (userRepository.count() == 0L) {
            println("Seeding users...")
            // We use !! to tell Kotlin we know the encoded string isn't null
            userRepository.saveAll(listOf(
                AppUser("alice", encoder.encode("pass")!!, "ROLE_MANAGER"),
                AppUser("bob", encoder.encode("pass")!!, "ROLE_OPERATOR"),
                AppUser("charlie", encoder.encode("pass")!!, "ROLE_OPERATOR"),
                AppUser("diana", encoder.encode("pass")!!, "ROLE_MANAGER")
            ))
        }

        if (shipmentRepository.count() == 0L) {
            println("Seeding shipments...")
            shipmentRepository.saveAll(listOf(
                ShipmentEntity().apply {
                    trackingId = "SC-100"
                    currentLocation = "Chicago"
                    destination = "New York"
                    status = ShipmentStatus.IN_TRANSIT
                    estimatedDelivery = "2026-05-06"
                    notes = "On schedule"
                },
                ShipmentEntity().apply {
                    trackingId = "SC-998"
                    currentLocation = "Denver"
                    destination = "Seattle"
                    status = ShipmentStatus.DELAYED
                    estimatedDelivery = "Unknown"
                    notes = "Severe weather in Rockies"
                }
            ))
        }
        println("Database seeding complete!")
    }
}