package hr.algebra.dnd5e.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import hr.algebra.dnd5e.ui.components.DndTopBar
import hr.algebra.dnd5e.ui.components.EmptyState


@Composable
fun PlaceholderScreen(title: String, onBack: () -> Unit) {
    Scaffold(
        topBar = {DndTopBar(title = title, onBack = onBack)},
        ){ padding ->
        EmptyState("$title - coming soon", Modifier.padding(padding))
    }
}