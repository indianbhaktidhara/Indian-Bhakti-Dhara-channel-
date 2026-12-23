package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.model.BhaktiVideo
import com.example.data.model.ChannelInfo

@Database(
    entities = [BhaktiVideo::class, ChannelInfo::class],
    version = 1,
    exportSchema = false
)
abstract class BhaktiDatabase : RoomDatabase() {
    abstract fun bhaktiDao(): BhaktiDao

    companion object {
        @Volatile
        private var INSTANCE: BhaktiDatabase? = null

        fun getInstance(context: Context): BhaktiDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    BhaktiDatabase::class.java,
                    "bhakti_dhara_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
