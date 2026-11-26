package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Diversity3
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.outlined.Diversity3
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.PihuRepository
import com.example.data.local.PihuDatabase
import com.example.data.preferences.UserPreferencesRepository
import com.example.model.AppLanguage
import com.example.model.BilingualText
import com.example.ui.components.LocationPickerSheet
import com.example.ui.components.PihuTopHeader
import com.example.ui.screens.CartCheckoutScreen
import com.example.ui.screens.CommunityHubScreen
import com.example.ui.screens.MarketplaceScreen
import com.example.ui.screens.OrdersAndIdsScreen
import com.example.ui.screens.ProductDetailScreen
import com.example.ui.screens.SavedScreen
import com.example.ui.theme.PihuTheme
import com.example.ui.viewmodel.PihuUiEvent
import com.example.ui.viewmodel.PihuViewModel

private const val ROUTE_MAIN = "main"
private const val ROUTE_CART = "cart"
private const val ROUTE_PRODUCT_DETAIL = "product/{productId}"

private enum class MainTab(
    val label: BilingualText,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String,
) {
    SHOP(
        label = BilingualText("Shop", "बाज़ार"),
        selectedIcon = Icons.Filled.Storefront,
        unselectedIcon = Icons.Outlined.Storefront,
        testTag = "nav_tab_shop",
    ),
    COMMUNITY(
        label = BilingualText("PIHU Hub", "पीहू हब"),
        selectedIcon = Icons.Filled.Diversity3,
        unselectedIcon = Icons.Outlined.Diversity3,
        testTag = "nav_tab_community",
    ),
    SAVED(
        label = BilingualText("Saved", "पसंदीदा"),
        selectedIcon = Icons.Filled.Favorite,
        unselectedIcon = Icons.Outlined.FavoriteBorder,
        testTag = "nav_tab_saved",
    ),
    ORDERS(
        label = BilingualText("Orders & ID", "ऑर्डर व आईडी"),
        selectedIcon = Icons.Filled.ReceiptLong,
        unselectedIcon = Icons.Outlined.ReceiptLong,
        testTag = "nav_tab_orders",
    ),
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val db = PihuDatabase.getInstance(applicationContext)
        val prefs = UserPreferencesRepository(applicationContext)
        val repository = PihuRepository(db.pihuDao(), prefs)

        setContent {
            PihuTheme {
                val viewModel: PihuViewModel = viewModel(
                    factory = PihuViewModel.Factory(repository),
                )
                PihuApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun PihuApp(viewModel: PihuViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }

    var activeTab by rememberSaveable { mutableStateOf(MainTab.SHOP) }
    var showLocationSheet by remember { mutableStateOf(false) }
    var confirmedOrderNo by remember { mutableStateOf<String?>(null) }
    var submittedAppRef by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            when (event) {
                is PihuUiEvent.ShowMessage -> snackbarHostState.showSnackbar(event.message)
                is PihuUiEvent.OrderPlaced -> confirmedOrderNo = event.orderNumber
                is PihuUiEvent.ApplicationSubmitted -> submittedAppRef = event.referenceNo
            }
        }
    }

    if (showLocationSheet) {
        LocationPickerSheet(
            language = uiState.language,
            locations = uiState.availableLocations,
            selectedLocation = uiState.selectedLocation,
            onSelect = { viewModel.selectDeliveryLocation(it.id) },
            onDismiss = { showLocationSheet = false },
        )
    }

    confirmedOrderNo?.let { orderNo ->
        val lang = uiState.language
        AlertDialog(
            onDismissRequest = { confirmedOrderNo = null },
            title = {
                Text(
                    text = if (lang == AppLanguage.HI) "ऑर्डर सफलतापूर्वक दर्ज!" else "Pilot Order Confirmed!",
                    fontWeight = FontWeight.Bold,
                )
            },
            text = {
                Text(
                    text = if (lang == AppLanguage.HI) {
                        "ऑर्डर संख्या: $orderNo\nहज़ारीबाग महिला समूह क्लस्टर से शीघ्र प्रेषण होगा।"
                    } else {
                        "Order Reference: $orderNo\nYour items will be dispatched directly from the Hazaribagh SHG cluster."
                    },
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        confirmedOrderNo = null
                        activeTab = MainTab.ORDERS
                        navController.popBackStack(ROUTE_MAIN, inclusive = false)
                    },
                ) {
                    Text(if (lang == AppLanguage.HI) "ऑर्डर देखें" else "View Orders")
                }
            },
        )
    }

    submittedAppRef?.let { refNo ->
        val lang = uiState.language
        AlertDialog(
            onDismissRequest = { submittedAppRef = null },
            title = {
                Text(
                    text = if (lang == AppLanguage.HI) "आवेदन प्राप्त हुआ" else "Application Submitted",
                    fontWeight = FontWeight.Bold,
                )
            },
            text = {
                Text(
                    text = if (lang == AppLanguage.HI) {
                        "संदर्भ संख्या: $refNo\nनोट: आधिकारिक पीहू सदस्य आईडी प्रशासनिक जांच के बाद जारी होती है।"
                    } else {
                        "Reference No: $refNo\nNote: Official PIHU Member IDs are issued only after admin verification."
                    },
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        submittedAppRef = null
                        activeTab = MainTab.ORDERS
                    },
                ) {
                    Text(if (lang == AppLanguage.HI) "संदर्भ देखें" else "Track Reference")
                }
            },
        )
    }

    NavHost(
        navController = navController,
        startDestination = ROUTE_MAIN,
    ) {
        composable(ROUTE_MAIN) {
            BackHandler(enabled = activeTab != MainTab.SHOP) {
                activeTab = MainTab.SHOP
            }

            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val useNavRail = maxWidth >= 600.dp
                val gridColumns = when {
                    maxWidth >= 900.dp -> 4
                    maxWidth >= 600.dp -> 3
                    else -> 2
                }

                Scaffold(
                    contentWindowInsets = WindowInsets(0),
                    snackbarHost = { SnackbarHost(snackbarHostState) },
                    topBar = {
                        PihuTopHeader(
                            language = uiState.language,
                            cartCount = uiState.cartCount,
                            searchQuery = uiState.searchQuery,
                            selectedLocation = uiState.selectedLocation,
                            showSearchAndLocation = activeTab == MainTab.SHOP,
                            onSearchChange = viewModel::updateSearchQuery,
                            onToggleLanguage = viewModel::toggleLanguage,
                            onOpenCart = { navController.navigate(ROUTE_CART) },
                            onOpenLocationPicker = { showLocationSheet = true },
                        )
                    },
                    bottomBar = {
                        if (!useNavRail) {
                            NavigationBar(
                                containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                            ) {
                                MainTab.entries.forEach { tab ->
                                    val selected = activeTab == tab
                                    NavigationBarItem(
                                        selected = selected,
                                        onClick = { activeTab = tab },
                                        modifier = Modifier.testTag(tab.testTag),
                                        icon = {
                                            val icon = if (selected) tab.selectedIcon else tab.unselectedIcon
                                            if (tab == MainTab.SAVED && uiState.wishlistIds.isNotEmpty()) {
                                                BadgedBox(
                                                    badge = { Badge { Text(uiState.wishlistIds.size.toString()) } },
                                                ) {
                                                    Icon(icon, contentDescription = tab.label.get(uiState.language))
                                                }
                                            } else {
                                                Icon(icon, contentDescription = tab.label.get(uiState.language))
                                            }
                                        },
                                        label = { Text(tab.label.get(uiState.language)) },
                                    )
                                }
                            }
                        }
                    },
                ) { innerPadding ->
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                    ) {
                        if (useNavRail) {
                            NavigationRail(
                                containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                            ) {
                                MainTab.entries.forEach { tab ->
                                    val selected = activeTab == tab
                                    NavigationRailItem(
                                        selected = selected,
                                        onClick = { activeTab = tab },
                                        modifier = Modifier.testTag(tab.testTag),
                                        icon = {
                                            val icon = if (selected) tab.selectedIcon else tab.unselectedIcon
                                            Icon(icon, contentDescription = tab.label.get(uiState.language))
                                        },
                                        label = { Text(tab.label.get(uiState.language)) },
                                    )
                                }
                            }
                        }

                        Box(modifier = Modifier.weight(1f)) {
                            when (activeTab) {
                                MainTab.SHOP -> MarketplaceScreen(
                                    uiState = uiState,
                                    gridColumns = gridColumns,
                                    onSelectCategory = viewModel::selectCategory,
                                    onToggleCert = viewModel::toggleCertification,
                                    onSelectSort = viewModel::selectSortOption,
                                    onOpenProductDetail = { id -> navController.navigate("product/$id") },
                                    onToggleWishlist = viewModel::toggleWishlist,
                                    onAddToCart = viewModel::addToCart,
                                    onUpdateCartQty = viewModel::updateCartQuantity,
                                )

                                MainTab.COMMUNITY -> CommunityHubScreen(
                                    uiState = uiState,
                                    onSubmitApplication = viewModel::submitApplication,
                                )

                                MainTab.SAVED -> SavedScreen(
                                    uiState = uiState,
                                    gridColumns = gridColumns,
                                    onOpenProductDetail = { id -> navController.navigate("product/$id") },
                                    onToggleWishlist = viewModel::toggleWishlist,
                                    onAddToCart = viewModel::addToCart,
                                    onUpdateCartQty = viewModel::updateCartQuantity,
                                    onExploreShop = { activeTab = MainTab.SHOP },
                                )

                                MainTab.ORDERS -> OrdersAndIdsScreen(
                                    uiState = uiState,
                                    onExploreShop = { activeTab = MainTab.SHOP },
                                    onOpenCommunityForms = { activeTab = MainTab.COMMUNITY },
                                )
                            }
                        }
                    }
                }
            }
        }

        composable(
            route = ROUTE_PRODUCT_DETAIL,
            arguments = listOf(navArgument("productId") { type = NavType.StringType }),
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId") ?: ""
            val product = viewModel.getProductById(productId)
            if (product != null) {
                val qty = uiState.cartLines.find { it.product.id == product.id }?.quantity ?: 0
                ProductDetailScreen(
                    product = product,
                    language = uiState.language,
                    isWishlisted = product.id in uiState.wishlistIds,
                    cartQuantity = qty,
                    onBack = { navController.popBackStack() },
                    onToggleWishlist = { viewModel.toggleWishlist(product) },
                    onAddToCart = { viewModel.addToCart(product) },
                    onOpenCart = { navController.navigate(ROUTE_CART) },
                )
            }
        }

        composable(ROUTE_CART) {
            CartCheckoutScreen(
                uiState = uiState,
                onBack = { navController.popBackStack() },
                onUpdateQuantity = viewModel::updateCartQuantity,
                onOpenLocationPicker = { showLocationSheet = true },
                onPlaceOrder = viewModel::placeOrder,
            )
        }
    }
}
