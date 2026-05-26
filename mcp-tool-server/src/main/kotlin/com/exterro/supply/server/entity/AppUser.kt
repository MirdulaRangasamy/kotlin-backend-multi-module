package com.exterro.supply.server.entity

import jakarta.persistence.*

@Entity
@Table(name = "app_users")
class AppUser(
    @Column(unique = true, nullable = false)
    var username: String = "",

    @Column(nullable = false)
    var password: String = "",

    @Column(nullable = false)
    var role: String = ""
) {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null
}