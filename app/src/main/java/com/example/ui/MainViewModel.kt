package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppLanguage
import com.example.data.AppThemeMode
import com.example.data.DocCategory
import com.example.data.DocumentCatalog
import com.example.data.DocumentGuide
import com.example.data.UserPrefsState
import com.example.data.UserPrefsStore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class AppTab {
    HOME,
    SAVED,
    INFO
}

data class MainUiState(
    val language: AppLanguage = AppLanguage.BENGALI,
    val themeMode: AppThemeMode = AppThemeMode.SYSTEM,
    val selectedTab: AppTab = AppTab.HOME,
    val selectedCategory: DocCategory = DocCategory.ALL,
    val searchQuery: String = "",
    val isSearchActive: Boolean = false,
    val activeGuideId: String? = null,
    val allGuides: List<DocumentGuide> = DocumentCatalog.allGuides,
    val filteredGuides: List<DocumentGuide> = DocumentCatalog.allGuides,
    val categoryCounts: Map<DocCategory, Int> = emptyMap(),
    val bookmarkedIds: Set<String> = emptySet(),
    val checkedDocItems: Set<String> = emptySet(),
    val recentIds: List<String> = emptyList()
) {
    val activeGuide: DocumentGuide?
        get() = activeGuideId?.let { id -> allGuides.firstOrNull { it.id == id } }

    val savedGuides: List<DocumentGuide>
        get() = allGuides.filter { it.id in bookmarkedIds }

    val recentGuides: List<DocumentGuide>
        get() = recentIds.mapNotNull { id -> allGuides.firstOrNull { it.id == id } }
}

private data class NavFilterState(
    val selectedTab: AppTab = AppTab.HOME,
    val selectedCategory: DocCategory = DocCategory.ALL,
    val searchQuery: String = "",
    val isSearchActive: Boolean = false,
    val activeGuideId: String? = null
)

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val prefsStore = UserPrefsStore(application.applicationContext)
    private val navFilterFlow = MutableStateFlow(NavFilterState())

    private val categoryCounts: Map<DocCategory, Int> = buildMap {
        put(DocCategory.ALL, DocumentCatalog.allGuides.size)
        DocCategory.entries
            .filter { it != DocCategory.ALL }
            .forEach { cat ->
                put(cat, DocumentCatalog.allGuides.count { it.category == cat })
            }
    }

    val uiState: StateFlow<MainUiState> = combine(
        prefsStore.prefsFlow,
        navFilterFlow
    ) { prefs: UserPrefsState, nav: NavFilterState ->
        val filtered = DocumentCatalog.allGuides.filter { guide ->
            val matchesCategory = nav.selectedCategory == DocCategory.ALL ||
                guide.category == nav.selectedCategory
            val q = nav.searchQuery.trim().lowercase()
            val matchesQuery = q.isEmpty() ||
                guide.title.bn.lowercase().contains(q) ||
                guide.title.en.lowercase().contains(q) ||
                guide.shortTitle.bn.lowercase().contains(q) ||
                guide.shortTitle.en.lowercase().contains(q) ||
                guide.authority.bn.lowercase().contains(q) ||
                guide.authority.en.lowercase().contains(q) ||
                guide.summary.bn.lowercase().contains(q) ||
                guide.summary.en.lowercase().contains(q) ||
                guide.portalLinks.any { it.domain.lowercase().contains(q) }
            matchesCategory && matchesQuery
        }

        MainUiState(
            language = prefs.language,
            themeMode = prefs.themeMode,
            selectedTab = nav.selectedTab,
            selectedCategory = nav.selectedCategory,
            searchQuery = nav.searchQuery,
            isSearchActive = nav.isSearchActive,
            activeGuideId = nav.activeGuideId,
            allGuides = DocumentCatalog.allGuides,
            filteredGuides = filtered,
            categoryCounts = categoryCounts,
            bookmarkedIds = prefs.bookmarkedIds,
            checkedDocItems = prefs.checkedDocItems,
            recentIds = prefs.recentIds
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MainUiState(categoryCounts = categoryCounts)
    )

    fun selectTab(tab: AppTab) {
        navFilterFlow.value = navFilterFlow.value.copy(
            selectedTab = tab,
            activeGuideId = null
        )
    }

    fun selectCategory(category: DocCategory) {
        navFilterFlow.value = navFilterFlow.value.copy(selectedCategory = category)
    }

    fun setSearchActive(active: Boolean) {
        navFilterFlow.value = navFilterFlow.value.copy(
            isSearchActive = active,
            searchQuery = if (active) navFilterFlow.value.searchQuery else ""
        )
    }

    fun updateSearchQuery(query: String) {
        navFilterFlow.value = navFilterFlow.value.copy(searchQuery = query)
    }

    fun openGuide(guideId: String) {
        navFilterFlow.value = navFilterFlow.value.copy(activeGuideId = guideId)
        viewModelScope.launch { prefsStore.recordRecent(guideId) }
    }

    fun closeGuide() {
        navFilterFlow.value = navFilterFlow.value.copy(activeGuideId = null)
    }

    fun toggleLanguage() {
        val next = if (uiState.value.language == AppLanguage.BENGALI) {
            AppLanguage.ENGLISH
        } else {
            AppLanguage.BENGALI
        }
        viewModelScope.launch { prefsStore.setLanguage(next) }
    }

    fun setThemeMode(mode: AppThemeMode) {
        viewModelScope.launch { prefsStore.setThemeMode(mode) }
    }

    fun toggleBookmark(guideId: String) {
        viewModelScope.launch { prefsStore.toggleBookmark(guideId) }
    }

    fun toggleChecklistItem(guideId: String, docIndex: Int) {
        val key = "${guideId}::$docIndex"
        viewModelScope.launch { prefsStore.toggleChecklistItem(key) }
    }

    fun clearChecklistForGuide(guideId: String) {
        viewModelScope.launch { prefsStore.clearChecklistForGuide(guideId) }
    }
}
