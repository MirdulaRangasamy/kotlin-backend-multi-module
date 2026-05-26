package com.exterro.supply.server.repository

import com.exterro.supply.server.entity.ShipmentEntity
import org.springframework.data.jpa.repository.JpaRepository

interface ShipmentRepository : JpaRepository<ShipmentEntity, String>