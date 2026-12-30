package hr.algebra.dnd5e.repository

import android.content.Context
import hr.algebra.dnd5e.api.ApiFactory
import hr.algebra.dnd5e.dao.LocalDatabase
import hr.algebra.dnd5e.framework.TokenStore

class RepositoryFactory(context: Context) {
    private val database = LocalDatabase.getInstance(context)
    private val tokenStore = TokenStore(context)
    private val api = ApiFactory.create(tokenStore)

    val authRepository = AuthRepository(api, tokenStore)

    val characterRepository = CharacterRepository(database.characterDao())

    val contentRepository = ContentRepository.ContentRepository(api, database.contentDao())

}