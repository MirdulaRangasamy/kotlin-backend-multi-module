package com.exterro.supply.server.tools

import com.exterro.supply.domain.ShipmentStatus
import com.exterro.supply.server.entity.ShipmentEntity
import com.exterro.supply.server.repository.ShipmentRepository
import org.springframework.ai.mcp.annotation.McpTool
import org.springframework.ai.mcp.annotation.McpToolParam
import org.springframework.stereotype.Service
import java.util.*
import kotlin.jvm.optionals.getOrNull

@Service
class ShipmentToolService(private val repo: ShipmentRepository) {

    // 1. CREATE
    @McpTool(description = "Creates a new shipment. Returns the new Shipment tracking ID.")
    fun createShipment(
        @McpToolParam(description = "The current location", required = true) currentLocation: String,
        @McpToolParam(description = "The destination city", required = true) destination: String,
        @McpToolParam(description = "Special notes or handling instructions", required = true) notes: String
    ): String {
        val newId = "SC-" + UUID.randomUUID().toString().substring(0, 6).uppercase()

        val newShipment = ShipmentEntity(
            trackingId = newId,
            currentLocation = currentLocation,
            destination = destination,
            status = ShipmentStatus.PENDING,
            estimatedDelivery = "TBD",
            notes = notes
        )

        repo.save(newShipment)
        return "Successfully created shipment! Tracking ID is: $newId"
    }

    // 2. READ
    @McpTool(description = "Retrieves the current status and location of an existing shipment.")
    fun getShipmentDetails(
        @McpToolParam(description = "The tracking ID", required = true) trackingId: String
    ): String {
        val shipment = repo.findById(trackingId).getOrNull()
            ?: return "Error: Shipment $trackingId not found in the database."

        return "Shipment ${shipment.trackingId} is currently at ${shipment.currentLocation}, " +
                "heading to ${shipment.destination}. Status: ${shipment.status}"
    }

    // 3. UPDATE
    @McpTool(description = "Updates the status or destination of an existing shipment.")
    fun updateShipment(
        @McpToolParam(description = "The tracking ID", required = true) trackingId: String,
        @McpToolParam(description = "The new status (e.g., DELAYED, REROUTED)", required = true) newStatus: String,
        @McpToolParam(description = "The new destination city", required = true) newDestination: String
    ): String {
        val shipment = repo.findById(trackingId).getOrNull()
            ?: return "Error: Cannot update. Shipment $trackingId not found."

        try {
            shipment.status = ShipmentStatus.valueOf(newStatus.uppercase())
        } catch (e: IllegalArgumentException) {
            val validStatuses = ShipmentStatus.entries.joinToString(", ")
            return "Error: Invalid status. Valid statuses are: $validStatuses"
        }

        shipment.destination = newDestination
        repo.save(shipment)

        return "Shipment $trackingId updated successfully. New status: ${shipment.status}, Rerouted to: ${shipment.destination}"
    }

    // 4. DELETE
    @McpTool(description = "Cancels or deletes a shipment from the system.")
    fun cancelShipment(
        @McpToolParam(description = "The tracking ID to delete", required = true) trackingId: String,
        @McpToolParam(description = "The reason for cancellation", required = true) reason: String
    ): String {
        if (!repo.existsById(trackingId)) {
            return "Error: Cannot cancel. Shipment $trackingId not found."
        }

        repo.deleteById(trackingId)
        return "Shipment $trackingId has been successfully deleted. Reason: $reason"
    }
}