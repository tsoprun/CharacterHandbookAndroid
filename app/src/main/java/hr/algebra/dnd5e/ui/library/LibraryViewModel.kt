package hr.algebra.dnd5e.ui.library

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import hr.algebra.dnd5e.Dnd5eApplication
import hr.algebra.dnd5e.framework.toUserMessage
import hr.algebra.dnd5e.model.content.ContentParser
import hr.algebra.dnd5e.repository.ContentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class LibraryUiState(
    val isSyncing: Boolean = false,
    val error: String? = null
)

class LibraryViewModel(private val contentRepository: ContentRepository.ContentRepository) : ViewModel() {

    val types = ContentRepository.CONTENT_TYPES
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery


    val tabs = listOf(
        "Spell" to "Spells",
        "Item" to "Items",
        "Race" to "Races",
        "Class" to "Classes",
        "Feat" to "Feats"
    )


    private val _selectedType = MutableStateFlow(types.first())
    val selectedType: StateFlow<String> = _selectedType


    var uiState by mutableStateOf(LibraryUiState())
        private set

    val items: StateFlow<List<LibraryItem>> =
        combine(
            _selectedType.flatMapLatest { contentRepository.getByType(it) },
            _searchQuery
        ) { list, query ->
            list
                .filter { query.isBlank() || it.name.contains(query, ignoreCase = true) }
                .map { entity ->
                    val detail = ContentParser.parse(entity)
                    LibraryItem(entity, detail, ContentParser.summary(detail))
                }
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun selectType(type: String) {
        _selectedType.value = type
    }


    fun onSearchChange(query: String) {
        _searchQuery.value = query
    }


    fun sync() {
        viewModelScope.launch {
            uiState = uiState.copy(isSyncing = true, error = null)
            try {
                contentRepository.syncAll()
            } catch (e: Exception) {
                uiState = uiState.copy(error = e.toUserMessage())
            } finally {
                uiState = uiState.copy(isSyncing = false)
            }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as Dnd5eApplication
                LibraryViewModel(app.repositoryFactory.contentRepository)
            }
        }
    }
}