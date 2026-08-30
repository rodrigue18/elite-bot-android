package com.elitebot.trading.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.elitebot.trading.data.local.entity.MT5AccountEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for MT5Account entity
 */
@Dao
interface MT5AccountDao {
    @Insert
    suspend fun insertAccount(account: MT5AccountEntity)

    @Update
    suspend fun updateAccount(account: MT5AccountEntity)

    @Query("SELECT * FROM mt5_accounts WHERE id = :accountId")
    suspend fun getAccountById(accountId: String): MT5AccountEntity?

    @Query("SELECT * FROM mt5_accounts WHERE userId = :userId")
    fun getAccountByUserIdFlow(userId: String): Flow<MT5AccountEntity?>

    @Query("SELECT * FROM mt5_accounts WHERE userId = :userId")
    suspend fun getAccountByUserId(userId: String): MT5AccountEntity?

    @Query("UPDATE mt5_accounts SET accountBalance = :balance WHERE id = :accountId")
    suspend fun updateBalance(accountId: String, balance: Double)

    @Query("UPDATE mt5_accounts SET accountEquity = :equity WHERE id = :accountId")
    suspend fun updateEquity(accountId: String, equity: Double)

    @Query("UPDATE mt5_accounts SET isConnected = :connected WHERE id = :accountId")
    suspend fun updateConnectionStatus(accountId: String, connected: Boolean)

    @Query("DELETE FROM mt5_accounts WHERE id = :accountId")
    suspend fun deleteAccount(accountId: String)
}
