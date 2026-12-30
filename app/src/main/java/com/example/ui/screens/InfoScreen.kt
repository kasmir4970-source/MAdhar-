package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.OpenInNew
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.BuildConfig
import com.example.R
import com.example.data.AppLanguage
import com.example.data.AppThemeMode
import com.example.data.DocumentCatalog
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.text.style.TextAlign
import com.example.ui.components.IndependentDisclaimerBanner
import com.example.ui.components.LanguageTogglePill
import com.example.ui.components.copyUrlToClipboard
import com.example.ui.components.dialHelpline
import com.example.ui.components.openOfficialUrl

@Composable
fun InfoScreen(
    language: AppLanguage,
    themeMode: AppThemeMode,
    onToggleLanguage: () -> Unit,
    onSelectThemeMode: (AppThemeMode) -> Unit,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    val allPortals = DocumentCatalog.allGuides.flatMap { guide ->
        guide.portalLinks.map { link -> guide.shortTitle.get(language) to link }
    }.distinctBy { it.second.url }

    Column(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 760.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (language == AppLanguage.BENGALI) "পোর্টাল ও তথ্য" else "Portals & Info",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = if (language == AppLanguage.BENGALI) {
                        "সব অফিসিয়াল লিংক, হেল্পলাইন ও ডিসক্লেইমার"
                    } else {
                        "Official links, helplines & disclaimer"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            LanguageTogglePill(language = language, onToggle = onToggleLanguage)
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item(key = "appearance_card") {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.DarkMode,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = if (language == AppLanguage.BENGALI) "অ্যাপের থিম" else "Appearance",
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            val modes = listOf(
                                AppThemeMode.SYSTEM to (if (language == AppLanguage.BENGALI) "সিস্টেম" else "System"),
                                AppThemeMode.LIGHT to (if (language == AppLanguage.BENGALI) "লাইট" else "Light"),
                                AppThemeMode.DARK to (if (language == AppLanguage.BENGALI) "ডার্ক" else "Dark")
                            )
                            modes.forEach { (mode, label) ->
                                val selected = mode == themeMode
                                FilterChip(
                                    selected = selected,
                                    onClick = { onSelectThemeMode(mode) },
                                    label = { Text(label, maxLines = 1) },
                                    shape = CircleShape,
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                    ),
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("theme_mode_${mode.code}")
                                )
                            }
                        }
                    }
                }
            }

            item(key = "disclaimer_full") {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        IndependentDisclaimerBanner(language = language)
                        Text(
                            text = if (language == AppLanguage.BENGALI) {
                                "নথি সহায়তা কোনো সরকারি সংস্থা বা মন্ত্রণালয়ের সাথে যুক্ত নয় এবং এটি কোনো কার্ড বা পরিচয়পত্র তৈরি করে না। এখানে থাকা সব লিংক ভারতের সংশ্লিষ্ট সরকারি দপ্তর বা অনুমোদিত সংস্থার (.gov.in / অফিসিয়াল) ওয়েবসাইট—যা সরাসরি আপনার ব্রাউজারে খোলে। এই অ্যাপ কোনো ব্যক্তিগত তথ্য, আধার নম্বর বা OTP সংগ্রহ করে না।"
                            } else {
                                "Nothi Sahayata is NOT affiliated with, endorsed by, or representing any government entity, and does not generate any ID cards. All links direct you to official Indian government or authorized agency websites in your device browser. This app never collects personal ID numbers, documents, or OTPs."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            item(key = "safety_tips") {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Shield,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = if (language == AppLanguage.BENGALI) {
                                    "অনলাইন নিরাপত্তা পরামর্শ"
                                } else {
                                    "Online Safety Tips"
                                },
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                        SafetyBullet(
                            text = if (language == AppLanguage.BENGALI) {
                                "তথ্য দেওয়ার আগে ব্রাউজারে https:// ও .gov.in ডোমেইন যাচাই করুন।"
                            } else {
                                "Always verify https:// and .gov.in in your browser before entering details."
                            }
                        )
                        SafetyBullet(
                            text = if (language == AppLanguage.BENGALI) {
                                "ফোন, SMS বা WhatsApp-এ কাউকে কখনো OTP বা ব্যাংক পিন জানাবেন না।"
                            } else {
                                "Never share OTPs or bank PINs over phone, SMS, or messaging apps."
                            }
                        )
                        SafetyBullet(
                            text = if (language == AppLanguage.BENGALI) {
                                "সকল আবেদন ও পেমেন্ট কেবল অফিসিয়াল পোর্টালেই সম্পন্ন করুন।"
                            } else {
                                "Complete applications and payments only on official portals."
                            }
                        )
                    }
                }
            }

            item(key = "helplines_header") {
                Text(
                    text = if (language == AppLanguage.BENGALI) {
                        "অফিসিয়াল হেল্পলাইন নম্বর"
                    } else {
                        "Official Helplines"
                    },
                    style = MaterialTheme.typography.titleMedium
                )
            }

            item(key = "helplines_card") {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        DocumentCatalog.helplines.forEachIndexed { idx, h ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = h.service.get(language),
                                        style = MaterialTheme.typography.titleSmall
                                    )
                                    Text(
                                        text = h.note.get(language),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Text(
                                    text = h.number,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                IconButton(
                                    onClick = { dialHelpline(context, h.number, onShowMessage) },
                                    modifier = Modifier.testTag("info_helpline_${idx}")
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Call,
                                        contentDescription = "${h.service.get(language)} ${h.number}",
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            if (idx < DocumentCatalog.helplines.lastIndex) {
                                HorizontalDivider(
                                    modifier = Modifier.padding(horizontal = 16.dp),
                                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)
                                )
                            }
                        }
                    }
                }
            }

            item(key = "directory_header") {
                Text(
                    text = if (language == AppLanguage.BENGALI) {
                        "সব ওয়েবসাইট লিংক তালিকা (${allPortals.size})"
                    } else {
                        "All Official Portal Links (${allPortals.size})"
                    },
                    style = MaterialTheme.typography.titleMedium
                )
            }

            items(
                items = allPortals,
                key = { it.second.url }
            ) { (docLabel, link) ->
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 14.dp, end = 4.dp, top = 8.dp, bottom = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.VerifiedUser,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 10.dp)
                        ) {
                            Text(
                                text = "$docLabel · ${link.label.get(language)}",
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(
                                text = link.domain,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        IconButton(
                            onClick = {
                                copyUrlToClipboard(context, link.url)
                                onShowMessage(
                                    if (language == AppLanguage.BENGALI) {
                                        "কপি হয়েছে: ${link.domain}"
                                    } else {
                                        "Copied: ${link.domain}"
                                    }
                                )
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.ContentCopy,
                                contentDescription = stringResource(R.string.cd_copy_link),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        IconButton(
                            onClick = { openOfficialUrl(context, link.url, onShowMessage) }
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Outlined.OpenInNew,
                                contentDescription = stringResource(R.string.cd_open_link),
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }

            item(key = "footer_space") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = if (language == AppLanguage.BENGALI) {
                            "নথি সহায়তা · সংস্করণ ${BuildConfig.VERSION_NAME}"
                        } else {
                            "Nothi Sahayata · Version ${BuildConfig.VERSION_NAME}"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun SafetyBullet(text: String) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = "•",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}
