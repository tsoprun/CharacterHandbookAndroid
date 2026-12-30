package hr.algebra.dnd5e.ui.characters

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import hr.algebra.dnd5e.entity.CharacterEntity
import hr.algebra.dnd5e.ui.components.DndTopBar

@Composable
fun CharactersScreen(
    onBack: () -> Unit,
    onOpen: (String) -> Unit,
    viewModel: CharactersViewModel = viewModel(factory = CharactersViewModel.Factory)
) {
    val characters by viewModel.characters.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {DndTopBar(
            title = "Characters",
            onBack = onBack)},
        floatingActionButton = {
            FloatingActionButton(onClick = viewModel::addTestCharacter) {
                Icon(Icons.Default.Add, contentDescription = "Add character")
            }
        }
    ) { padding ->
        if (characters.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("No characters yet")
                }
            } else {
                LazyColumn(
                    modifier = Modifier.padding(padding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(characters, key = { it.characterKey }) { character ->
                        CharacterCard(character) { onOpen(character.characterKey) }
                    }
                }
            }
        }
    }


    @Composable
    private fun CharacterCard(character: CharacterEntity, onClick: () -> Unit) {
        Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text(character.name, style = MaterialTheme.typography.titleMedium)
                Text(
                    "${character.race.orEmpty()} ${character.characterClass.orEmpty()} · Level ${character.level}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }