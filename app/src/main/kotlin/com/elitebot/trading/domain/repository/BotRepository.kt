package com.elitebot.trading.domain.repository

import com.elitebot.trading.domain.model.BotStatus
import com.elitebot.trading.domain.model.TradingStatistics
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for bot status and statistics
 */
interface BotRepository {
    fun getBotStatus(): Flow<BotStatus>
    
    suspend fun startBot(): Result<Unit>
    
    suspend fun pauseBot(): Result<Unit>
    
    suspend fun stopBot(): Result<Unit>
    
    suspend fun getTradingStatistics(): Result<TradingStatistics>
    
    suspend fun updateDailyLoss(amount: Double): Result<Unit>
    
    suspend fun resetDailyLoss(): Result<Unit>
    
    suspend fun isMaxDailyLossReached(): Result<Boolean>
    
    suspend fun setMaxDailyLoss(amount: Double): Result<Unit>
    
    suspend fun getOpenPositionsCount(): Result<Int>
}
