package hr.algebra.dnd5e.ui.library

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import hr.algebra.dnd5e.model.content.ContentDetail
import hr.algebra.dnd5e.ui.components.DndTopBar
import hr.algebra.dnd5e.ui.components.EmptyState


@Composable
fun LibraryScreen(
    onBack: () -> Unit,
    viewModel: LibraryViewModel = viewModel(factory = LibraryViewModel.Factory)
) {
    val items by viewModel.items.collectAsStateWithLifecycle()
    val selectedType by viewModel.selectedType.collectAsStateWithLifecycle()
    val query by viewModel.searchQuery.collectAsStateWithLifecycle()
    val state = viewModel.uiState

    Scaffold(
        topBar = {
            DndTopBar(
                title = "Library",
                onBack = onBack,
                actions = {
                    if (state.isSyncing) {
                        CircularProgressIndicator(
                            modifier = Modifier.padding(12.dp).size(24.dp),
                            strokeWidth = 2.dp
                        )
                    } else {
                        IconButton(onClick = viewModel::sync) {
                            Icon(Icons.Default.Refresh, contentDescription = "Sync")
                        }
                    }
                }
            )
        }
    ) { padding ->
        Column(Modifier.padding(padding)) {
            PrimaryScrollableTabRow(selectedTabIndex = viewModel.tabs.indexOfFirst { it.first == selectedType }) {
                viewModel.tabs.forEach { (type, label) ->
                    Tab(
                        selected = type == selectedType,
                        onClick = { viewModel.selectType(type) },
                        text = { Text(label) }
                    )
                }
            }

            OutlinedTextField(
                value = query,
                onValueChange = viewModel::onSearchChange,
                placeholder = { Text("Search") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )

            state.error?.let {
                Text(
                    it,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            if (items.isEmpty()) {
                EmptyState(if (query.isBlank()) "Nothing here yet. Tap sync to download content." else "No results")
            } else if (selectedType == "Spell") {
                SpellList(items)
            } else {
                ContentList(items)
            }
        }
    }
}

@Composable
private fun ContentList(items: List<LibraryItem>) {
    LazyColumn(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(items, key = { "${it.entity.sourceKey}/${it.entity.contentKey}" }) {
            ContentRow(it)
        }
    }
}

@Composable
private fun SpellList(items: List<LibraryItem>) {
    val byLevel = items
        .groupBy { (it.detail as? ContentDetail.Spell)?.data?.level ?: 0 }
        .toSortedMap()

    LazyColumn(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        byLevel.forEach { (level, spells) ->
            item(key = "level-$level") {
                LevelHeader(level, spells.size)
            }
            items(spells, key = { "${it.entity.sourceKey}/${it.entity.contentKey}" }) {
                ContentRow(it)
            }
        }
    }
}

@Composable
private fun LevelHeader(level: Int, count: Int) {
    val title = when (level) {
        0 -> "Cantrips"
        1 -> "1st level"
        2 -> "2nd level"
        3 -> "3rd level"
        else -> "${level}th level"
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        verticalAlignment = Alignment.Bottom
    ) {
        Text(title, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
        Text("$count spells", style = MaterialTheme.typography.bodySmall)
    }
    HorizontalDivider(Modifier.padding(top = 4.dp))
}

@Composable
private fun ContentRow(item: LibraryItem) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(item.entity.name, style = MaterialTheme.typography.titleMedium)
                if (item.summary.isNotBlank()) {
                    Text(item.summary, style = MaterialTheme.typography.bodyMedium)
                }
            }
            SourceTag(if (item.entity.isOwn) "Mine" else "SRD")
        }
    }
}

@Composable
private fun SourceTag(label: String) {
    Text(
        text = label,
        style = MaterialTheme.typography.labelSmall,
        modifier = Modifier
            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(10.dp))
            .padding(horizontal = 8.dp, vertical = 2.dp)
    )
}