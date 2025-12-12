package com.sarvarbeksarparbayev.major_consulting.data.api

import com.sarvarbeksarparbayev.major_consulting.data.models.LoginRequest
import com.sarvarbeksarparbayev.major_consulting.data.models.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("api/token/")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>
}