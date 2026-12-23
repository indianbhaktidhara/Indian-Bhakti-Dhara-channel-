package com.example.data.repository

import com.example.data.local.BhaktiDao
import com.example.data.model.BhaktiVideo
import com.example.data.model.ChannelInfo
import com.example.data.remote.YouTubeChannelClient
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull

class BhaktiRepository(
    private val dao: BhaktiDao,
    private val remoteClient: YouTubeChannelClient = YouTubeChannelClient()
) {
    val allVideos: Flow<List<BhaktiVideo>> = dao.observeAllVideos()
    val bookmarkedVideos: Flow<List<BhaktiVideo>> = dao.observeBookmarkedVideos()
    val recentlyWatched: Flow<List<BhaktiVideo>> = dao.observeRecentlyWatched()
    val channelInfo: Flow<ChannelInfo?> = dao.observeChannelInfo()

    fun observeVideo(videoId: String): Flow<BhaktiVideo?> = dao.observeVideoById(videoId)

    suspend fun syncChannelFeed(): Result<Int> {
        val knownChannelId = dao.observeChannelInfo().firstOrNull()?.channelId
        return remoteClient.fetchChannelFeed(knownChannelId).map { syncResult ->
            dao.upsertChannelInfo(syncResult.channelInfo)
            dao.upsertPreservingUserState(syncResult.videos)
            syncResult.videos.size
        }
    }

    suspend fun toggleBookmark(videoId: String, currentlyBookmarked: Boolean) {
        dao.setBookmarked(videoId, !currentlyBookmarked)
    }

    suspend fun markWatched(videoId: String) {
        dao.markWatched(videoId, System.currentTimeMillis())
    }
}
