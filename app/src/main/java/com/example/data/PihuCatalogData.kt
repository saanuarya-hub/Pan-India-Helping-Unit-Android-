package com.example.data

import com.example.R
import com.example.model.ArtisanProduct
import com.example.model.BilingualText
import com.example.model.CertificationTag
import com.example.model.DeliveryLocation
import com.example.model.FoodComplianceMeta
import com.example.model.ProductCategory
import com.example.model.RuralPillar

object PihuCatalogData {

    val deliveryLocations = listOf(
        DeliveryLocation(
            id = "ranchi_834001",
            city = "Ranchi",
            pincode = "834001",
            clusterNote = BilingualText(
                "24-48h dispatch via Hazaribagh SHG Hub",
                "हज़ारीबाग SHG हब से 24-48 घंटे में डिस्पैच",
            ),
        ),
        DeliveryLocation(
            id = "hazaribagh_825301",
            city = "Hazaribagh",
            pincode = "825301",
            clusterNote = BilingualText(
                "Same-day local cluster pickup & delivery",
                "स्थानीय क्लस्टर से उसी दिन डिलीवरी",
            ),
        ),
        DeliveryLocation(
            id = "barhi_825405",
            city = "Barhi",
            pincode = "825405",
            clusterNote = BilingualText(
                "Direct from Barhi Oil & Millet Collective",
                "बरही तेल व अनाज समूह से सीधी डिलीवरी",
            ),
        ),
        DeliveryLocation(
            id = "chauparan_825406",
            city = "Chauparan",
            pincode = "825406",
            clusterNote = BilingualText(
                "Forest Honey & Tribal Produce Cluster",
                "चौपारण वनोपज व शहद क्लस्टर",
            ),
        ),
        DeliveryLocation(
            id = "katkamsandi_825319",
            city = "Katkamsandi",
            pincode = "825319",
            clusterNote = BilingualText(
                "Sohrai Craft & Handloom Artisan Hub",
                "कटकमसांडी सोहराय व हस्तशिल्प केंद्र",
            ),
        ),
    )

    val products = listOf(
        ArtisanProduct(
            id = "prod_barhi_mustard_oil",
            name = BilingualText(
                "Barhi Kacchi Ghani Mustard Oil (1L)",
                "बरही कच्ची घानी सरसों तेल (1 लीटर)",
            ),
            shgGroup = "Maa Sarna SHG",
            village = "Barhi",
            block = "Barhi Block, Hazaribagh",
            category = ProductCategory.OILS,
            badge = CertificationTag.FSSAI_TESTED,
            priceInr = 240,
            mrpInr = 290,
            directDidiPayoutInr = 228,
            rating = 4.9,
            reviewCount = 128,
            imageRes = R.drawable.img_prod_mustard_oil,
            weightLabel = "1 Litre",
            description = BilingualText(
                "Single-origin black mustard seeds cold-pressed slowly in traditional wood-lined kacchi ghani presses by Maa Sarna Women SHG. Retains natural pungency and aroma.",
                "माँ सरना महिला समूह द्वारा पारंपरिक कच्ची घानी में धीमी गति से पेरा गया शुद्ध सरसों का तेल। प्राकृतिक झांस और स्वाद से भरपूर।",
            ),
            artisanStory = BilingualText(
                "14 women farmers in Barhi procure mustard locally through PIHU Raw Material Banking, ensuring zero middlemen and 95% revenue retention.",
                "बरही की 14 महिला किसान पीहू कच्चा माल बैंक के माध्यम से स्थानीय सरसों की पेराई करती हैं, जिससे 95% आय सीधे दीदियों को मिलती है।",
            ),
            compliance = FoodComplianceMeta(
                fssaiNumber = "21126045000182",
                batchCode = "HZB-BRH-2611A",
                mfgDate = "12 Nov 2026",
                bestBeforeDate = "11 Aug 2027",
                netQuantity = "1000 ml (910 g)",
                ingredients = BilingualText("100% Cold-Pressed Black Mustard Seeds", "100% शुद्ध काली सरसों के बीज"),
            ),
        ),
        ArtisanProduct(
            id = "prod_sohrai_khadi_stole",
            name = BilingualText(
                "Sohrai Handloom Khadi Stole / Scarf",
                "सोहराय हस्तशिल्प खादी दुपट्टा / स्टोल",
            ),
            shgGroup = "Parvati Devi Collective",
            village = "Katkamsandi",
            block = "Katkamsandi, Hazaribagh",
            category = ProductCategory.HANDLOOM,
            badge = CertificationTag.GI_TAGGED,
            priceInr = 650,
            mrpInr = 850,
            directDidiPayoutInr = 617,
            rating = 5.0,
            reviewCount = 64,
            imageRes = R.drawable.img_prod_sohrai_stole,
            weightLabel = "2.1m x 0.65m",
            description = BilingualText(
                "Unbleached handspun khadi cotton stole adorned with authentic Hazaribagh Sohrai harvest murals hand-painted using natural red terracotta, kaolin white, and charcoal pigments.",
                "हज़ारीबाग की पारंपरिक सोहराय कला से सजी कच्ची खादी सूती स्टोल, जिसे लाल गेरू, सफेद मिट्टी और प्राकृतिक रंगों से हाथ से चित्रित किया गया है।",
            ),
            artisanStory = BilingualText(
                "Crafted by Parvati Devi and 8 Sohrai muralists in Katkamsandi, preserving centuries-old Jharkhand mud-wall motifs on wearable textiles.",
                "कटकमसांडी की पार्वती देवी और 8 कलाकार दीदियों द्वारा निर्मित—झारखंड की प्राचीन सोहराय भित्ति चित्रकला का वस्त्र रूप।",
            ),
            compliance = null,
        ),
        ArtisanProduct(
            id = "prod_chauparan_wild_honey",
            name = BilingualText(
                "Chauparan Wild Flora Forest Honey",
                "चौपारण वन्य फूल शुद्ध जंगली शहद",
            ),
            shgGroup = "Birsa Van Samiti SHG",
            village = "Chauparan",
            block = "Chauparan Forest Edge",
            category = ProductCategory.HONEY,
            badge = CertificationTag.ORGANIC,
            priceInr = 380,
            mrpInr = 460,
            directDidiPayoutInr = 361,
            rating = 4.8,
            reviewCount = 95,
            imageRes = R.drawable.img_prod_wild_honey,
            weightLabel = "500 g",
            description = BilingualText(
                "Unheated, raw multiflora wild forest honey sustainably harvested from Sal and Mahua blossoms along the Chauparan plateau.",
                "चौपारण जंगल के साल और महुआ के फूलों से एकत्रित कच्चा, बिना गर्म किया गया शुद्ध वन्य शहद।",
            ),
            artisanStory = BilingualText(
                "Collected ethically by Birsa Van Samiti women honey gatherers using bee-friendly harvesting methods without harming colonies.",
                "बिरसा वन समिति की महिलाओं द्वारा मधुमक्खियों को नुकसान पहुँचाए बिना सुरक्षित तरीके से एकत्रित।",
            ),
            compliance = FoodComplianceMeta(
                fssaiNumber = "21126045000249",
                batchCode = "HZB-CHP-2611H",
                mfgDate = "05 Nov 2026",
                bestBeforeDate = "04 May 2028",
                netQuantity = "500 g Glass Jar",
                ingredients = BilingualText("100% Raw Multiflora Forest Honey", "100% शुद्ध कच्चा जंगली शहद"),
            ),
        ),
        ArtisanProduct(
            id = "prod_ichak_ragi_flour",
            name = BilingualText(
                "Hazaribagh Stone-Ground Red Ragi Flour",
                "हज़ारीबाग देशी लाल मड़ुआ आटा (1 किग्रा)",
            ),
            shgGroup = "Kasturba Didi SHG",
            village = "Ichak",
            block = "Ichak Block, Hazaribagh",
            category = ProductCategory.MILLETS,
            badge = CertificationTag.ORGANIC,
            priceInr = 145,
            mrpInr = 180,
            directDidiPayoutInr = 138,
            rating = 4.9,
            reviewCount = 112,
            imageRes = R.drawable.img_prod_ragi_spices,
            weightLabel = "1 kg",
            description = BilingualText(
                "Rain-fed indigenous red finger millet (Madua) preserved via our Village Seed Bank and stone-milled fresh in small batches.",
                "ग्रामीण सीड बैंक के देशी लाल मड़ुआ से चक्की में ताज़ा पीसा गया पौष्टिक आटा।",
            ),
            artisanStory = BilingualText(
                "Grown without chemical fertilizers by Kasturba Didi SHG farmers in Ichak using heritage seeds from the PIHU Beej Bhandar.",
                "इचाक की कस्तूरबा दीदी समूह द्वारा पीहू बीज भंडार के पारंपरिक बीजों से बिना रासायनिक खाद के उगाया गया।",
            ),
            compliance = FoodComplianceMeta(
                fssaiNumber = "21126045000311",
                batchCode = "HZB-ICH-2611M",
                mfgDate = "18 Nov 2026",
                bestBeforeDate = "17 Feb 2027",
                netQuantity = "1000 g Kraft Pouch",
                ingredients = BilingualText("100% Whole Red Finger Millet (Ragi)", "100% साबुत देशी लाल मड़ुआ"),
            ),
        ),
        ArtisanProduct(
            id = "prod_padma_turmeric_spice",
            name = BilingualText(
                "Padma High-Curcumin Village Turmeric",
                "पद्मा शुद्ध गाँव की हल्दी पाउडर (500 ग्राम)",
            ),
            shgGroup = "Jharkhand Mahila VMG",
            village = "Padma",
            block = "Padma Block, Hazaribagh",
            category = ProductCategory.SPICES,
            badge = CertificationTag.FSSAI_TESTED,
            priceInr = 175,
            mrpInr = 220,
            directDidiPayoutInr = 166,
            rating = 4.8,
            reviewCount = 73,
            imageRes = R.drawable.img_prod_ragi_spices,
            weightLabel = "500 g",
            description = BilingualText(
                "Sun-dried heirloom turmeric fingers boiled, cured, and milled by Padma VMG without artificial colour or starch fillers.",
                "पद्मा ग्राम मातृ समूह द्वारा धूप में सुखाकर पीसी गई शुद्ध देशी हल्दी—बिना किसी मिलावट या रंग के।",
            ),
            artisanStory = BilingualText(
                "Packaged under Padma VMG's One Village One Product (OVOP) spice unit with full batch-level QR traceability.",
                "पद्मा VMG की 'एक गाँव एक उत्पाद' मसाला इकाई द्वारा पैक और बैच ट्रेसबिलिटी के साथ।",
            ),
            compliance = FoodComplianceMeta(
                fssaiNumber = "21126045000405",
                batchCode = "HZB-PDM-2611S",
                mfgDate = "10 Nov 2026",
                bestBeforeDate = "09 Nov 2027",
                netQuantity = "500 g",
                ingredients = BilingualText("100% Sun-Dried Turmeric Rhizomes", "100% शुद्ध देशी हल्दी"),
            ),
        ),
        ArtisanProduct(
            id = "prod_daroo_sohrai_wall_scroll",
            name = BilingualText(
                "Daroo Hand-Painted Sohrai Khadi Scroll",
                "दारू हस्तचित्रित सोहराय खादी वॉल हैंगिंग",
            ),
            shgGroup = "Sohrai Kala Didi Mandal",
            village = "Daroo",
            block = "Daroo, Hazaribagh",
            category = ProductCategory.CRAFTS,
            badge = CertificationTag.SHG_CRAFT,
            priceInr = 490,
            mrpInr = 620,
            directDidiPayoutInr = 465,
            rating = 4.9,
            reviewCount = 41,
            imageRes = R.drawable.img_prod_sohrai_stole,
            weightLabel = "45cm x 60cm",
            description = BilingualText(
                "Handwoven cotton wall tapestry showcasing traditional animal & harvest motifs of Jharkhand Sohrai art with bamboo hanging rod.",
                "बांस की छड़ी के साथ हाथ से बुना सूती वॉल स्क्रॉल, जिस पर झारखंड की पारंपरिक सोहराय पशु व फसल कला अंकित है।",
            ),
            artisanStory = BilingualText(
                "Created by women artists of Daroo cluster to bring rural mural art sustainably into urban homes.",
                "दारू क्लस्टर की महिला कलाकारों द्वारा ग्रामीण भित्ति कला को घरों तक पहुँचाने की पहल।",
            ),
            compliance = null,
        ),
    )

    val ruralPillars = listOf(
        RuralPillar(
            number = 1,
            tag = BilingualText("Core Framework", "मुख्य ढाँचा"),
            title = BilingualText("Integrated Rural Development Model", "एकीकृत ग्रामीण विकास मॉडल"),
            summary = BilingualText(
                "Coordinating social welfare, grassroots production, raw-material access, and digital commerce under one transparent system.",
                "सामाजिक कल्याण, स्थानीय उत्पादन, कच्चे माल की उपलब्धता और डिजिटल व्यापार को एक पारदर्शी व्यवस्था में जोड़ना।",
            ),
        ),
        RuralPillar(
            number = 2,
            tag = BilingualText("Women Empowerment", "महिला सशक्तिकरण"),
            title = BilingualText("Women & SHG Entrepreneurship", "महिला एवं SHG उद्यमिता"),
            summary = BilingualText(
                "Digital onboarding, capacity building, and 95% direct market payout for Self-Help Groups and women micro-entrepreneurs.",
                "स्वयं सहायता समूहों और महिला उद्यमियों के लिए डिजिटल ऑनबोर्डिंग और 95% सीधा बाज़ार भुगतान।",
            ),
        ),
        RuralPillar(
            number = 3,
            tag = BilingualText("Proposed Structure", "प्रस्तावित संरचना"),
            title = BilingualText("Village Mother Group (VMG)", "ग्राम मातृ समूह (VMG)"),
            summary = BilingualText(
                "Proposed village-level coordination units with dedicated roles for Production, Marketing, and Logistics tracking.",
                "उत्पादन, विपणन और लॉजिस्टिक्स समन्वय के लिए प्रस्तावित ग्राम-स्तरीय महिला समूह संरचना।",
            ),
        ),
        RuralPillar(
            number = 4,
            tag = BilingualText("Cluster Production", "क्लस्टर उत्पादन"),
            title = BilingualText("One Village One Product (OVOP)", "एक गाँव एक उत्पाद (OVOP)"),
            summary = BilingualText(
                "Mapping local resources and cluster manufacturing so each Hazaribagh village builds specialized market-ready goods.",
                "स्थानीय संसाधनों के अनुसार प्रत्येक गाँव के लिए विशिष्ट उत्पाद और क्लस्टर विनिर्माण का विकास।",
            ),
        ),
        RuralPillar(
            number = 5,
            tag = BilingualText("Micro-Enterprise", "सूक्ष्म उद्योग"),
            title = BilingualText("Rural Manufacturing & Enterprise", "ग्रामीण विनिर्माण एवं उद्यम"),
            summary = BilingualText(
                "Recording machinery, production capacity, costing, and packaging standards across village micro-units.",
                "ग्रामीण इकाइयों की मशीनरी, उत्पादन क्षमता, लागत और पैकेजिंग मानकों का प्रबंधन।",
            ),
        ),
        RuralPillar(
            number = 6,
            tag = BilingualText("Supply Chain", "आपूर्ति श्रृंखला"),
            title = BilingualText("Agriculture & Raw Material Banking", "कृषि एवं कच्चा माल बैंकिंग"),
            summary = BilingualText(
                "Linking farmers with rural enterprises through village raw-material inventory, stock alerts, and fair sourcing.",
                "ग्राम-स्तरीय कच्चा माल भंडारण और उचित खरीद के माध्यम से किसानों को उद्यमों से जोड़ना।",
            ),
        ),
        RuralPillar(
            number = 7,
            tag = BilingualText("Agri Resilience", "कृषि संरक्षण"),
            title = BilingualText("Seed Bank & Beej Bhandaran", "सीड बैंक एवं बीज भंडारण"),
            summary = BilingualText(
                "Community seed preservation for heritage millets & oilseeds, storage tracking, and seasonal distribution to farmers.",
                "पारंपरिक अनाज व तिलहन बीजों का सामुदायिक संरक्षण और किसानों को मौसमी बीज वितरण।",
            ),
        ),
        RuralPillar(
            number = 8,
            tag = BilingualText("Direct Commerce", "सीधा व्यापार"),
            title = BilingualText("Rural Marketplace", "ग्रामीण बाज़ार"),
            summary = BilingualText(
                "Verified multi-vendor marketplace connecting Hazaribagh SHGs directly to buyers with transparent Didi payout tracking.",
                "हज़ारीबाग के SHG समूहों को पारदर्शी दीदी भुगतान के साथ सीधे खरीदारों से जोड़ने वाला बाज़ार।",
            ),
        ),
        RuralPillar(
            number = 9,
            tag = BilingualText("Fulfilment", "वितरण व्यवस्था"),
            title = BilingualText("Logistics & Market Connectivity", "लॉजिस्टिक्स एवं बाज़ार संपर्क"),
            summary = BilingualText(
                "Village pickup points, route consolidation, and courier dispatch for reliable pan-India parcel delivery.",
                "गाँव संग्रह केंद्र और पूरे भारत में विश्वसनीय पार्सल डिलीवरी के लिए लॉजिस्टिक्स संपर्क।",
            ),
        ),
        RuralPillar(
            number = 10,
            tag = BilingualText("Traceability", "गुणवत्ता पहचान"),
            title = BilingualText("Product Quality & Batch Traceability", "उत्पाद गुणवत्ता एवं बैच ट्रेसबिलिटी"),
            summary = BilingualText(
                "Batch metadata displaying verified producer, manufacturing date, expiry, and FSSAI details without misleading claims.",
                "बैच विवरण द्वारा निर्माता, निर्माण तिथि, एक्सपायरी और FSSAI जानकारी की पारदर्शी प्रस्तुति।",
            ),
        ),
        RuralPillar(
            number = 11,
            tag = BilingualText("Community Support", "सामुदायिक कल्याण"),
            title = BilingualText("Education & Social Welfare", "शिक्षा एवं सामाजिक कल्याण"),
            summary = BilingualText(
                "Proposed community awareness camps, digital literacy, and educational support modules tracked by village coordinators.",
                "प्रस्तावित सामुदायिक जागरूकता शिविर, डिजिटल साक्षरता और शिक्षा सहायता गतिविधियाँ।",
            ),
        ),
        RuralPillar(
            number = 12,
            tag = BilingualText("Facilitation", "योजना सहायता"),
            title = BilingualText("Government Scheme Awareness", "सरकारी योजनाओं की जागरूकता"),
            summary = BilingualText(
                "Informational guidance on public welfare and SHG enterprise schemes subject to official government guidelines.",
                "आधिकारिक सरकारी दिशानिर्देशों के अधीन जन-कल्याण और उद्यम योजनाओं की जानकारी।",
            ),
        ),
        RuralPillar(
            number = 13,
            tag = BilingualText("Collaboration", "साझेदारी"),
            title = BilingualText("Institutional & CSR Partnerships", "संस्थागत एवं CSR साझेदारी"),
            summary = BilingualText(
                "Framework for future collaboration with development institutions once formal legal registration is completed.",
                "औपचारिक कानूनी पंजीकरण पूर्ण होने के पश्चात विकास संस्थानों और CSR साझेदारों के साथ सहयोग।",
            ),
        ),
    )
}
