package com.nuvio.app.features.shuffle

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.nuvio.app.core.ui.Chip
import com.nuvio.app.core.ui.NuvioModalBottomSheet
import com.nuvio.app.core.ui.NuvioPrimaryButton
import com.nuvio.app.core.ui.NuvioTokens
import com.nuvio.app.core.ui.dismissNuvioBottomSheet
import com.nuvio.app.core.ui.nuvio
import com.nuvio.app.core.ui.nuvioSafeBottomPadding
import com.nuvio.app.features.details.MetaDetails
import com.nuvio.app.features.details.MetaDetailsRepository
import com.nuvio.app.features.library.LibraryItem
import com.nuvio.app.features.watchprogress.WatchProgressEntry
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun MultiShowShuffleSheet(
    availableShows: List<LibraryItem>,
    progressEntries: List<WatchProgressEntry>,
    watchedKeys: Set<String>,
    onDismiss: () -> Unit,
    onPlayCandidate: (MultiShowCandidateEpisode) -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    val tokens = MaterialTheme.nuvio

    val tvShows = remember(availableShows) {
        availableShows.filter { it.type.lowercase() in setOf("series", "tv", "show", "tvshow") }
    }

    var selectedShowIds by remember {
        mutableStateOf(tvShows.map { it.id }.toSet())
    }
    var selectedSeasonsMap by remember {
        mutableStateOf<Map<String, Set<Int>>>(emptyMap())
    }
    var includeWatched by remember { mutableStateOf(false) }

    var showsMetadata by remember { mutableStateOf<Map<String, MetaDetails>>(emptyMap()) }

    LaunchedEffect(selectedShowIds) {
        withContext(Dispatchers.Default) {
            val updated = showsMetadata.toMutableMap()
            for (id in selectedShowIds) {
                if (!updated.containsKey(id)) {
                    val item = tvShows.find { it.id == id } ?: continue
                    val meta = MetaDetailsRepository.peek(item.type, item.id)
                        ?: runCatching { MetaDetailsRepository.fetch(item.type, item.id) }.getOrNull()
                    if (meta != null) {
                        updated[id] = meta
                    }
                }
            }
            showsMetadata = updated
        }
    }

    val selections = remember(selectedShowIds, selectedSeasonsMap, tvShows) {
        tvShows.filter { it.id in selectedShowIds }.map { item ->
            ShowSeasonSelection(
                contentId = item.id,
                contentType = item.type,
                showTitle = item.name,
                posterUrl = item.poster ?: item.rawPosterUrl,
                selectedSeasons = selectedSeasonsMap[item.id].orEmpty(),
                includeWatched = includeWatched,
            )
        }
    }

    val watchedByShow = remember(selectedShowIds, watchedKeys, showsMetadata) {
        selectedShowIds.associateWith { showId ->
            val meta = showsMetadata[showId] ?: return@associateWith emptySet()
            watchedShuffleEpisodes(showId, meta.type, meta.videos, watchedKeys)
        }
    }

    val progressByShow = remember(selectedShowIds, progressEntries) {
        selectedShowIds.associateWith { showId ->
            shuffleEpisodeProgress(showId, progressEntries)
        }
    }

    val picker by produceState<MultiShowEpisodePicker?>(
        initialValue = null,
        selections, showsMetadata, watchedByShow, progressByShow, includeWatched
    ) {
        value = withContext(Dispatchers.Default) {
            MultiShowEpisodePicker(
                selections = selections,
                showsMetadata = showsMetadata,
                watchedByShow = watchedByShow,
                progressByShow = progressByShow,
            )
        }
    }

    val episodeCount = picker?.count(includeWatched) ?: 0

    fun dismiss(after: () -> Unit = {}) {
        scope.launch {
            dismissNuvioBottomSheet(sheetState) {
                onDismiss()
                after()
            }
        }
    }

    NuvioModalBottomSheet(
        onDismissRequest = { dismiss() },
        sheetState = sheetState,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 640.dp)
                .imePadding()
                .navigationBarsPadding()
                .padding(horizontal = tokens.spacing.sheetPadding)
                .padding(bottom = nuvioSafeBottomPadding(tokens.spacing.sheetPadding)),
            verticalArrangement = Arrangement.spacedBy(NuvioTokens.Space.s12),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(NuvioTokens.Space.s8),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = Icons.Default.Shuffle,
                        contentDescription = "Shuffle",
                        tint = tokens.colors.accent,
                    )
                    Text(
                        text = "Multi-Show Random Shuffle",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = tokens.colors.textPrimary,
                    )
                }
                IconButton(onClick = { dismiss() }) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        tint = tokens.colors.textMuted,
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Include Watched Episodes",
                    style = MaterialTheme.typography.bodyMedium,
                    color = tokens.colors.textPrimary,
                )
                Switch(
                    checked = includeWatched,
                    onCheckedChange = { includeWatched = it },
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Select Shows (${selectedShowIds.size}/${tvShows.size})",
                    style = MaterialTheme.typography.labelLarge,
                    color = tokens.colors.textSecondary,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(NuvioTokens.Space.s8)) {
                    Text(
                        text = "Select All",
                        style = MaterialTheme.typography.labelSmall,
                        color = tokens.colors.accent,
                        modifier = Modifier.clickable { selectedShowIds = tvShows.map { it.id }.toSet() },
                    )
                    Text(
                        text = "Clear All",
                        style = MaterialTheme.typography.labelSmall,
                        color = tokens.colors.textMuted,
                        modifier = Modifier.clickable { selectedShowIds = emptySet() },
                    )
                }
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f, fill = false),
                verticalArrangement = Arrangement.spacedBy(NuvioTokens.Space.s8),
            ) {
                items(tvShows, key = { it.id }) { show ->
                    val isSelected = show.id in selectedShowIds
                    val meta = showsMetadata[show.id]
                    val seasons = remember(meta) {
                        meta?.videos
                            ?.mapNotNull { it.season }
                            ?.filter { it > 0 }
                            ?.distinct()
                            ?.sorted()
                            .orEmpty()
                    }
                    val selectedSeasons = selectedSeasonsMap[show.id].orEmpty()

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(NuvioTokens.Radius.md))
                            .background(if (isSelected) tokens.colors.surfaceElevated else tokens.colors.surface)
                            .padding(NuvioTokens.Space.s8),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    selectedShowIds = if (isSelected) {
                                        selectedShowIds - show.id
                                    } else {
                                        selectedShowIds + show.id
                                    }
                                },
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(NuvioTokens.Space.s8),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(if (isSelected) tokens.colors.accent else tokens.colors.borderDefault),
                                contentAlignment = Alignment.Center,
                            ) {
                                if (isSelected) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        tint = Color.Black,
                                        modifier = Modifier.size(16.dp),
                                    )
                                }
                            }

                            AsyncImage(
                                model = show.poster ?: show.rawPosterUrl,
                                contentDescription = show.name,
                                modifier = Modifier
                                    .size(36.dp, 54.dp)
                                    .clip(RoundedCornerShape(NuvioTokens.Radius.sm)),
                            )

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = show.name,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = tokens.colors.textPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    text = if (selectedSeasons.isEmpty()) "All Seasons" else "Seasons: ${selectedSeasons.joinToString()}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = tokens.colors.textMuted,
                                )
                            }
                        }

                        if (isSelected && seasons.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(NuvioTokens.Space.s4))
                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(NuvioTokens.Space.s4),
                                modifier = Modifier.padding(start = 32.dp),
                            ) {
                                item {
                                    Chip(
                                        label = "All",
                                        selected = selectedSeasons.isEmpty(),
                                        onClick = {
                                            selectedSeasonsMap = selectedSeasonsMap - show.id
                                        },
                                    )
                                }
                                items(seasons) { seasonNum ->
                                    val seasonSelected = seasonNum in selectedSeasons
                                    Chip(
                                        label = "S$seasonNum",
                                        selected = seasonSelected,
                                        onClick = {
                                            val current = selectedSeasonsMap[show.id].orEmpty()
                                            val next = if (seasonSelected) current - seasonNum else current + seasonNum
                                            selectedSeasonsMap = if (next.isEmpty()) {
                                                selectedSeasonsMap - show.id
                                            } else {
                                                selectedSeasonsMap + (show.id to next)
                                            }
                                        },
                                    )
                                }
                            }
                        }
                    }
                }
            }

            NuvioPrimaryButton(
                text = if (episodeCount > 0) "Play Random Episode ($episodeCount available)" else "No Episodes Matching Criteria",
                enabled = episodeCount > 0 && selectedShowIds.isNotEmpty(),
                onClick = {
                    val picked = picker?.pick(includeWatched)
                    if (picked != null) {
                        dismiss { onPlayCandidate(picked) }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}
