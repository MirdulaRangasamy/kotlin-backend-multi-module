package com.exterro.supply.server.entity

import com.exterro.supply.domain.ShipmentStatus
import jakarta.persistence.*

@Entity
@Table(name = "shipments")
class ShipmentEntity(
    @Id
    @Column(name = "tracking_id", length = 50)
    var trackingId: String = "",

    @Column(name = "current_location")
    var currentLocation: String = "",

    @Column(name = "destination")
    var destination: String = "",

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20)
    var status: ShipmentStatus = ShipmentStatus.IN_TRANSIT,

    @Column(name = "estimated_delivery")
    var estimatedDelivery: String = "",

    @Column(name = "notes", length = 500)
    var notes: String = ""
)