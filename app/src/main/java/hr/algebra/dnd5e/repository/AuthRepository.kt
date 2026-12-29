package hr.algebra.dnd5e.repository

import hr.algebra.dnd5e.api.Dnd5eApi
import hr.algebra.dnd5e.api.LoginRequest
import hr.algebra.dnd5e.api.RefreshRequest
import hr.algebra.dnd5e.api.RegisterRequest
import hr.algebra.dnd5e.framework.TokenStore
import kotlinx.coroutines.flow.Flow

class AuthRepository(
    private val api: Dnd5eApi,
    private val tokenStore: TokenStore) {

    val isLoggedIn: Flow<Boolean> = tokenStore.isLoggedIn

    suspend fun login(email:String, password:String) {
        val tokens = api.login(LoginRequest(email, password))
        tokenStore.save(tokens)
    }

    suspend fun register(email:String, password:String, username:String){
        api.register(RegisterRequest(email, password, username))
        login(email, password)
    }

    suspend fun logout(){
        tokenStore.refreshToken()?.let { refreshToken ->
            runCatching {api.logout(RefreshRequest(refreshToken))}
        }
        tokenStore.clear()
    }


}