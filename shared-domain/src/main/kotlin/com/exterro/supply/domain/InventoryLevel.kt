package com.exterro.supply.domain

data class InventoryLevel(
    val sku: String,
    val productName: String,
    val quantityOnHand: Int,
    val warehouseLocation: String
)