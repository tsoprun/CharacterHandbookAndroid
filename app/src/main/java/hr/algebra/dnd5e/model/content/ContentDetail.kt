package hr.algebra.dnd5e.model.content

sealed interface ContentDetail {
    val name: String

    data class Spell(override val name: String, val data: SpellData) : ContentDetail
    data class Race(override val name: String, val data: RaceData) : ContentDetail
    data class Subrace(override val name: String, val data: SubraceData) : ContentDetail
    data class Class(override val name: String, val data: ClassData) : ContentDetail
    data class Subclass(override val name: String, val data: SubclassData) : ContentDetail
    data class Item(override val name: String, val data: ItemData) : ContentDetail
    data class Text(override val name: String, val data: TextData) : ContentDetail
}