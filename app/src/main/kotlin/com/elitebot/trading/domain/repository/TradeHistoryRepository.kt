package com.elitebot.trading.domain.repository

import com.elitebot.trading.domain.model.TradeRecord
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for trade history
 */
interface TradeHistoryRepository {
    fun getTradeHistory(): Flow<List<TradeRecord>>
    
    suspend fun addTradeRecord(trade: TradeRecord): Result<Unit>
    
    suspend fun getTradesBySymbol(symbol: String): Result<List<TradeRecord>>
    
    suspend fun getTradesForDateRange(startTime: Long, endTime: Long): Result<List<TradeRecord>>
    
    suspend fun getTrade(id: String): Result<TradeRecord?>
    
    suspend fun deleteTradeHistory(): Result<Unit>
}
