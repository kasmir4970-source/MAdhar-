package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkAdded
import androidx.compose.material.icons.outlined.Checklist
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.AppLanguage
import com.example.data.DocumentGuide
import com.example.data.iconForDocument
import com.example.ui.MainUiState
import com.example.ui.components.DocumentGuideCard
import com.example.ui.components.LanguageTogglePill
import com.example.ui.components.openOfficialUrl

@Composable
fun SavedScreen(
    uiState: MainUiState,
    onToggleLanguage: () -> Unit,
    onOpenGuide: (DocumentGuide) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onExploreHome: () -> Unit,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val lang = uiState.language

    // Guides where the user has checked off at least one document item
    val activeChecklists = uiState.allGuides.mapNotNull { guide ->
        val prefix = "${guide.id}::"
        val done = uiState.checkedDocItems.count { it.startsWith(prefix) }
        if (done > 0) guide to done else null
    }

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
                    text = if (lang == AppLanguage.BENGALI) "সংরক্ষিত ও চেকলিস্ট" else "Saved & Checklists",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = if (lang == AppLanguage.BENGALI) {
                        "আপনার বুকমার্ক করা গাইড ও প্রস্তুতির তালিকা"
                    } else {
                        "Your bookmarked guides & document prep progress"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            LanguageTogglePill(language = lang, onToggle = onToggleLanguage)
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (activeChecklists.isNotEmpty()) {
                item(key = "checklist_header") {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Checklist,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = if (lang == AppLanguage.BENGALI) {
                                "কাগজপত্র প্রস্তুতির অগ্রগতি"
                            } else {
                                "Document Preparation Progress"
                            },
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }

                items(
                    items = activeChecklists,
                    key = { "chk_${it.first.id}" }
                ) { (guide, done) ->
                    val total = guide.requiredDocs.size
                    val progress = if (total > 0) done.toFloat() / total else 0f
                    Surface(
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(MaterialTheme.shapes.medium)
                            .clickable { onOpenGuide(guide) }
                            .testTag("saved_checklist_${guide.id}")
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(guide.category.accent.copy(alpha = 0.14f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = iconForDocument(guide.iconKey),
                                    contentDescription = null,
                                    tint = guide.category.accent,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = guide.shortTitle.get(lang),
                                        style = MaterialTheme.typography.titleSmall
                                    )
                                    Text(
                                        text = "$done/$total",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                LinearProgressIndicator(
                                    progress = { progress },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                        .clip(CircleShape),
                                    color = guide.category.accent,
                                    trackColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                                    strokeCap = StrokeCap.Round
                                )
                            }
                        }
                    }
                }
            }

            item(key = "bookmarks_header") {
                Text(
                    text = if (lang == AppLanguage.BENGALI) {
                        "সংরক্ষিত গাইড (${uiState.savedGuides.size})"
                    } else {
                        "Bookmarked Guides (${uiState.savedGuides.size})"
                    },
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            if (uiState.savedGuides.isEmpty()) {
                item(key = "empty_saved") {
                    Surface(
                        shape = MaterialTheme.shapes.large,
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 24.dp, vertical = 32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.BookmarkAdded,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(44.dp)
                            )
                            Text(
                                text = if (lang == AppLanguage.BENGALI) {
                                    "এখনো কোনো গাইড সংরক্ষণ করেননি"
                                } else {
                                    "No saved guides yet"
                                },
                                style = MaterialTheme.typography.titleMedium,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = if (lang == AppLanguage.BENGALI) {
                                    "দরকারি কার্ডের গাইডে বুকমার্ক আইকনে ট্যাপ করে এখানে দ্রুত ফিরে আসার জন্য রেখে দিন।"
                                } else {
                                    "Tap the bookmark icon on any guide card to keep quick links right here."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                            Button(
                                onClick = onExploreHome,
                                modifier = Modifier.testTag("saved_explore_button")
                            ) {
                                Text(if (lang == AppLanguage.BENGALI) "গাইড দেখুন" else "Browse Guides")
                            }
                        }
                    }
                }
            } else {
                items(
                    items = uiState.savedGuides,
                    key = { "bm_${it.id}" }
                ) { guide ->
                    val prefix = "${guide.id}::"
                    val checkedCount = uiState.checkedDocItems.count { it.startsWith(prefix) }
                    DocumentGuideCard(
                        guide = guide,
                        language = lang,
                        isBookmarked = true,
                        checkedCount = checkedCount,
                        onCardClick = { onOpenGuide(guide) },
                        onToggleBookmark = { onToggleBookmark(guide.id) },
                        onOpenPrimaryLink = {
                            val url = guide.portalLinks.firstOrNull()?.url ?: return@DocumentGuideCard
                            openOfficialUrl(context, url, onShowMessage)
                        }
                    )
                }
            }
        }
    }
}
