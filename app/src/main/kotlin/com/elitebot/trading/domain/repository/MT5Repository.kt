package com.elitebot.trading.domain.repository

import com.elitebot.trading.domain.model.MT5Account
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for MT5 account operations
 */
interface MT5Repository {
    suspend fun connectMT5Account(
        server: String,
        login: String,
        password: String
    ): Result<MT5Account>
    
    suspend fun disconnectMT5Account(): Result<Unit>
    
    suspend fun getMT5Account(): Result<MT5Account?>
    
    fun getMT5AccountFlow(): Flow<MT5Account?>
    
    suspend fun refreshAccountBalance(): Result<Double>
    
    suspend fun refreshAccountEquity(): Result<Double>
    
    suspend fun verifyConnection(): Result<Boolean>
}
