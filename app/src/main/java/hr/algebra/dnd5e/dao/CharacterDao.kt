package hr.algebra.dnd5e.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import hr.algebra.dnd5e.entity.CharacterEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CharacterDao {
    @Query("select * from character where isDeleted = 0 order by name")
    fun getAll(): Flow<List<CharacterEntity>>

    @Query("select * from character where characterKey = :key")
    fun get(key: String): Flow<CharacterEntity?>

    @Upsert
    suspend fun upsert(character: CharacterEntity)

    @Query("select * from character where isDirty = 1")
    suspend fun getDirty(): List<CharacterEntity>

    @Query("delete from character where characterKey = :key")
    suspend fun delete(key: String)
}