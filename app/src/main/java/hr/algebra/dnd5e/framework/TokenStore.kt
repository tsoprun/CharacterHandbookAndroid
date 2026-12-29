package hr.algebra.dnd5e.framework

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import hr.algebra.dnd5e.api.TokenResponse
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "auth")
class TokenStore(private val context: Context) {

    private val accessTokenKey = stringPreferencesKey("access_token")
    private val refreshTokenKey = stringPreferencesKey("refresh_token")
    private val deviceIdKey = stringPreferencesKey("device_id")

    val isLoggedIn: Flow<Boolean> = context.dataStore.data.map{it[refreshTokenKey]!=null}

    suspend fun accessToken():String? = context.dataStore.data.first()[accessTokenKey]
    suspend fun refreshToken():String? = context.dataStore.data.first()[refreshTokenKey]


    suspend fun save(tokens: TokenResponse) {
        context.dataStore.edit {
            it[accessTokenKey] = tokens.accessToken
            it[refreshTokenKey] = tokens.refreshToken
        }
    }

    suspend fun clear(){
        context.dataStore.edit {
            it.clear()
        }
    }

    suspend fun deviceId(): String{
        val existing = context.dataStore.data.first()[deviceIdKey]
        if(existing != null)
            return existing

        val newId = java.util.UUID.randomUUID().toString()
        context.dataStore.edit {
            it[deviceIdKey] = newId
        }
        return newId
    }
}



