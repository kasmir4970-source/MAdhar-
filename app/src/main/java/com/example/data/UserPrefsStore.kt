package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.userPrefsDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "nothi_sahayata_prefs"
)

data class UserPrefsState(
    val language: AppLanguage = AppLanguage.BENGALI,
    val themeMode: AppThemeMode = AppThemeMode.SYSTEM,
    val bookmarkedIds: Set<String> = emptySet(),
    val checkedDocItems: Set<String> = emptySet(),
    val recentIds: List<String> = emptyList()
)

class UserPrefsStore(private val context: Context) {
    private object Keys {
        val LANGUAGE = stringPreferencesKey("app_language")
        val THEME_MODE = stringPreferencesKey("app_theme_mode")
        val BOOKMARKS = stringSetPreferencesKey("bookmarked_guides")
        val CHECKED_DOCS = stringSetPreferencesKey("checked_doc_items")
        val RECENT_IDS = stringPreferencesKey("recent_guide_ids")
    }

    val prefsFlow: Flow<UserPrefsState> = context.userPrefsDataStore.data.map { prefs ->
        val langCode = prefs[Keys.LANGUAGE] ?: AppLanguage.BENGALI.code
        val language = if (langCode == AppLanguage.ENGLISH.code) AppLanguage.ENGLISH else AppLanguage.BENGALI
        val themeCode = prefs[Keys.THEME_MODE] ?: AppThemeMode.SYSTEM.code
        val themeMode = AppThemeMode.entries.firstOrNull { it.code == themeCode } ?: AppThemeMode.SYSTEM
        val recentRaw = prefs[Keys.RECENT_IDS].orEmpty()
        val recentList = if (recentRaw.isBlank()) emptyList() else recentRaw.split(",").filter { it.isNotBlank() }

        UserPrefsState(
            language = language,
            themeMode = themeMode,
            bookmarkedIds = prefs[Keys.BOOKMARKS] ?: emptySet(),
            checkedDocItems = prefs[Keys.CHECKED_DOCS] ?: emptySet(),
            recentIds = recentList
        )
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.userPrefsDataStore.edit { prefs ->
            prefs[Keys.LANGUAGE] = language.code
        }
    }

    suspend fun setThemeMode(themeMode: AppThemeMode) {
        context.userPrefsDataStore.edit { prefs ->
            prefs[Keys.THEME_MODE] = themeMode.code
        }
    }

    suspend fun recordRecent(guideId: String) {
        context.userPrefsDataStore.edit { prefs ->
            val current = prefs[Keys.RECENT_IDS].orEmpty()
                .split(",")
                .filter { it.isNotBlank() && it != guideId }
            val updated = (listOf(guideId) + current).take(5)
            prefs[Keys.RECENT_IDS] = updated.joinToString(",")
        }
    }

    suspend fun toggleBookmark(guideId: String) {
        context.userPrefsDataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKS] ?: emptySet()
            prefs[Keys.BOOKMARKS] = if (guideId in current) current - guideId else current + guideId
        }
    }

    suspend fun toggleChecklistItem(itemKey: String) {
        context.userPrefsDataStore.edit { prefs ->
            val current = prefs[Keys.CHECKED_DOCS] ?: emptySet()
            prefs[Keys.CHECKED_DOCS] = if (itemKey in current) current - itemKey else current + itemKey
        }
    }

    suspend fun clearChecklistForGuide(guideId: String) {
        context.userPrefsDataStore.edit { prefs ->
            val prefix = "${guideId}::"
            val current = prefs[Keys.CHECKED_DOCS] ?: emptySet()
            prefs[Keys.CHECKED_DOCS] = current.filterNot { it.startsWith(prefix) }.toSet()
        }
    }
}
