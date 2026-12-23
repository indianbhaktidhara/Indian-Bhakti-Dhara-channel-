package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.bhaktiDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "bhakti_dhara_prefs"
)

data class UserPreferences(
    val japaCount: Int = 0,
    val completedMalas: Int = 0,
    val selectedMantraId: String = "shiva",
    val plannedTopicIds: Set<String> = emptySet(),
    val themeMode: String = "system"
)

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val JAPA_COUNT = intPreferencesKey("japa_count")
        val COMPLETED_MALAS = intPreferencesKey("completed_malas")
        val SELECTED_MANTRA_ID = stringPreferencesKey("selected_mantra_id")
        val PLANNED_TOPIC_IDS = stringSetPreferencesKey("planned_topic_ids")
        val THEME_MODE = stringPreferencesKey("theme_mode")
    }

    val preferences: Flow<UserPreferences> = context.bhaktiDataStore.data.map { prefs ->
        UserPreferences(
            japaCount = prefs[Keys.JAPA_COUNT] ?: 0,
            completedMalas = prefs[Keys.COMPLETED_MALAS] ?: 0,
            selectedMantraId = prefs[Keys.SELECTED_MANTRA_ID] ?: "shiva",
            plannedTopicIds = prefs[Keys.PLANNED_TOPIC_IDS] ?: emptySet(),
            themeMode = prefs[Keys.THEME_MODE] ?: "system"
        )
    }

    suspend fun incrementJapa() {
        context.bhaktiDataStore.edit { prefs ->
            val current = prefs[Keys.JAPA_COUNT] ?: 0
            val malas = prefs[Keys.COMPLETED_MALAS] ?: 0
            if (current + 1 >= 108) {
                prefs[Keys.JAPA_COUNT] = 0
                prefs[Keys.COMPLETED_MALAS] = malas + 1
            } else {
                prefs[Keys.JAPA_COUNT] = current + 1
            }
        }
    }

    suspend fun resetCurrentMala() {
        context.bhaktiDataStore.edit { prefs ->
            prefs[Keys.JAPA_COUNT] = 0
        }
    }

    suspend fun selectMantra(mantraId: String) {
        context.bhaktiDataStore.edit { prefs ->
            prefs[Keys.SELECTED_MANTRA_ID] = mantraId
        }
    }

    suspend fun togglePlannedTopic(topicId: String) {
        context.bhaktiDataStore.edit { prefs ->
            val current = prefs[Keys.PLANNED_TOPIC_IDS] ?: emptySet()
            prefs[Keys.PLANNED_TOPIC_IDS] = if (topicId in current) {
                current - topicId
            } else {
                current + topicId
            }
        }
    }

    suspend fun setThemeMode(mode: String) {
        context.bhaktiDataStore.edit { prefs ->
            prefs[Keys.THEME_MODE] = mode
        }
    }
}
