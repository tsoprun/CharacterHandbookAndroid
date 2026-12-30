package hr.algebra.dnd5e.api

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface Dnd5eApi {
    @POST("/api/auth/login")
    suspend fun register(@Body request: RegisterRequest): AccountResponse

    @POST("/api/auth/login")
    suspend fun login (@Body request: LoginRequest): TokenResponse

    @POST("/api/auth/refresh")
    suspend fun refresh (@Body request: RefreshRequest): TokenResponse

    @POST("/api/auth/logout")
    suspend fun logout(@Body request: RefreshRequest)

    @GET("/api/account")
    suspend fun account(): AccountResponse


    @GET("/api/content")
    suspend fun getContent(@Query("type") type: String): List<ApiContent>


}