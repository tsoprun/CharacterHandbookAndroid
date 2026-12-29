package hr.algebra.dnd5e.api

import coil3.network.HttpException
import hr.algebra.dnd5e.framework.TokenStore
import kotlinx.coroutines.runBlocking
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route

class TokenAuthenticator(
    private val tokenStore: TokenStore,
    private val authApi: Dnd5eApi) : Authenticator {

    override fun authenticate(route: Route?, response: Response): Request? {
        if (response.request.header("Authorization") == null) return null
        if(responseCount(response) >= 2) return null

        synchronized(this){
            val sentToken=response.request.header("Authorization")?.removePrefix("Bearer")
            val currentToken = runBlocking{tokenStore.accessToken()}

            if(currentToken != null && currentToken !=sentToken){
                return withToken(response.request, currentToken)
            }

            val refreshToken = runBlocking{tokenStore.refreshToken()}?: return null

            val tokens = try{
                runBlocking { authApi.refresh(RefreshRequest(refreshToken))}
            }catch(e: HttpException){
                runBlocking { tokenStore.clear() }
                return null
            }catch (e: Exception){
                return null
            }

            runBlocking{tokenStore.save(tokens)}
            return withToken(response.request, tokens.accessToken)
        }
    }

    private fun withToken(request: Request, token: String): Request=
        request.newBuilder().header("Authorization", "Bearer $token").build()


    private fun responseCount(response: Response) :Int {
        var count = 1
        var prior = response.priorResponse
        while(prior != null){
            count++
            prior=prior.priorResponse
        }
        return count
    }

}