package com.example.data

import com.example.data.local.ApplicationSubmissionEntity
import com.example.data.local.CartItemEntity
import com.example.data.local.PihuDao
import com.example.data.local.PilotOrderEntity
import com.example.data.local.WishlistItemEntity
import com.example.data.preferences.UserPreferencesRepository
import com.example.model.AppLanguage
import com.example.model.ArtisanProduct
import com.example.model.DeliveryLocation
import com.example.model.ParticipationType
import com.example.model.RuralPillar
import kotlinx.coroutines.flow.Flow
import kotlin.random.Random

class PihuRepository(
    private val dao: PihuDao,
    private val prefs: UserPreferencesRepository,
) {
    val products: List<ArtisanProduct> = PihuCatalogData.products
    val ruralPillars: List<RuralPillar> = PihuCatalogData.ruralPillars
    val deliveryLocations: List<DeliveryLocation> = PihuCatalogData.deliveryLocations

    val language: Flow<AppLanguage> = prefs.languageFlow
    val deliveryLocationId: Flow<String> = prefs.deliveryLocationIdFlow
    val cartItems: Flow<List<CartItemEntity>> = dao.observeCartItems()
    val wishlistIds: Flow<List<String>> = dao.observeWishlistIds()
    val orders: Flow<List<PilotOrderEntity>> = dao.observeOrders()
    val applications: Flow<List<ApplicationSubmissionEntity>> = dao.observeApplications()

    fun getProductById(id: String): ArtisanProduct? = products.find { it.id == id }

    suspend fun setLanguage(language: AppLanguage) = prefs.setLanguage(language)

    suspend fun setDeliveryLocation(locationId: String) = prefs.setDeliveryLocation(locationId)

    suspend fun addToCart(productId: String) {
        val current = dao.getCartItem(productId)
        val nextQty = (current?.quantity ?: 0) + 1
        dao.upsertCartItem(CartItemEntity(productId = productId, quantity = nextQty))
    }

    suspend fun updateCartQuantity(productId: String, quantity: Int) {
        if (quantity <= 0) {
            dao.removeCartItem(productId)
        } else {
            dao.upsertCartItem(CartItemEntity(productId = productId, quantity = quantity))
        }
    }

    suspend fun toggleWishlist(productId: String): Boolean {
        return if (dao.isWishlisted(productId)) {
            dao.removeFromWishlist(productId)
            false
        } else {
            dao.addToWishlist(WishlistItemEntity(productId = productId))
            true
        }
    }

    suspend fun placeOrder(
        itemsWithQty: List<Pair<ArtisanProduct, Int>>,
        location: DeliveryLocation,
        paymentMethod: String,
    ): String {
        val totalAmount = itemsWithQty.sumOf { (product, qty) -> product.priceInr * qty }
        val totalDidiPayout = itemsWithQty.sumOf { (product, qty) -> product.directDidiPayoutInr * qty }
        val summary = itemsWithQty.joinToString(", ") { (product, qty) -> "${product.name.en} x$qty" }
        val suffix = Random.nextInt(1000, 9999)
        val orderNumber = "PIHU-ORD-2026-$suffix"

        dao.insertOrder(
            PilotOrderEntity(
                orderNumber = orderNumber,
                itemsSummary = summary,
                totalAmountInr = totalAmount,
                totalDidiPayoutInr = totalDidiPayout,
                deliveryCity = location.city,
                deliveryPincode = location.pincode,
                paymentMethod = paymentMethod,
                status = "PLACED_SHG_DISPATCH",
            ),
        )
        dao.clearCart()
        return orderNumber
    }

    suspend fun submitApplication(
        type: ParticipationType,
        name: String,
        mobile: String,
        villageOrBlock: String,
    ): String {
        val code = (1..4).map { "ABCDEFGHJKLMNPQRSTUVWXYZ23456789".random() }.joinToString("")
        val refNo = "PIHU-APP-2026-$code"
        dao.insertApplication(
            ApplicationSubmissionEntity(
                referenceNo = refNo,
                formType = type.name,
                applicantName = name.trim(),
                mobile = mobile.trim(),
                villageOrBlock = villageOrBlock.trim(),
                status = "PENDING_VERIFICATION",
            ),
        )
        return refNo
    }
}
