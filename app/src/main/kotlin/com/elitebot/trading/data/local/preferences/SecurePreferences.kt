package com.elitebot.trading.data.local.preferences

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Secure preferences using DataStore for storing sensitive data
 */
class SecurePreferences(private val context: Context) {

    companion object {
        private val dataStore = preferencesDataStore(name = "elite_bot_secure_prefs")
        
        val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
        val CURRENT_USER_ID = stringPreferencesKey("current_user_id")
        val CURRENT_USER_EMAIL = stringPreferencesKey("current_user_email")
        val BOT_ACTIVE = booleanPreferencesKey("bot_active")
        val BOT_PAUSED = booleanPreferencesKey("bot_paused")
        val DAILY_LOSS = doublePreferencesKey("daily_loss")
        val MAX_DAILY_LOSS = doublePreferencesKey("max_daily_loss")
        val LAST_SYNC_TIME = stringPreferencesKey("last_sync_time")
    }

    private val dataStore: Flow<Preferences> = context.dataStore.data

    suspend fun putString(key: Preferences.Key<String>, value: String) {
        context.dataStore.edit { it[key] = value }
    }

    suspend fun putBoolean(key: Preferences.Key<Boolean>, value: Boolean) {
        context.dataStore.edit { it[key] = value }
    }

    suspend fun putDouble(key: Preferences.Key<Double>, value: Double) {
        context.dataStore.edit { it[key] = value }
    }

    fun getString(key: Preferences.Key<String>, defaultValue: String = ""): Flow<String> =
        dataStore.map { it[key] ?: defaultValue }

    fun getBoolean(key: Preferences.Key<Boolean>, defaultValue: Boolean = false): Flow<Boolean> =
        dataStore.map { it[key] ?: defaultValue }

    fun getDouble(key: Preferences.Key<Double>, defaultValue: Double = 0.0): Flow<Double> =
        dataStore.map { it[key] ?: defaultValue }

    suspend fun clear() {
        context.dataStore.edit { it.clear() }
    }
}
