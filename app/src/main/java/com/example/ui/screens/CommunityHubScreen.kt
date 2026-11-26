package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.model.AppLanguage
import com.example.model.ParticipationType
import com.example.ui.viewmodel.PihuUiState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CommunityHubScreen(
    uiState: PihuUiState,
    onSubmitApplication: (ParticipationType, String, String, String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val lang = uiState.language
    var expandedPillar by remember { mutableStateOf<Int?>(1) }
    var selectedType by remember { mutableStateOf(ParticipationType.MEMBERSHIP) }
    var applicantName by remember { mutableStateOf("") }
    var mobile by remember { mutableStateOf("") }
    var villageOrBlock by remember { mutableStateOf("") }
    var consentChecked by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        // Part N Organisational Transparency & Legal Stage Card
        item {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.75f),
                ),
                shape = RoundedCornerShape(16.dp),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Info,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.size(18.dp),
                            )
                            Text(
                                text = if (lang == AppLanguage.HI) "प्रस्तावित पहल • हज़ारीबाग" else "PIHU • Proposed Initiative",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                            )
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.onSurface,
                            shape = CircleShape,
                        ) {
                            Text(
                                text = "PILOT",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.surface,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                            )
                        }
                    }

                    Text(
                        text = if (lang == AppLanguage.HI) {
                            "पीहू (Pan India Helping Unit) हज़ारीबाग, झारखंड में ग्रामीण महिलाओं, VMG और SHG उद्यमियों को जोड़ने की प्रस्तावित पहल है। कानूनी पंजीकरण व 80G स्वीकृति पूर्ण होने तक ऑनलाइन दान संग्रह बंद रखा गया है।"
                        } else {
                            "PIHU (Pan India Helping Unit) is a proposed rural development & SHG commerce pilot in Hazaribagh, Jharkhand. Online donations and 80G claims remain disabled until formal legal & banking registration is completed."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                    )
                }
            }
        }

        // Gated Donations Notice (Part N)
        item {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                ),
                shape = RoundedCornerShape(14.dp),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surfaceContainerHigh),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Lock,
                            contentDescription = "Donations locked",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (lang == AppLanguage.HI) {
                                "दान व 80G रसीदें (पंजीकरण तक निष्क्रिय)"
                            } else {
                                "Donations & 80G Receipts (Locked)"
                            },
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = if (lang == AppLanguage.HI) {
                                "कानूनी व बैंक अनुपालन के बाद ही चालू किया जाएगा।"
                            } else {
                                "Unlocks automatically after entity registration & banking approvals."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }

        // Participation & Registration Interest Form
        item {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                shape = RoundedCornerShape(16.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Text(
                        text = if (lang == AppLanguage.HI) {
                            "पीहू से जुड़ें (आवेदन पोर्टल)"
                        } else {
                            "Join PIHU Ecosystem"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = if (lang == AppLanguage.HI) {
                            "आवेदन पर तुरंत संदर्भ संख्या मिलेगी। आधिकारिक सदस्य आईडी प्रशासनिक जांच के बाद जारी होती है।"
                        } else {
                            "Receive an instant Application Reference. Official Member IDs are issued only after verification."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        ParticipationType.entries.forEach { type ->
                            FilterChip(
                                selected = selectedType == type,
                                onClick = { selectedType = type },
                                label = { Text(type.title.get(lang), style = MaterialTheme.typography.labelMedium) },
                            )
                        }
                    }

                    OutlinedTextField(
                        value = applicantName,
                        onValueChange = { applicantName = it },
                        label = { Text(if (lang == AppLanguage.HI) "पूरा नाम / SHG नाम" else "Full Name / SHG Name") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("form_name_input"),
                    )

                    OutlinedTextField(
                        value = mobile,
                        onValueChange = { mobile = it.filter { ch -> ch.isDigit() }.take(10) },
                        label = { Text(if (lang == AppLanguage.HI) "मोबाइल नंबर (10 अंक)" else "Mobile Number (10 digits)") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("form_mobile_input"),
                    )

                    OutlinedTextField(
                        value = villageOrBlock,
                        onValueChange = { villageOrBlock = it },
                        label = { Text(if (lang == AppLanguage.HI) "गाँव / प्रखंड / जिला" else "Village / Block / District") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("form_village_input"),
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { consentChecked = !consentChecked },
                    ) {
                        Checkbox(
                            checked = consentChecked,
                            onCheckedChange = { consentChecked = it },
                            modifier = Modifier.testTag("form_consent_checkbox"),
                        )
                        Text(
                            text = if (lang == AppLanguage.HI) {
                                "सहमति: आधार अनिवार्य नहीं है; केवल आवेदन समीक्षा हेतु विवरण सहेजें।"
                            } else {
                                "I consent to store my details for review (Aadhaar is NOT required)."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }

                    val canSubmit = applicantName.isNotBlank() && mobile.length == 10 && consentChecked
                    Button(
                        onClick = {
                            onSubmitApplication(selectedType, applicantName, mobile, villageOrBlock.ifBlank { "Hazaribagh" })
                            applicantName = ""
                            mobile = ""
                            villageOrBlock = ""
                            consentChecked = false
                        },
                        enabled = canSubmit,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("submit_application_button"),
                    ) {
                        Text(
                            text = if (lang == AppLanguage.HI) "आवेदन जमा करें" else "Submit Application",
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
            }
        }

        // Section Header for 13 PIHU Rural Pillars
        item {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = if (lang == AppLanguage.HI) {
                    "पीहू के 13 ग्रामीण विकास स्तंभ"
                } else {
                    "13 Integrated Rural Pillars"
                },
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
        }

        items(uiState.ruralPillars, key = { it.number }) { pillar ->
            val isExpanded = expandedPillar == pillar.number
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                ),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        expandedPillar = if (isExpanded) null else pillar.number
                    },
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(3.dp),
                        ) {
                            Text(
                                text = pillar.tag.get(lang).uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                            )
                            Text(
                                text = "${pillar.number}. ${pillar.title.get(lang)}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                        Icon(
                            imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                            contentDescription = null,
                        )
                    }

                    AnimatedVisibility(visible = isExpanded) {
                        Text(
                            text = pillar.summary.get(lang),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 8.dp),
                        )
                    }
                }
            }
        }
    }
}
