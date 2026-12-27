package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.AppLanguage
import com.example.data.DocCategory
import com.example.data.DocumentGuide
import com.example.ui.MainUiState
import com.example.ui.components.CategoryFilterStrip
import com.example.ui.components.DocumentGuideCard
import com.example.ui.components.IndependentDisclaimerBanner
import com.example.ui.components.LanguageTogglePill
import com.example.ui.components.openOfficialUrl

@Composable
fun HomeScreen(
    uiState: MainUiState,
    onSelectCategory: (DocCategory) -> Unit,
    onToggleSearch: (Boolean) -> Unit,
    onUpdateQuery: (String) -> Unit,
    onToggleLanguage: () -> Unit,
    onOpenGuide: (DocumentGuide) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onOpenInfoTab: () -> Unit,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val lang = uiState.language

    Column(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 760.dp)
    ) {
        // Editorial top bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 8.dp, top = 12.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (lang == AppLanguage.BENGALI) "নথি সহায়তা" else "Nothi Sahayata",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = if (lang == AppLanguage.BENGALI) {
                        "ভারতের অফিসিয়াল ডকুমেন্ট পোর্টাল গাইড"
                    } else {
                        "Indian Official Document Portal Guide"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            LanguageTogglePill(
                language = lang,
                onToggle = onToggleLanguage
            )

            IconButton(
                onClick = { onToggleSearch(!uiState.isSearchActive) },
                modifier = Modifier.testTag("home_search_toggle_button")
            ) {
                Icon(
                    imageVector = if (uiState.isSearchActive) Icons.Outlined.Close else Icons.Outlined.Search,
                    contentDescription = stringResource(
                        if (uiState.isSearchActive) R.string.cd_clear_search else R.string.cd_search
                    ),
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        AnimatedVisibility(
            visible = uiState.isSearchActive,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = onUpdateQuery,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp)
                    .testTag("home_search_input"),
                placeholder = {
                    Text(
                        text = if (lang == AppLanguage.BENGALI) {
                            "আধার, প্যান, পাসপোর্ট, রেশন বা লিংক খুঁজুন..."
                        } else {
                            "Search Aadhaar, PAN, Passport, Ration..."
                        },
                        style = MaterialTheme.typography.bodyMedium
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Search,
                        contentDescription = null
                    )
                },
                trailingIcon = {
                    if (uiState.searchQuery.isNotEmpty()) {
                        IconButton(onClick = { onUpdateQuery("") }) {
                            Icon(
                                imageVector = Icons.Outlined.Close,
                                contentDescription = stringResource(R.string.cd_clear_search)
                            )
                        }
                    }
                },
                singleLine = true,
                shape = CircleShape,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                )
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(top = 6.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (!uiState.isSearchActive) {
                item(key = "hero_banner") {
                    HeroGuideBanner(
                        language = lang,
                        totalGuides = uiState.allGuides.size,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }

                item(key = "disclaimer_banner") {
                    IndependentDisclaimerBanner(
                        language = lang,
                        onReadMore = onOpenInfoTab,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }

            item(key = "category_strip") {
                CategoryFilterStrip(
                    selectedCategory = uiState.selectedCategory,
                    language = lang,
                    onSelectCategory = onSelectCategory
                )
            }

            item(key = "section_header") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 2.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (lang == AppLanguage.BENGALI) {
                            "${uiState.selectedCategory.label.get(lang)} ডকুমেন্ট"
                        } else {
                            "${uiState.selectedCategory.label.get(lang)} Documents"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = if (lang == AppLanguage.BENGALI) {
                            "${uiState.filteredGuides.size}টি গাইড"
                        } else {
                            "${uiState.filteredGuides.size} guides"
                        },
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (uiState.filteredGuides.isEmpty()) {
                item(key = "empty_search") {
                    EmptySearchState(
                        language = lang,
                        onReset = {
                            onSelectCategory(DocCategory.ALL)
                            onUpdateQuery("")
                        },
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 32.dp)
                    )
                }
            } else {
                items(
                    items = uiState.filteredGuides,
                    key = { it.id }
                ) { guide ->
                    val prefix = "${guide.id}::"
                    val checkedCount = uiState.checkedDocItems.count { it.startsWith(prefix) }
                    DocumentGuideCard(
                        guide = guide,
                        language = lang,
                        isBookmarked = guide.id in uiState.bookmarkedIds,
                        checkedCount = checkedCount,
                        onCardClick = { onOpenGuide(guide) },
                        onToggleBookmark = { onToggleBookmark(guide.id) },
                        onOpenPrimaryLink = {
                            val url = guide.portalLinks.firstOrNull()?.url ?: return@DocumentGuideCard
                            openOfficialUrl(context, url, onShowMessage)
                        },
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun HeroGuideBanner(
    language: AppLanguage,
    totalGuides: Int,
    modifier: Modifier = Modifier
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_guide_hero_1798378025690)
    } else {
        null
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(16f / 7.8f)
            .clip(RoundedCornerShape(22.dp))
    ) {
        AsyncImage(
            model = R.drawable.img_guide_hero_1798378025690,
            contentDescription = stringResource(R.string.cd_hero_banner),
            placeholder = previewPainter,
            error = previewPainter,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.94f),
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.72f),
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.secondary
            ) {
                Text(
                    text = if (language == AppLanguage.BENGALI) {
                        "$totalGuides+ অফিসিয়াল লিংক"
                    } else {
                        "$totalGuides+ Official Links"
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSecondary,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = if (language == AppLanguage.BENGALI) {
                    "সব সরকারি কার্ড ও নথির\nসহজ গাইড এক জায়গায়"
                } else {
                    "Official document portals\n& guides in one place"
                },
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.fillMaxWidth(0.72f)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = if (language == AppLanguage.BENGALI) {
                    "লিংক, প্রয়োজনীয় কাগজ ও ধাপে ধাপে নিয়ম"
                } else {
                    "Verified links, checklists & steps"
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f),
                modifier = Modifier.fillMaxWidth(0.72f)
            )
        }
    }
}

@Composable
private fun EmptySearchState(
    language: AppLanguage,
    onReset: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = Icons.Outlined.SearchOff,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(48.dp)
        )
        Text(
            text = if (language == AppLanguage.BENGALI) {
                "কোনো ডকুমেন্ট গাইড পাওয়া যায়নি"
            } else {
                "No document guides found"
            },
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Center
        )
        Text(
            text = if (language == AppLanguage.BENGALI) {
                "অন্য কোনো নাম লিখে খুঁজুন বা সব ক্যাটাগরি দেখুন।"
            } else {
                "Try another keyword or clear your filters."
            },
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
        TextButton(onClick = onReset) {
            Text(if (language == AppLanguage.BENGALI) "সবগুলো দেখুন" else "Show all")
        }
    }
}
