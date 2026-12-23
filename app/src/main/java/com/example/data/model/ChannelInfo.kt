package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "channel_info")
data class ChannelInfo(
    @PrimaryKey val handle: String = "@indianbhaktidhara",
    val channelId: String,
    val channelTitle: String,
    val channelUrl: String,
    val lastSyncedAt: Long
)
