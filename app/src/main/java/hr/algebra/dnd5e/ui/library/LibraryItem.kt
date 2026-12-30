package hr.algebra.dnd5e.ui.library

import hr.algebra.dnd5e.entity.ContentEntity
import hr.algebra.dnd5e.model.content.ContentDetail

data class LibraryItem(
    val entity: ContentEntity,
    val detail: ContentDetail,
    val summary: String
)
