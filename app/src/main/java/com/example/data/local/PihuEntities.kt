package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class CartItemEntity(
    @PrimaryKey val productId: String,
    val quantity: Int,
    val addedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "wishlist_items")
data class WishlistItemEntity(
    @PrimaryKey val productId: String,
    val addedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "pilot_orders")
data class PilotOrderEntity(
    @PrimaryKey val orderNumber: String,
    val itemsSummary: String,
    val totalAmountInr: Int,
    val totalDidiPayoutInr: Int,
    val deliveryCity: String,
    val deliveryPincode: String,
    val paymentMethod: String,
    val status: String,
    val createdAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "application_submissions")
data class ApplicationSubmissionEntity(
    @PrimaryKey val referenceNo: String,
    val formType: String,
    val applicantName: String,
    val mobile: String,
    val villageOrBlock: String,
    val status: String = "PENDING_VERIFICATION",
    val createdAt: Long = System.currentTimeMillis(),
)
