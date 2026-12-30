package hr.algebra.dnd5e.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import hr.algebra.dnd5e.entity.ContentEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ContentDao {

    @Query("select * from content where type = :type order by name")
    fun getByType(type: String): Flow<List<ContentEntity>>

    @Query("select * from content where sourceKey = :source and contentKey = :key")
    fun getByKey(source: String, key: String): ContentEntity?

    @Upsert
    suspend fun upsert(items: List<ContentEntity>)

    @Query("select max(updatedAt) from content")
    suspend fun lastUpdated(): String?

    @Query("delete from content where sourceKey = :source and contentKey= :key")
    suspend fun delete(source: String, key: String)

    @Query("delete from content where type = :type")
    suspend fun deleteByType(type: String)

    @Transaction
    suspend fun replaceType(type: String, items: List<ContentEntity>){
        deleteByType(type)
        upsert(items)
    }
}
