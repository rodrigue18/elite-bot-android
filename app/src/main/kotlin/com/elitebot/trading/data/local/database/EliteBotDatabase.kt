package com.elitebot.trading.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.elitebot.trading.data.local.entity.UserEntity
import com.elitebot.trading.data.local.entity.MT5AccountEntity
import com.elitebot.trading.data.local.entity.PositionEntity
import com.elitebot.trading.data.local.entity.TradeRecordEntity
import com.elitebot.trading.data.local.dao.UserDao
import com.elitebot.trading.data.local.dao.MT5AccountDao
import com.elitebot.trading.data.local.dao.PositionDao
import com.elitebot.trading.data.local.dao.TradeRecordDao

/**
 * Room database for Elite Bot trading application
 */
@Database(
    entities = [
        UserEntity::class,
        MT5AccountEntity::class,
        PositionEntity::class,
        TradeRecordEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class EliteBotDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun mt5AccountDao(): MT5AccountDao
    abstract fun positionDao(): PositionDao
    abstract fun tradeRecordDao(): TradeRecordDao
}
