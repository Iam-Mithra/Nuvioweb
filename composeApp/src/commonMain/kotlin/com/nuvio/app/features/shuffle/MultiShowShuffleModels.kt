package com.nuvio.app.features.shuffle

import kotlinx.serialization.Serializable

@Serializable
data class ShowSeasonSelection(
    val contentId: String,
    val contentType: String = "series",
    val showTitle: String,
    val posterUrl: String? = null,
    val selectedSeasons: Set<Int> = emptySet(),
    val includeWatched: Boolean = false,
) {
    val allSeasonsSelected: Boolean
        get() = selectedSeasons.isEmpty()
}

@Serializable
data class MultiShowShufflePreset(
    val id: String,
    val name: String,
    val selections: List<ShowSeasonSelection>,
    val includeWatchedGlobal: Boolean = false,
)
