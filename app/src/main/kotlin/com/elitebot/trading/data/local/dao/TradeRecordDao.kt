package com.elitebot.trading.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.elitebot.trading.data.local.entity.TradeRecordEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for TradeRecord entity
 */
@Dao
interface TradeRecordDao {
    @Insert
    suspend fun insertTradeRecord(trade: TradeRecordEntity)

    @Query("SELECT * FROM trade_records ORDER BY exitTime DESC")
    fun getTradeHistory(): Flow<List<TradeRecordEntity>>

    @Query("SELECT * FROM trade_records WHERE id = :tradeId")
    suspend fun getTradeById(tradeId: String): TradeRecordEntity?

    @Query("SELECT * FROM trade_records WHERE symbol = :symbol ORDER BY exitTime DESC")
    suspend fun getTradesBySymbol(symbol: String): List<TradeRecordEntity>

    @Query("SELECT * FROM trade_records WHERE exitTime BETWEEN :startTime AND :endTime ORDER BY exitTime DESC")
    suspend fun getTradesForDateRange(startTime: Long, endTime: Long): List<TradeRecordEntity>

    @Query("DELETE FROM trade_records")
    suspend fun deleteAll()
}
