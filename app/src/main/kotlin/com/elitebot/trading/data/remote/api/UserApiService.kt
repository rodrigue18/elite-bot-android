package com.elitebot.trading.data.remote.api

import com.elitebot.trading.data.remote.dto.UserLoginRequest
import com.elitebot.trading.data.remote.dto.UserLoginResponse
import com.elitebot.trading.data.remote.dto.UserRegisterRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

/**
 * Retrofit API interface for user authentication
 */
interface UserApiService {
    
    @POST("auth/register")
    suspend fun register(@Body request: UserRegisterRequest): Response<UserLoginResponse>

    @POST("auth/login")
    suspend fun login(@Body request: UserLoginRequest): Response<UserLoginResponse>
}
