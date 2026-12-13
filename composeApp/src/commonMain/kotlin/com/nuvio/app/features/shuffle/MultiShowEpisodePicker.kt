package com.nuvio.app.features.shuffle

import com.nuvio.app.features.details.MetaDetails
import com.nuvio.app.features.details.MetaVideo
import com.nuvio.app.features.details.filterUnavailableFutureSeasons
import com.nuvio.app.features.details.isReleasedBy
import com.nuvio.app.features.watchprogress.CurrentDateProvider
import com.nuvio.app.features.watchprogress.WatchProgressEntry
import kotlin.random.Random

data class MultiShowCandidateEpisode(
    val parentMetaId: String,
    val parentMetaType: String,
    val parentShowTitle: String,
    val parentPosterUrl: String?,
    val video: MetaVideo,
    val isWatched: Boolean,
)

internal class MultiShowEpisodePicker(
    selections: List<ShowSeasonSelection>,
    showsMetadata: Map<String, MetaDetails>,
    watchedByShow: Map<String, Set<Pair<Int, Int>>>,
    progressByShow: Map<String, Map<Pair<Int, Int>, WatchProgressEntry>>,
    private val random: Random = Random.Default,
    todayIsoDate: String = CurrentDateProvider.todayIsoDate(),
) {
    private val candidatePool: List<MultiShowCandidateEpisode>

    init {
        val candidates = mutableListOf<MultiShowCandidateEpisode>()
        for (selection in selections) {
            val meta = showsMetadata[selection.contentId] ?: continue
            val watched = watchedByShow[selection.contentId].orEmpty()
            val progress = progressByShow[selection.contentId].orEmpty()
            val completedKeys = watched + progress.filterValues { it.isEffectivelyCompleted }.keys

            val validVideos = meta.videos
                .filter { (it.season ?: 0) > 0 && (it.episode ?: 0) > 0 && it.id.isNotBlank() }
                .filterUnavailableFutureSeasons(todayIsoDate)
                .filter { it.isReleasedBy(todayIsoDate) }
                .distinctBy { it.season to it.episode }
                .distinctBy { it.id }

            val filteredBySeason = if (selection.selectedSeasons.isEmpty()) {
                validVideos
            } else {
                validVideos.filter { (it.season ?: 0) in selection.selectedSeasons }
            }

            for (video in filteredBySeason) {
                val isWatched = (video.season to video.episode) in completedKeys
                candidates.add(
                    MultiShowCandidateEpisode(
                        parentMetaId = selection.contentId,
                        parentMetaType = selection.contentType,
                        parentShowTitle = selection.showTitle.ifBlank { meta.name },
                        parentPosterUrl = selection.posterUrl ?: meta.poster,
                        video = video,
                        isWatched = isWatched,
                    )
                )
            }
        }
        candidatePool = candidates
    }

    private val shownIds = mutableSetOf<String>()
    private var lastPickedId: String? = null

    fun candidates(includeWatched: Boolean): List<MultiShowCandidateEpisode> =
        if (includeWatched) candidatePool else candidatePool.filterNot { it.isWatched }

    fun count(includeWatched: Boolean): Int = candidates(includeWatched).size

    fun pick(includeWatched: Boolean): MultiShowCandidateEpisode? {
        val pool = candidates(includeWatched)
        if (pool.isEmpty()) return null
        val unseen = pool.filterNot { it.video.id in shownIds }
        val selectable = unseen.ifEmpty {
            shownIds.removeAll(pool.map { it.video.id }.toSet())
            pool.filterNot { it.video.id == lastPickedId }.ifEmpty { pool }
        }
        return selectable.random(random).also {
            shownIds.add(it.video.id)
            lastPickedId = it.video.id
        }
    }
}
