package com.elitebot.trading.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * User database entity
 */
@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: String,
    val email: String,
    val passwordHash: String,
    val createdAt: Long
)

/**
 * MT5 Account database entity
 */
@Entity(tableName = "mt5_accounts")
data class MT5AccountEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val server: String,
    val login: String,
    val passwordHash: String,
    val accountBalance: Double,
    val accountEquity: Double,
    val isConnected: Boolean,
    val lastSyncTime: Long
)

/**
 * Trading position database entity
 */
@Entity(tableName = "positions")
data class PositionEntity(
    @PrimaryKey val id: String,
    val symbol: String,
    val type: String, // BUY or SELL
    val openPrice: Double,
    val volume: Double,
    val stopLoss: Double,
    val takeProfit: Double,
    val openTime: Long,
    val profit: Double,
    val isOpen: Boolean,
    val closePrice: Double?,
    val closeTime: Long?
)

/**
 * Trade record database entity
 */
@Entity(tableName = "trade_records")
data class TradeRecordEntity(
    @PrimaryKey val id: String,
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
    val type: String
)
