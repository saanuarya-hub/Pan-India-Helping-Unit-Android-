package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.AppLanguage
import com.example.model.ArtisanProduct
import com.example.ui.components.ProductCard
import com.example.ui.viewmodel.PihuUiState

@Composable
fun SavedScreen(
    uiState: PihuUiState,
    gridColumns: Int,
    onOpenProductDetail: (String) -> Unit,
    onToggleWishlist: (ArtisanProduct) -> Unit,
    onAddToCart: (ArtisanProduct) -> Unit,
    onUpdateCartQty: (String, Int) -> Unit,
    onExploreShop: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val lang = uiState.language
    val saved = uiState.wishlistProducts

    if (saved.isEmpty()) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Icon(
                imageVector = Icons.Outlined.FavoriteBorder,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(56.dp),
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = if (lang == AppLanguage.HI) "आपकी पसंदीदा सूची खाली है" else "No saved SHG crafts yet",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = if (lang == AppLanguage.HI) {
                    "हज़ारीबाग के जैविक उत्पादों और सोहराय शिल्प को बाद में खरीदने के लिए दिल वाले आइकन पर टैप करें।"
                } else {
                    "Tap the heart icon on any Hazaribagh harvest or Sohrai craft to bookmark it here."
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(20.dp))
            Button(
                onClick = onExploreShop,
                modifier = Modifier.testTag("saved_explore_button"),
            ) {
                Text(if (lang == AppLanguage.HI) "बाज़ार देखें" else "Browse Marketplace")
            }
        }
    } else {
        LazyVerticalGrid(
            columns = GridCells.Fixed(gridColumns),
            modifier = modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            items(saved, key = { it.id }) { product ->
                val qty = uiState.cartLines.find { it.product.id == product.id }?.quantity ?: 0
                ProductCard(
                    product = product,
                    language = lang,
                    isWishlisted = true,
                    cartQuantity = qty,
                    onOpenDetail = { onOpenProductDetail(product.id) },
                    onToggleWishlist = { onToggleWishlist(product) },
                    onAddToCart = { onAddToCart(product) },
                    onUpdateQuantity = { newQty -> onUpdateCartQty(product.id, newQty) },
                )
            }
        }
    }
}
