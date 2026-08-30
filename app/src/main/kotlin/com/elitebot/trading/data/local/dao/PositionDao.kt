package com.elitebot.trading.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.elitebot.trading.data.local.entity.PositionEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for Position entity
 */
@Dao
interface PositionDao {
    @Insert
    suspend fun insertPosition(position: PositionEntity)

    @Update
    suspend fun updatePosition(position: PositionEntity)

    @Query("SELECT * FROM positions WHERE id = :positionId")
    suspend fun getPositionById(positionId: String): PositionEntity?

    @Query("SELECT * FROM positions WHERE isOpen = 1")
    fun getOpenPositions(): Flow<List<PositionEntity>>

    @Query("SELECT * FROM positions WHERE isOpen = 0")
    suspend fun getClosedPositions(): List<PositionEntity>

    @Query("SELECT * FROM positions WHERE symbol = :symbol")
    suspend fun getPositionsBySymbol(symbol: String): List<PositionEntity>

    @Query("SELECT COUNT(*) FROM positions WHERE isOpen = 1")
    suspend fun getOpenPositionCount(): Int

    @Query("DELETE FROM positions WHERE id = :positionId")
    suspend fun deletePosition(positionId: String)
}
