package hr.algebra.dnd5e.repository

import com.google.gson.JsonObject
import hr.algebra.dnd5e.api.ApiContent
import hr.algebra.dnd5e.api.Dnd5eApi
import hr.algebra.dnd5e.dao.ContentDao
import hr.algebra.dnd5e.entity.ContentEntity
import kotlinx.coroutines.flow.Flow

class ContentRepository {
    class ContentRepository(
        private val api: Dnd5eApi,
        private val contentDao: ContentDao
    ){
        fun getByType(type: String): Flow<List<ContentEntity>> = contentDao.getByType(type)

        suspend fun sync(type: String){
            val items = api.getContent(type).map { it.toEntity() }
            contentDao.replaceType(type, items)



    }

        private fun ApiContent.toEntity() = ContentEntity(
            contentKey = key,
            sourceKey = source,
            type = type,
            name = name,
            data = data.toString(),
            parentKey=parentKeyOf(type,data),
            imageName = imageName,
            isOwn=source !="srd",
            updatedAt=null
        )

        private fun parentKeyOf(type: String, data: JsonObject): String?=when(type) {
            "Subclass" -> data.getAsJsonObject("class")?.get("index")?.asString
            "Subrace" -> data.getAsJsonObject("race")?.get("index")?.asString
            else->null
        }

        suspend fun syncAll() {
            CONTENT_TYPES.forEach { sync(it) }
        }
    }
    companion object {
        val CONTENT_TYPES = listOf("Race", "Subrace", "Class", "Subclass", "Spell", "Item", "Feat", "Trait")
    }

}