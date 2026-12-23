package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bhakti_videos")
data class BhaktiVideo(
    @PrimaryKey val videoId: String,
    val title: String,
    val description: String,
    val publishedIso: String,
    val publishedEpochMillis: Long,
    val thumbnailUrl: String,
    val watchUrl: String,
    val viewCount: Long,
    val category: String,
    val isShort: Boolean,
    val isBookmarked: Boolean = false,
    val lastWatchedAt: Long = 0L,
    val fetchedAt: Long = System.currentTimeMillis()
)
