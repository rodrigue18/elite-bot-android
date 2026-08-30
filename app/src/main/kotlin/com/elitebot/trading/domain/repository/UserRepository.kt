package com.elitebot.trading.domain.repository

import com.elitebot.trading.domain.model.User
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for user-related operations
 */
interface UserRepository {
    suspend fun register(email: String, password: String): Result<User>
    suspend fun login(email: String, password: String): Result<User>
    suspend fun logout(): Result<Unit>
    suspend fun getCurrentUser(): Result<User?>
    fun getCurrentUserFlow(): Flow<User?>
    suspend fun updateUserSettings(key: String, value: String): Result<Unit>
    suspend fun getUserSetting(key: String): Result<String?>
}
