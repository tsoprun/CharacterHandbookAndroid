package hr.algebra.dnd5e.repository

import hr.algebra.dnd5e.dao.CharacterDao
import hr.algebra.dnd5e.entity.CharacterEntity
import kotlinx.coroutines.flow.Flow
import java.util.UUID

class CharacterRepository (private val characterDao: CharacterDao) {
    val characters: Flow<List<CharacterEntity>> = characterDao.getAll()

    suspend fun createTestCharacter() {
        characterDao.upsert(
            CharacterEntity(
                characterKey= UUID.randomUUID().toString(),
                name= "Test Char",
                race= "Human",
                characterClass= "Fighter",
                level= 1,
                data= "Test data",
                imageName= null,
                updatedAt= null
            )
        )
    }

}