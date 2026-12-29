package hr.algebra.dnd5e.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "character")
data class CharacterEntity(
    @PrimaryKey val characterKey: String,
    val name: String,
    val race: String?,
    val characterClass: String?,
    val level: Int,
    val data: String,
    val imageName: String?,
    val updatedAt: String?,
    val isDirty: Boolean = true,
    val isDeleted: Boolean = false
)