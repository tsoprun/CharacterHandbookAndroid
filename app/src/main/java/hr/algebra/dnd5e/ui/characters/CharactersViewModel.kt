package hr.algebra.dnd5e.ui.characters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import hr.algebra.dnd5e.Dnd5eApplication
import hr.algebra.dnd5e.entity.CharacterEntity
import hr.algebra.dnd5e.repository.CharacterRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CharactersViewModel(private val characterRepository: CharacterRepository) : ViewModel()  {
    val characters: StateFlow<List<CharacterEntity>> = characterRepository.characters
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
        )

    fun addTestCharacter(){
        viewModelScope.launch {characterRepository.createTestCharacter()}
    }
    companion object{
        val Factory = viewModelFactory {
            initializer {
                val app = this [ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as Dnd5eApplication
                CharactersViewModel(app.repositoryFactory.characterRepository)
            }
        }
    }
}