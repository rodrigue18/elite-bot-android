package com.elitebot.trading.domain.repository

import com.elitebot.trading.domain.model.Position
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for trading positions
 */
interface PositionRepository {
    fun getOpenPositions(): Flow<List<Position>>
    
    suspend fun getPositionById(id: String): Result<Position?>
    
    suspend fun createPosition(position: Position): Result<String>
    
    suspend fun updatePosition(position: Position): Result<Unit>
    
    suspend fun closePosition(positionId: String, closePrice: Double): Result<Unit>
    
    suspend fun getClosedPositions(): Result<List<Position>>
    
    suspend fun getPositionsForSymbol(symbol: String): Result<List<Position>>
}
