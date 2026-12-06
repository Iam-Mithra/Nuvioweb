package com.nuvio.app.features.usenet

import com.nuvio.app.features.streams.AddonStreamGroup
import com.nuvio.app.features.streams.StreamItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.emptyFlow

internal actual fun isValidRankingPattern(value: String): Boolean = true

internal actual object UsenetPlatform {
    actual val isSupported: Boolean = false
    actual fun loadSources(profileId: Int): UsenetSourceConfiguration = UsenetSourceConfiguration()
    actual fun saveSources(profileId: Int, value: UsenetSourceConfiguration) {}
    actual fun removeProfile(profileId: Int) {}
    actual fun clearAll() {}
    actual fun loadEngineSettings(): UsenetConfiguration = UsenetConfiguration()
    actual fun saveEngineSettings(value: UsenetConfiguration) {}
    actual suspend fun testProvider(provider: UsenetProvider, allowPrivateNetwork: Boolean): UsenetProviderTestResult = UsenetProviderTestResult.UNREACHABLE
    actual suspend fun testIndexer(indexer: UsenetIndexer): Boolean = false
    actual suspend fun tuneProvider(
        provider: UsenetProvider,
        allowPrivateNetwork: Boolean,
        pipeline: Int,
        onProgress: (TuneProgress) -> Unit,
    ): TuneOutcome = TuneOutcome.Failed(TuneFailure.CONNECT, UsenetProviderTestResult.UNREACHABLE)
    actual val indexerStatusChanges: StateFlow<Int> = MutableStateFlow(0)
    actual fun indexerStatus(indexer: UsenetIndexer): UsenetIndexerStatus = UsenetIndexerStatus()
    actual fun search(
        config: UsenetSourceConfiguration,
        type: String,
        videoId: String,
        season: Int?,
        episode: Int?,
        groupName: String,
        contentId: String?,
    ): Flow<UsenetSearchUpdate> = emptyFlow()
    actual val outcomeChanges: StateFlow<Int> = MutableStateFlow(0)
    actual fun arrangeOutcomes(groups: List<AddonStreamGroup>, availableFirst: Boolean): List<AddonStreamGroup> = groups
    actual suspend fun prepare(stream: StreamItem, season: Int?, episode: Int?, profileId: Int): StreamItem = stream
    actual fun release(url: String?) {}
    actual fun restoredStream(nzbUrl: String, name: String, title: String?, size: Long?, publishedAt: Long?, series: Boolean): StreamItem? = null
    actual fun prefetch(owner: Any, stream: StreamItem, season: Int?, episode: Int?, profileId: Int) {}
    actual fun cancelPrefetch(owner: Any) {}
    actual fun isEngineUrl(url: String?): Boolean = false
    actual fun onFirstFrame(url: String?) {}
    actual fun markStartup(url: String, name: String) {}
    actual fun markStartupValue(url: String, name: String, value: Long) {}
    actual val lastStartupReport: StateFlow<String> = MutableStateFlow("")
    actual val statsRevision: StateFlow<Int> = MutableStateFlow(0)
    actual fun stats(indexers: List<UsenetIndexer>, providers: List<UsenetProvider>): UsenetStatsSnapshot = UsenetStatsSnapshot()
    actual fun setStatsPeriod(period: StatsPeriod) {}
    actual fun setStatsContent(content: StatsContent) {}
    actual fun resetStats() {}
    actual fun onPlaybackFailure(url: String?, failure: String?) {}
    actual fun onAppForegrounded() {}
    actual fun onAppBackgrounded() {}
    actual fun clockTime(epochMs: Long): String = ""
    actual fun dateTime(epochMs: Long): String = ""
    actual fun previewRanking(profile: StreamRankingProfile, samples: List<RankingSample>, mediaType: String): RankingPreview? = null
}
