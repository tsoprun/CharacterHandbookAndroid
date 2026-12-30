package hr.algebra.dnd5e.model.content

data class Reference(
    val index: String? = null,
    val name: String? = null,
)

data class AbilityBonus(
    val abilityScore: Reference? = null,
    val bonus: Int? = null
)

data class SpellData(
    val level: Int? = null,
    val school: Reference? = null,
    val castingTime: String? = null,
    val range: String? = null,
    val components: List<String>? = null,
    val material: String? = null,
    val duration: String? = null,
    val concentration: Boolean? = null,
    val ritual: Boolean? = null,
    val desc: List<String>? = null,
    val higherLevel: List<String>? = null,
    val classes: List<Reference>? = null
)

data class RaceData(
    val speed: Int? = null,
    val abilityBonuses: List<AbilityBonus>? = null,
    val size: String? = null,
    val sizeDescription: String? = null,
    val age: String? = null,
    val alignment: String? = null,
    val languageDesc: String? = null,
    val traits: List<Reference>? = null,
    val subraces: List<Reference>? = null
)


data class SubraceData(
    val race: Reference? = null,
    val desc: String? = null,
    val abilityBonuses: List<AbilityBonus>? = null,
    val racialTraits: List<Reference>? = null
)



data class ClassData(
    val hitDie: Int? = null,
    val proficiencies: List<Reference>? = null,
    val savingThrows: List<Reference>? = null,
    val subclasses: List<Reference>? = null
)

data class SubclassData(
    val `class`: Reference? = null,
    val subclassFlavor: String? = null,
    val desc: List<String>? = null
)

data class Damage(
    val damageDice: String? = null,
    val damageType: Reference? = null
)


data class ArmorClass(
    val base: Int? = null,
    val dexBonus: Boolean? = null
)

data class Cost(
    val quantity: Int? = null,
    val unit: String? = null
)


data class ItemData(
    val equipmentCategory: Reference? = null,
    val rarity: Reference? = null,
    val cost: Cost? = null,
    val weight: Double? = null,
    val damage: Damage? = null,
    val armorClass: ArmorClass? = null,
    val desc: List<String>? = null
)

data class TextData(
    val desc: List<String>? = null
)