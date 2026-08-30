package com.elitebot.trading.data.remote.dto

import com.google.gson.annotations.SerializedName

// User DTOs
data class UserLoginRequest(
    val email: String,
    val password: String
)

data class UserRegisterRequest(
    val email: String,
    val password: String,
    @SerializedName("confirm_password")
    val confirmPassword: String
)

data class UserLoginResponse(
    val id: String,
    val email: String,
    val token: String,
    @SerializedName("created_at")
    val createdAt: Long
)

// MT5 DTOs
data class MT5ConnectRequest(
    val server: String,
    val login: String,
    val password: String
)

data class MT5AccountResponse(
    val id: String,
    @SerializedName("user_id")
    val userId: String,
    val server: String,
    val login: String,
    @SerializedName("account_balance")
    val accountBalance: Double,
    @SerializedName("account_equity")
    val accountEquity: Double,
    @SerializedName("is_connected")
    val isConnected: Boolean,
    @SerializedName("last_sync_time")
    val lastSyncTime: Long
)
