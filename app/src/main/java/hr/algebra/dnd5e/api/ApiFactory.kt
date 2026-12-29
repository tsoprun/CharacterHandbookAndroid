package hr.algebra.dnd5e.api

import androidx.compose.material3.DrawerDefaults
import hr.algebra.dnd5e.framework.TokenStore
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiFactory {

    private const val BASE_URL = "https://characterhandbook.duckdns.org/"

    fun create(tokenStore: TokenStore): Dnd5eApi{
        val logging = HttpLoggingInterceptor().apply{
            level = HttpLoggingInterceptor.Level.BODY
        }

        val authApi = retrofit(OkHttpClient.Builder().addInterceptor(logging).build())

        val client = OkHttpClient.Builder()
            .addInterceptor(AuthInterceptor(tokenStore))
            .authenticator(TokenAuthenticator(tokenStore, authApi))
            .addInterceptor(logging)
            .build()

        return retrofit(client)
    }
    private fun retrofit(client: OkHttpClient): Dnd5eApi =
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(Dnd5eApi::class.java)


}


