package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CreatorPlaybookData
import com.example.data.TitleAnalysisResult
import com.example.data.local.BhaktiDatabase
import com.example.data.local.UserPreferences
import com.example.data.local.UserPreferencesRepository
import com.example.data.model.BhaktiVideo
import com.example.data.model.ChannelInfo
import com.example.data.repository.BhaktiRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface FeedSyncState {
    data object Idle : FeedSyncState
    data object Loading : FeedSyncState
    data class Success(val count: Int) : FeedSyncState
    data class Error(val message: String) : FeedSyncState
}

data class ChannelScreenUiState(
    val channelInfo: ChannelInfo? = null,
    val videos: List<BhaktiVideo> = emptyList(),
    val selectedCategory: String = "All",
    val searchQuery: String = "",
    val syncState: FeedSyncState = FeedSyncState.Idle
) {
    val categories: List<String> = listOf(
        "All",
        "Aarti & Shorts",
        "Shiva & Philosophy",
        "Sanwariya Seth",
        "Hanuman & Ram",
        "Life & Wisdom"
    )

    val filteredVideos: List<BhaktiVideo>
        get() = videos.filter { video ->
            val categoryMatch = selectedCategory == "All" || video.category == selectedCategory
            val query = searchQuery.trim()
            val queryMatch = query.isEmpty() ||
                video.title.contains(query, ignoreCase = true) ||
                video.description.contains(query, ignoreCase = true) ||
                video.category.contains(query, ignoreCase = true)
            categoryMatch && queryMatch
        }
}

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val database = BhaktiDatabase.getInstance(application)
    private val repository = BhaktiRepository(database.bhaktiDao())
    private val preferencesRepo = UserPreferencesRepository(application)

    private val selectedCategory = MutableStateFlow("All")
    private val searchQuery = MutableStateFlow("")
    private val syncState = MutableStateFlow<FeedSyncState>(FeedSyncState.Idle)

    private val _titleDraft = MutableStateFlow("A Divine Moment of Serenity Ganesh Aarti")
    val titleDraft: StateFlow<String> = _titleDraft

    val titleAnalysis: StateFlow<TitleAnalysisResult> = _titleDraft
        .combine(MutableStateFlow(Unit)) { draft, _ ->
            CreatorPlaybookData.analyzeTitle(draft)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = CreatorPlaybookData.analyzeTitle(_titleDraft.value)
        )

    val userPreferences: StateFlow<UserPreferences> = preferencesRepo.preferences
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = UserPreferences()
        )

    val channelUiState: StateFlow<ChannelScreenUiState> = combine(
        repository.channelInfo,
        repository.allVideos,
        selectedCategory,
        searchQuery,
        syncState
    ) { info, videos, category, query, sync ->
        ChannelScreenUiState(
            channelInfo = info,
            videos = videos,
            selectedCategory = category,
            searchQuery = query,
            syncState = sync
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ChannelScreenUiState(syncState = FeedSyncState.Loading)
    )

    val bookmarkedVideos: StateFlow<List<BhaktiVideo>> = repository.bookmarkedVideos
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val recentlyWatched: StateFlow<List<BhaktiVideo>> = repository.recentlyWatched
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    init {
        refreshChannelFeed()
    }

    fun refreshChannelFeed() {
        if (syncState.value is FeedSyncState.Loading) return
        viewModelScope.launch {
            syncState.value = FeedSyncState.Loading
            val result = repository.syncChannelFeed()
            syncState.value = result.fold(
                onSuccess = { count -> FeedSyncState.Success(count) },
                onFailure = { error ->
                    FeedSyncState.Error(error.message ?: "Unable to sync YouTube feed")
                }
            )
        }
    }

    fun selectCategory(category: String) {
        selectedCategory.value = category
    }

    fun updateSearchQuery(query: String) {
        searchQuery.value = query
    }

    fun observeVideo(videoId: String): Flow<BhaktiVideo?> = repository.observeVideo(videoId)

    fun toggleBookmark(video: BhaktiVideo) {
        viewModelScope.launch {
            repository.toggleBookmark(video.videoId, video.isBookmarked)
        }
    }

    fun markVideoWatched(videoId: String) {
        viewModelScope.launch {
            repository.markWatched(videoId)
        }
    }

    fun incrementJapa() {
        viewModelScope.launch {
            preferencesRepo.incrementJapa()
        }
    }

    fun resetCurrentMala() {
        viewModelScope.launch {
            preferencesRepo.resetCurrentMala()
        }
    }

    fun selectMantra(mantraId: String) {
        viewModelScope.launch {
            preferencesRepo.selectMantra(mantraId)
        }
    }

    fun togglePlannedTopic(topicId: String) {
        viewModelScope.launch {
            preferencesRepo.togglePlannedTopic(topicId)
        }
    }

    fun updateTitleDraft(draft: String) {
        _titleDraft.value = draft
    }

    fun setThemeMode(mode: String) {
        viewModelScope.launch {
            preferencesRepo.setThemeMode(mode)
        }
    }
}
