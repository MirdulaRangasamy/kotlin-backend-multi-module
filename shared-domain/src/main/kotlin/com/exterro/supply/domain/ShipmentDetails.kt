package com.exterro.supply.domain

/**
 * Kotlin data class representing the state of a shipment.
 * Replaces the Java record.
 */
data class ShipmentDetails(
    val trackingId: String,
    val currentLocation: String,
    val destination: String,
    val status: ShipmentStatus,
    val estimatedDelivery: String,
    val notes: String
)