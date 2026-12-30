package hr.algebra.dnd5e.model.content

import com.google.gson.FieldNamingPolicy
import com.google.gson.GsonBuilder
import hr.algebra.dnd5e.entity.ContentEntity

object ContentParser{

    private val gson = GsonBuilder()
        .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
        .create()

    fun parse(entity: ContentEntity): ContentDetail = when (entity.type) {
        "Spell" -> ContentDetail.Spell(entity.name, gson.fromJson(entity.data, SpellData::class.java))
        "Race" -> ContentDetail.Race(entity.name, gson.fromJson(entity.data, RaceData::class.java))
        "Subrace" -> ContentDetail.Subrace(entity.name, gson.fromJson(entity.data, SubraceData::class.java))
        "Class" -> ContentDetail.Class(entity.name, gson.fromJson(entity.data, ClassData::class.java))
        "Subclass" -> ContentDetail.Subclass(entity.name, gson.fromJson(entity.data, SubclassData::class.java))
        "Item" -> ContentDetail.Item(entity.name, gson.fromJson(entity.data, ItemData::class.java))
        else -> ContentDetail.Text(entity.name, gson.fromJson(entity.data, TextData::class.java))
    }


    fun summary(detail: ContentDetail): String = when (detail) {
        is ContentDetail.Spell -> listOfNotNull(
            detail.data.school?.name,
            detail.data.castingTime,
            if (detail.data.concentration == true) "concentration" else null
        ).joinToString(" · ")

        is ContentDetail.Race -> listOfNotNull(
            detail.data.speed?.let { "Speed $it" },
            detail.data.abilityBonuses
                ?.joinToString(", ") { "${it.abilityScore?.name} +${it.bonus}" }
                ?.takeIf { it.isNotBlank() }
        ).joinToString(" · ")

        is ContentDetail.Class -> listOfNotNull(
            detail.data.hitDie?.let { "Hit die d$it" },
            detail.data.savingThrows
                ?.joinToString(", ") { it.name.orEmpty() }
                ?.let { "Saves $it" }
        ).joinToString(" · ")

        is ContentDetail.Item -> listOfNotNull(
            detail.data.equipmentCategory?.name,
            detail.data.rarity?.name,
            detail.data.cost?.let { "${it.quantity} ${it.unit}" }
        ).joinToString(" · ")

        else -> ""
    }
}