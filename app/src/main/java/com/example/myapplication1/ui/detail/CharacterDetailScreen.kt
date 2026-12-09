package com.example.myapplication1.ui.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.myapplication1.MyApplication

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterDetailScreen(
    characterId: Int,
    onBack: () -> Unit
) {
    val app = LocalContext.current.applicationContext as MyApplication
    val viewModel: CharacterDetailViewModel = viewModel(
        key = "detail_$characterId",
        factory = CharacterDetailViewModel.factory(
            characterId = characterId,
            repository = app.container.characterRepository
        )
    )
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(state.detail?.character?.name ?: "Персонаж") },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text("Назад") }
                }
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            when {
                state.isLoading -> CircularProgressIndicator(Modifier.align(Alignment.Center))

                state.error != null -> Column(
                    modifier = Modifier.align(Alignment.Center).padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(state.error!!, color = MaterialTheme.colorScheme.error)
                    Spacer(Modifier.height(12.dp))
                    Button(onClick = { viewModel.load() }) { Text("Повторить") }
                }

                state.detail != null -> {
                    val detail = state.detail!!
                    val character = detail.character

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        item {
                            AsyncImage(
                                model = character.image,
                                contentDescription = character.name,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxWidth().height(280.dp)
                            )
                        }
                        item {
                            Text(character.name, style = MaterialTheme.typography.headlineMedium)
                        }
                        item {
                            InfoLine("Статус", character.status)
                            InfoLine("Вид", character.species)
                            if (character.type.isNotBlank()) InfoLine("Тип", character.type)
                            InfoLine("Пол", character.gender)
                            character.location?.let { InfoLine("Локация", it.name) }
                        }
                        item {
                            HorizontalDivider(Modifier.padding(vertical = 8.dp))
                            Text(
                                "Появлялся в эпизодах (${detail.episodes.size})",
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                        items(detail.episodes, key = { it.id }) { episode ->
                            Card(Modifier.fillMaxWidth()) {
                                Column(Modifier.padding(12.dp)) {
                                    Text(episode.name, style = MaterialTheme.typography.bodyLarge)
                                    Text(
                                        "${episode.episode} • ${episode.airDate}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun InfoLine(label: String, value: String) {
    Text("$label: $value", style = MaterialTheme.typography.bodyMedium)
}