package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Sort
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.ArrowDropDown
import androidx.compose.material.icons.rounded.Biotech
import androidx.compose.material.icons.rounded.Diversity1
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Grain
import androidx.compose.material.icons.rounded.Hive
import androidx.compose.material.icons.rounded.Interests
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppLanguage
import com.example.model.ArtisanProduct
import com.example.model.CertificationTag
import com.example.model.ProductCategory
import com.example.model.SortOption
import com.example.ui.components.ProductCard
import com.example.ui.viewmodel.PihuUiState

@Composable
fun MarketplaceScreen(
    uiState: PihuUiState,
    gridColumns: Int,
    onSelectCategory: (ProductCategory) -> Unit,
    onToggleCert: (CertificationTag) -> Unit,
    onSelectSort: (SortOption) -> Unit,
    onOpenProductDetail: (String) -> Unit,
    onToggleWishlist: (ArtisanProduct) -> Unit,
    onAddToCart: (ArtisanProduct) -> Unit,
    onUpdateCartQty: (String, Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val lang = uiState.language
    var sortExpanded by remember { mutableStateOf(false) }

    LazyVerticalGrid(
        columns = GridCells.Fixed(gridColumns),
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        // 1. Cultural Mission Hero Spotlight
        item(span = { GridItemSpan(maxLineSpan) }) {
            HeroMissionBanner(language = lang)
        }

        // 2. Category Exploration Strip
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = if (lang == AppLanguage.HI) "श्रेणियाँ चुनें" else "EXPLORE CATEGORIES",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        text = if (lang == AppLanguage.HI) "सभी देखें" else "Swipe all",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(ProductCategory.entries) { category ->
                        val selected = uiState.selectedCategory == category
                        val icon = when (category) {
                            ProductCategory.ALL -> Icons.Rounded.Apps
                            ProductCategory.OILS -> Icons.Rounded.WaterDrop
                            ProductCategory.MILLETS -> Icons.Rounded.Grain
                            ProductCategory.HANDLOOM -> Icons.Rounded.Palette
                            ProductCategory.HONEY -> Icons.Rounded.Hive
                            ProductCategory.SPICES -> Icons.Rounded.Spa
                            ProductCategory.CRAFTS -> Icons.Rounded.Interests
                        }
                        Surface(
                            shape = CircleShape,
                            color = if (selected) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.surfaceContainerLowest
                            },
                            shadowElevation = 1.dp,
                            modifier = Modifier
                                .testTag("category_chip_${category.id}")
                                .clip(CircleShape)
                                .clickable { onSelectCategory(category) },
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 13.dp, vertical = 9.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = null,
                                    tint = if (selected) {
                                        MaterialTheme.colorScheme.onPrimary
                                    } else {
                                        MaterialTheme.colorScheme.primary
                                    },
                                    modifier = Modifier.size(16.dp),
                                )
                                Text(
                                    text = category.label.get(lang),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (selected) {
                                        MaterialTheme.colorScheme.onPrimary
                                    } else {
                                        MaterialTheme.colorScheme.onSurface
                                    },
                                )
                            }
                        }
                    }
                }
            }
        }

        // 3. Product Count, Sort & Certification Filters
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column {
                        Text(
                            text = if (lang == AppLanguage.HI) {
                                "${uiState.filteredProducts.size} ग्रामीण उत्पाद"
                            } else {
                                "${uiState.filteredProducts.size} Village Products"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = if (lang == AppLanguage.HI) {
                                "हज़ारीबाग महिला समूह क्लस्टर"
                            } else {
                                "Hazaribagh SHG Clusters"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }

                    Box {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            shadowElevation = 1.dp,
                            modifier = Modifier
                                .testTag("sort_dropdown_button")
                                .clip(RoundedCornerShape(10.dp))
                                .clickable { sortExpanded = true },
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.Sort,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(16.dp),
                                )
                                Text(
                                    text = uiState.sortOption.label.get(lang),
                                    style = MaterialTheme.typography.labelMedium,
                                )
                                Icon(
                                    imageVector = Icons.Rounded.ArrowDropDown,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp),
                                )
                            }
                        }

                        DropdownMenu(
                            expanded = sortExpanded,
                            onDismissRequest = { sortExpanded = false },
                        ) {
                            SortOption.entries.forEach { option ->
                                DropdownMenuItem(
                                    text = { Text(option.label.get(lang)) },
                                    onClick = {
                                        onSelectSort(option)
                                        sortExpanded = false
                                    },
                                )
                            }
                        }
                    }
                }

                // Quick Certification Toggle Pills
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(CertificationTag.entries) { cert ->
                        val active = uiState.selectedCertification == cert
                        val certIcon = when (cert) {
                            CertificationTag.GI_TAGGED -> Icons.Rounded.Verified
                            CertificationTag.FSSAI_TESTED -> Icons.Rounded.Biotech
                            CertificationTag.ORGANIC -> Icons.Rounded.Eco
                            CertificationTag.SHG_CRAFT -> Icons.Rounded.Palette
                        }
                        Surface(
                            shape = CircleShape,
                            color = if (active) {
                                MaterialTheme.colorScheme.secondaryContainer
                            } else {
                                MaterialTheme.colorScheme.surfaceContainerLowest
                            },
                            shadowElevation = 1.dp,
                            modifier = Modifier
                                .testTag("cert_filter_${cert.name.lowercase()}")
                                .clip(CircleShape)
                                .clickable { onToggleCert(cert) },
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                            ) {
                                Icon(
                                    imageVector = certIcon,
                                    contentDescription = null,
                                    tint = if (active) {
                                        MaterialTheme.colorScheme.onSecondaryContainer
                                    } else {
                                        MaterialTheme.colorScheme.secondary
                                    },
                                    modifier = Modifier.size(14.dp),
                                )
                                Text(
                                    text = cert.label.get(lang),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (active) {
                                        MaterialTheme.colorScheme.onSecondaryContainer
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    },
                                    fontSize = 11.sp,
                                )
                            }
                        }
                    }
                }
            }
        }

        // 4. Empty Filter State or Product Grid
        if (uiState.filteredProducts.isEmpty()) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 24.dp),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.SearchOff,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(44.dp),
                        )
                        Text(
                            text = if (lang == AppLanguage.HI) {
                                "कोई उत्पाद नहीं मिला"
                            } else {
                                "No matching village products"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = if (lang == AppLanguage.HI) {
                                "कृपया अन्य श्रेणी या खोज शब्द आज़माएं"
                            } else {
                                "Try clearing your search or switching category filters."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        } else {
            items(uiState.filteredProducts, key = { it.id }) { product ->
                val qty = uiState.cartLines.find { it.product.id == product.id }?.quantity ?: 0
                ProductCard(
                    product = product,
                    language = lang,
                    isWishlisted = product.id in uiState.wishlistIds,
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

@Composable
private fun HeroMissionBanner(language: AppLanguage) {
    val primaryGlow = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)
    val secondaryGlow = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .drawBehind {
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(primaryGlow, primaryGlow.copy(alpha = 0f)),
                            center = Offset(size.width * 0.92f, size.height * 0.12f),
                            radius = size.width * 0.48f,
                        ),
                        center = Offset(size.width * 0.92f, size.height * 0.12f),
                        radius = size.width * 0.48f,
                    )
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(secondaryGlow, secondaryGlow.copy(alpha = 0f)),
                            center = Offset(size.width * 0.08f, size.height * 0.9f),
                            radius = size.width * 0.42f,
                        ),
                        center = Offset(size.width * 0.08f, size.height * 0.9f),
                        radius = size.width * 0.42f,
                    )
                }
                .padding(16.dp),
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.16f))
                            .padding(horizontal = 9.dp, vertical = 3.dp),
                    ) {
                        Text(
                            text = if (language == AppLanguage.HI) "100% SHG प्रत्यक्ष" else "100% SHG DIRECT",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(7.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.secondary),
                        )
                        Text(
                            text = if (language == AppLanguage.HI) "सत्यापित ग्राम स्रोत" else "Verified Field Origin",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary,
                        )
                    }
                }

                Column {
                    Text(
                        text = "माटी से बाज़ार तक",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = "(Mati Se Bazaar Tak)",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }

                Text(
                    text = if (language == AppLanguage.HI) {
                        "हज़ारीबाग के महिला स्वयं सहायता समूहों से सीधे ताज़ा उपज और जनजातीय शिल्प—बिना बिचौलियों के।"
                    } else {
                        "Direct harvest & tribal handcraft from rural women federations in Hazaribagh. Zero middlemen, pure community agency."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    ImpactMetricChip(
                        icon = Icons.Rounded.Diversity1,
                        highlight = "1,420+",
                        label = if (language == AppLanguage.HI) "दीदी सशक्त" else "Didis Empowered",
                        iconTint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.weight(1f),
                    )
                    ImpactMetricChip(
                        icon = Icons.Rounded.VerifiedUser,
                        highlight = "95%",
                        label = if (language == AppLanguage.HI) "सीधा भुगतान" else "Direct Payout",
                        iconTint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
private fun ImpactMetricChip(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    highlight: String,
    label: String,
    iconTint: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(MaterialTheme.colorScheme.surfaceContainerLow)
            .padding(horizontal = 10.dp, vertical = 7.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconTint,
            modifier = Modifier.size(16.dp),
        )
        Text(
            text = "$highlight $label",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurface,
            fontSize = 11.sp,
        )
    }
}
