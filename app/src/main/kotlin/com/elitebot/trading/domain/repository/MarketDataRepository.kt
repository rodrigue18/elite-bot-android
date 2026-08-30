package com.elitebot.trading.domain.repository

import com.elitebot.trading.domain.model.CandleData
import com.elitebot.trading.domain.model.TradingSignal

/**
 * Repository interface for market data and trading signals
 */
interface MarketDataRepository {
    suspend fun getCandleData(
        symbol: String,
        timeframe: String,
        limit: Int
    ): Result<List<CandleData>>
    
    suspend fun generateTradingSignal(symbol: String): Result<TradingSignal>
    
    suspend fun calculateEMA(
        candles: List<CandleData>,
        period: Int
    ): Result<Double>
    
    suspend fun calculateRSI(
        candles: List<CandleData>,
        period: Int
    ): Result<Double>
}
