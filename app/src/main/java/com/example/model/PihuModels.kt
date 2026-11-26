package com.example.model

import androidx.annotation.DrawableRes

enum class AppLanguage(val code: String) {
    EN("en"),
    HI("hi");

    fun toggle(): AppLanguage = if (this == EN) HI else EN
}

data class BilingualText(
    val en: String,
    val hi: String,
) {
    fun get(lang: AppLanguage): String = if (lang == AppLanguage.HI) hi else en
}

enum class ProductCategory(
    val id: String,
    val label: BilingualText,
) {
    ALL("all", BilingualText("All Products", "सब उत्पाद")),
    OILS("oils", BilingualText("Cold-Pressed Oils", "कच्ची घानी तेल")),
    MILLETS("millets", BilingualText("Millets & Grains", "मड़ुआ व अनाज")),
    HANDLOOM("handloom", BilingualText("Sohrai & Handloom", "सोहराय वस्त्र")),
    HONEY("honey", BilingualText("Wild Honey", "वनोपज शहद")),
    SPICES("spices", BilingualText("Spices & Herbs", "मसाले व जड़ी-बूटी")),
    CRAFTS("crafts", BilingualText("Village Crafts", "ग्राम हस्तशिल्प")),
}

enum class CertificationTag(val label: BilingualText) {
    GI_TAGGED(BilingualText("GI Tagged", "GI टैग")),
    FSSAI_TESTED(BilingualText("FSSAI Batch", "FSSAI बैच")),
    ORGANIC(BilingualText("Organic Farm", "जैविक उपज")),
    SHG_CRAFT(BilingualText("SHG Handcrafted", "SHG हस्तनिर्मित")),
}

enum class SortOption(val label: BilingualText) {
    POPULAR(BilingualText("Popular", "लोकप्रिय")),
    PRICE_LOW_HIGH(BilingualText("Price: Low to High", "कीमत: कम से अधिक")),
    DIDI_PAYOUT_HIGH(BilingualText("Highest Didi Payout", "सर्वाधिक दीदी भुगतान")),
}

data class FoodComplianceMeta(
    val fssaiNumber: String,
    val batchCode: String,
    val mfgDate: String,
    val bestBeforeDate: String,
    val netQuantity: String,
    val ingredients: BilingualText,
    val isVeg: Boolean = true,
)

data class ArtisanProduct(
    val id: String,
    val name: BilingualText,
    val shgGroup: String,
    val village: String,
    val block: String,
    val category: ProductCategory,
    val badge: CertificationTag,
    val priceInr: Int,
    val mrpInr: Int,
    val directDidiPayoutInr: Int,
    val rating: Double,
    val reviewCount: Int,
    @DrawableRes val imageRes: Int,
    val weightLabel: String,
    val description: BilingualText,
    val artisanStory: BilingualText,
    val compliance: FoodComplianceMeta? = null,
) {
    val discountPercent: Int
        get() = if (mrpInr > priceInr) (((mrpInr - priceInr) * 100f) / mrpInr).toInt() else 0

    val payoutPercent: Int
        get() = if (priceInr > 0) ((directDidiPayoutInr * 100f) / priceInr).toInt() else 95
}

data class RuralPillar(
    val number: Int,
    val tag: BilingualText,
    val title: BilingualText,
    val summary: BilingualText,
)

data class DeliveryLocation(
    val id: String,
    val city: String,
    val pincode: String,
    val clusterNote: BilingualText,
)

enum class ParticipationType(val title: BilingualText) {
    MEMBERSHIP(BilingualText("NGO Membership", "सदस्यता आवेदन")),
    VOLUNTEER(BilingualText("Volunteer Signup", "स्वयंसेवक पंजीकरण")),
    SHG_VMG(BilingualText("SHG / VMG Group", "SHG / VMG समूह")),
    SELLER(BilingualText("Rural Seller Onboarding", "ग्रामीण विक्रेता पंजीकरण")),
}
