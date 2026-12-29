package hr.algebra.dnd5e.api

import hr.algebra.dnd5e.framework.TokenStore
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response


class AuthInterceptor(private val tokenStore: TokenStore) : Interceptor{

    override fun intercept(chain: Interceptor.Chain): Response {
        val token = runBlocking { tokenStore.accessToken() }
        val deviceId = runBlocking { tokenStore.deviceId() }

        val request = chain.request().newBuilder()
            .header("X-Device-Id", deviceId)
            .apply{
                if(token != null)
                    header("Authorization", "Bearer $token")
            }
            .build()
        return chain.proceed(request)
    }
}