package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.data.model.BhaktiVideo
import com.example.data.model.ChannelInfo
import kotlinx.coroutines.flow.Flow

@Dao
interface BhaktiDao {
    @Query("SELECT * FROM bhakti_videos ORDER BY publishedEpochMillis DESC")
    fun observeAllVideos(): Flow<List<BhaktiVideo>>

    @Query("SELECT * FROM bhakti_videos WHERE isBookmarked = 1 ORDER BY publishedEpochMillis DESC")
    fun observeBookmarkedVideos(): Flow<List<BhaktiVideo>>

    @Query("SELECT * FROM bhakti_videos WHERE lastWatchedAt > 0 ORDER BY lastWatchedAt DESC LIMIT 10")
    fun observeRecentlyWatched(): Flow<List<BhaktiVideo>>

    @Query("SELECT * FROM bhakti_videos WHERE videoId = :videoId LIMIT 1")
    fun observeVideoById(videoId: String): Flow<BhaktiVideo?>

    @Query("SELECT * FROM bhakti_videos")
    suspend fun getAllVideosOnce(): List<BhaktiVideo>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVideos(videos: List<BhaktiVideo>)

    @Transaction
    suspend fun upsertPreservingUserState(freshVideos: List<BhaktiVideo>) {
        val existingById = getAllVideosOnce().associateBy { it.videoId }
        val merged = freshVideos.map { video ->
            val prev = existingById[video.videoId]
            if (prev != null) {
                video.copy(
                    isBookmarked = prev.isBookmarked,
                    lastWatchedAt = prev.lastWatchedAt
                )
            } else {
                video
            }
        }
        insertVideos(merged)
    }

    @Query("UPDATE bhakti_videos SET isBookmarked = :bookmarked WHERE videoId = :videoId")
    suspend fun setBookmarked(videoId: String, bookmarked: Boolean)

    @Query("UPDATE bhakti_videos SET lastWatchedAt = :timestamp WHERE videoId = :videoId")
    suspend fun markWatched(videoId: String, timestamp: Long)

    @Query("SELECT * FROM channel_info WHERE handle = :handle LIMIT 1")
    fun observeChannelInfo(handle: String = "@indianbhaktidhara"): Flow<ChannelInfo?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertChannelInfo(info: ChannelInfo)
}
