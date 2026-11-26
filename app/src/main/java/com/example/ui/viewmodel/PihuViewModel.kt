package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.PihuRepository
import com.example.data.local.ApplicationSubmissionEntity
import com.example.data.local.PilotOrderEntity
import com.example.model.AppLanguage
import com.example.model.ArtisanProduct
import com.example.model.CertificationTag
import com.example.model.DeliveryLocation
import com.example.model.ParticipationType
import com.example.model.ProductCategory
import com.example.model.RuralPillar
import com.example.model.SortOption
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class CartLineItem(
    val product: ArtisanProduct,
    val quantity: Int,
) {
    val lineTotalInr: Int get() = product.priceInr * quantity
    val lineMrpInr: Int get() = product.mrpInr * quantity
    val lineDidiPayoutInr: Int get() = product.directDidiPayoutInr * quantity
}

data class PihuUiState(
    val language: AppLanguage = AppLanguage.EN,
    val searchQuery: String = "",
    val selectedCategory: ProductCategory = ProductCategory.ALL,
    val selectedCertification: CertificationTag? = null,
    val sortOption: SortOption = SortOption.POPULAR,
    val selectedLocation: DeliveryLocation,
    val availableLocations: List<DeliveryLocation>,
    val filteredProducts: List<ArtisanProduct>,
    val allProducts: List<ArtisanProduct>,
    val wishlistIds: Set<String> = emptySet(),
    val cartLines: List<CartLineItem> = emptyList(),
    val orders: List<PilotOrderEntity> = emptyList(),
    val applications: List<ApplicationSubmissionEntity> = emptyList(),
    val ruralPillars: List<RuralPillar> = emptyList(),
) {
    val cartCount: Int get() = cartLines.sumOf { it.quantity }
    val cartTotalInr: Int get() = cartLines.sumOf { it.lineTotalInr }
    val cartMrpTotalInr: Int get() = cartLines.sumOf { it.lineMrpInr }
    val cartTotalDidiPayoutInr: Int get() = cartLines.sumOf { it.lineDidiPayoutInr }
    val wishlistProducts: List<ArtisanProduct>
        get() = allProducts.filter { it.id in wishlistIds }
}

sealed interface PihuUiEvent {
    data class ShowMessage(val message: String) : PihuUiEvent
    data class OrderPlaced(val orderNumber: String) : PihuUiEvent
    data class ApplicationSubmitted(val referenceNo: String) : PihuUiEvent
}

private data class FilterCriteria(
    val query: String,
    val category: ProductCategory,
    val cert: CertificationTag?,
    val sort: SortOption,
)

class PihuViewModel(
    private val repository: PihuRepository,
) : ViewModel() {

    private val searchQuery = MutableStateFlow("")
    private val selectedCategory = MutableStateFlow(ProductCategory.ALL)
    private val selectedCertification = MutableStateFlow<CertificationTag?>(null)
    private val sortOption = MutableStateFlow(SortOption.POPULAR)

    private val _events = MutableSharedFlow<PihuUiEvent>()
    val events: SharedFlow<PihuUiEvent> = _events.asSharedFlow()

    private val filterCriteriaFlow = combine(
        searchQuery,
        selectedCategory,
        selectedCertification,
        sortOption,
    ) { query, cat, cert, sort ->
        FilterCriteria(query, cat, cert, sort)
    }

    private val persistenceFlow = combine(
        repository.language,
        repository.deliveryLocationId,
        repository.cartItems,
        repository.wishlistIds,
        repository.orders,
        repository.applications,
    ) { args ->
        @Suppress("UNCHECKED_CAST")
        PersistenceSnapshot(
            language = args[0] as AppLanguage,
            locationId = args[1] as String,
            cartEntities = args[2] as List<com.example.data.local.CartItemEntity>,
            wishlistIds = (args[3] as List<String>).toSet(),
            orders = args[4] as List<PilotOrderEntity>,
            applications = args[5] as List<ApplicationSubmissionEntity>,
        )
    }

    val uiState: StateFlow<PihuUiState> = combine(
        filterCriteriaFlow,
        persistenceFlow,
    ) { filters, persisted ->
        val selectedLoc = repository.deliveryLocations.find { it.id == persisted.locationId }
            ?: repository.deliveryLocations.first()

        val filtered = repository.products
            .filter { product ->
                val matchesCat = filters.category == ProductCategory.ALL || product.category == filters.category
                val matchesCert = filters.cert == null || product.badge == filters.cert
                val q = filters.query.trim().lowercase()
                val matchesQuery = q.isEmpty() ||
                    product.name.en.lowercase().contains(q) ||
                    product.name.hi.lowercase().contains(q) ||
                    product.shgGroup.lowercase().contains(q) ||
                    product.village.lowercase().contains(q)
                matchesCat && matchesCert && matchesQuery
            }
            .let { list ->
                when (filters.sort) {
                    SortOption.POPULAR -> list.sortedByDescending { it.reviewCount }
                    SortOption.PRICE_LOW_HIGH -> list.sortedBy { it.priceInr }
                    SortOption.DIDI_PAYOUT_HIGH -> list.sortedByDescending { it.payoutPercent }
                }
            }

        val cartLines = persisted.cartEntities.mapNotNull { entity ->
            repository.getProductById(entity.productId)?.let { product ->
                CartLineItem(product = product, quantity = entity.quantity)
            }
        }

        PihuUiState(
            language = persisted.language,
            searchQuery = filters.query,
            selectedCategory = filters.category,
            selectedCertification = filters.cert,
            sortOption = filters.sort,
            selectedLocation = selectedLoc,
            availableLocations = repository.deliveryLocations,
            filteredProducts = filtered,
            allProducts = repository.products,
            wishlistIds = persisted.wishlistIds,
            cartLines = cartLines,
            orders = persisted.orders,
            applications = persisted.applications,
            ruralPillars = repository.ruralPillars,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = PihuUiState(
            selectedLocation = repository.deliveryLocations.first(),
            availableLocations = repository.deliveryLocations,
            filteredProducts = repository.products,
            allProducts = repository.products,
            ruralPillars = repository.ruralPillars,
        ),
    )

    fun toggleLanguage() {
        viewModelScope.launch {
            repository.setLanguage(uiState.value.language.toggle())
        }
    }

    fun updateSearchQuery(query: String) {
        searchQuery.value = query
    }

    fun selectCategory(category: ProductCategory) {
        selectedCategory.value = category
    }

    fun toggleCertification(cert: CertificationTag) {
        selectedCertification.value = if (selectedCertification.value == cert) null else cert
    }

    fun selectSortOption(option: SortOption) {
        sortOption.value = option
    }

    fun selectDeliveryLocation(locationId: String) {
        viewModelScope.launch {
            repository.setDeliveryLocation(locationId)
        }
    }

    fun addToCart(product: ArtisanProduct) {
        viewModelScope.launch {
            repository.addToCart(product.id)
            val lang = uiState.value.language
            val msg = if (lang == AppLanguage.HI) {
                "${product.name.hi} बैग में जोड़ा गया"
            } else {
                "Added ${product.name.en} to bag"
            }
            _events.emit(PihuUiEvent.ShowMessage(msg))
        }
    }

    fun updateCartQuantity(productId: String, quantity: Int) {
        viewModelScope.launch {
            repository.updateCartQuantity(productId, quantity)
        }
    }

    fun toggleWishlist(product: ArtisanProduct) {
        viewModelScope.launch {
            val added = repository.toggleWishlist(product.id)
            val lang = uiState.value.language
            val msg = when {
                added && lang == AppLanguage.HI -> "पसंदीदा में सहेजा गया"
                added -> "Saved to wishlist"
                lang == AppLanguage.HI -> "पसंदीदा से हटाया गया"
                else -> "Removed from wishlist"
            }
            _events.emit(PihuUiEvent.ShowMessage(msg))
        }
    }

    fun placeOrder(paymentMethod: String) {
        val current = uiState.value
        if (current.cartLines.isEmpty()) return
        viewModelScope.launch {
            val orderNo = repository.placeOrder(
                itemsWithQty = current.cartLines.map { it.product to it.quantity },
                location = current.selectedLocation,
                paymentMethod = paymentMethod,
            )
            _events.emit(PihuUiEvent.OrderPlaced(orderNo))
        }
    }

    fun submitApplication(
        type: ParticipationType,
        name: String,
        mobile: String,
        villageOrBlock: String,
    ) {
        if (name.isBlank() || mobile.isBlank()) return
        viewModelScope.launch {
            val refNo = repository.submitApplication(
                type = type,
                name = name,
                mobile = mobile,
                villageOrBlock = villageOrBlock,
            )
            _events.emit(PihuUiEvent.ApplicationSubmitted(refNo))
        }
    }

    fun getProductById(id: String): ArtisanProduct? = repository.getProductById(id)

    private data class PersistenceSnapshot(
        val language: AppLanguage,
        val locationId: String,
        val cartEntities: List<com.example.data.local.CartItemEntity>,
        val wishlistIds: Set<String>,
        val orders: List<PilotOrderEntity>,
        val applications: List<ApplicationSubmissionEntity>,
    )

    class Factory(private val repository: PihuRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return PihuViewModel(repository) as T
        }
    }
}
