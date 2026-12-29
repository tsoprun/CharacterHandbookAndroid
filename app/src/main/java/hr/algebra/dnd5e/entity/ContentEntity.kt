package hr.algebra.dnd5e.entity

import androidx.room.Entity

@Entity(tableName = "content", primaryKeys = ["sourceKey", "contentKey"])
data class ContentEntity(
    val contentKey: String,
    val sourceKey: String,
    val type: String,
    val name: String,
    val data: String,
    val parentKey: String?,
    val imageName: String?,
    val isOwn: Boolean,
    val updatedAt: String?
)