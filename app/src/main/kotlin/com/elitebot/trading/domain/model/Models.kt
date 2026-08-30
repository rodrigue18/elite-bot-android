package com.elitebot.trading.domain.model

import com.google.gson.annotations.SerializedName

/**
 * User account data model
 */
data class User(
    val id: String,
    val email: String,
    val createdAt: Long
)

/**
 * MT5 Account credentials
 */
data class MT5Account(
    val id: String,
    val userId: String,
    val server: String,
    val login: String,
    val passwordHash: String, // Never store plain passwords
    val accountBalance: Double,
    val accountEquity: Double,
    val isConnected: Boolean,
    val lastSyncTime: Long
)

/**
 * Trading position data model
 */
data class Position(
    val id: String,
    val symbol: String,
    val type: PositionType, // BUY or SELL
    val openPrice: Double,
    val volume: Double,
    val stopLoss: Double,
    val takeProfit: Double,
    val openTime: Long,
    val profit: Double,
    val isOpen: Boolean,
    val closePrice: Double? = null,
    val closeTime: Long? = null
)

enum class PositionType {
    BUY, SELL
}

/**
 * Trade history record
 */
data class TradeRecord(
    val id: String,
    val symbol: String,
    val entryPrice: Double,
    val exitPrice: Double,
    val volume: Double,
    val profitLoss: Double,
    val profitLossPercent: Double,
    val entryTime: Long,
    val exitTime: Long,
    val stopLoss: Double,
    val takeProfit: Double,
    val type: PositionType
)

/**
 * Bot status and configuration
 */
data class BotStatus(
    val isActive: Boolean,
    val isPaused: Boolean,
    val openPositionsCount: Int,
    val dailyLoss: Double,
    val dailyLossPercent: Double,
    val maxDailyLoss: Double,
    val isTradingEnabled: Boolean // False if daily loss limit reached
)

/**
 * Trading statistics
 */
data class TradingStatistics(
    val totalTrades: Int,
    val winTrades: Int,
    val lossTrades: Int,
    val winRate: Double,
    val totalProfit: Double,
    val totalLoss: Double,
    val profitFactor: Double,
    val averageWin: Double,
    val averageLoss: Double,
    val largestWin: Double,
    val largestLoss: Double
)

/**
 * Trading signals from technical analysis
 */
data class TradingSignal(
    val symbol: String,
    val signal: SignalType,
    val confidence: Double, // 0.0 to 1.0
    val price: Double,
    val timestamp: Long,
    val ema200: Double,
    val ema20: Double,
    val rsi: Double
)

enum class SignalType {
    BUY, SELL, NEUTRAL
}

/**
 * Market data for candles
 */
data class CandleData(
    val symbol: String,
    val timestamp: Long,
    val open: Double,
    val high: Double,
    val low: Double,
    val close: Double,
    val volume: Double
)
