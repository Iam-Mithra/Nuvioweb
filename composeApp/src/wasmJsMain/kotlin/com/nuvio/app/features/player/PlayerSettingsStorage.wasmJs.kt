package com.nuvio.app.features.player

import kotlinx.browser.localStorage
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject

internal actual object PlayerSettingsStorage {
    actual fun loadPendingExternalPlayback(): String? = null
    actual fun savePendingExternalPlayback(value: String?) {}
    actual fun loadPlaybackBrightness(): Float? = null
    actual fun savePlaybackBrightness(level: Float) {}
    actual fun loadUseLegacyPlayerLayout(): Boolean? = null
    actual fun saveUseLegacyPlayerLayout(enabled: Boolean) {}
    actual fun loadShowLoadingOverlay(): Boolean? = null
    actual fun saveShowLoadingOverlay(enabled: Boolean) {}
    actual fun loadAutoSwitchPlaybackEngineOnError(): Boolean? = null
    actual fun saveAutoSwitchPlaybackEngineOnError(enabled: Boolean) {}
    actual fun loadStreamAutoPlayFallbackOnFailure(): Boolean? = null
    actual fun saveStreamAutoPlayFallbackOnFailure(enabled: Boolean) {}
    actual fun loadStreamAutoPlayFallbackMaxSources(): Int? = null
    actual fun saveStreamAutoPlayFallbackMaxSources(count: Int) {}
    actual fun loadStreamAutoPlayFallbackStartupTimeoutSeconds(): Int? = null
    actual fun saveStreamAutoPlayFallbackStartupTimeoutSeconds(seconds: Int) {}
    actual fun loadShowPlayerLoadingStatus(): Boolean? = null
    actual fun saveShowPlayerLoadingStatus(enabled: Boolean) {}
    actual fun loadPauseOverlayEnabled(): Boolean? = null
    actual fun savePauseOverlayEnabled(enabled: Boolean) {}
    actual fun loadShowParentalGuide(): Boolean? = null
    actual fun saveShowParentalGuide(enabled: Boolean) {}
    actual fun loadResizeMode(): String? = null
    actual fun saveResizeMode(mode: String) {}
    actual fun loadHoldToSpeedEnabled(): Boolean? = null
    actual fun saveHoldToSpeedEnabled(enabled: Boolean) {}
    actual fun loadHoldToSpeedValue(): Float? = null
    actual fun saveHoldToSpeedValue(speed: Float) {}
    actual fun loadTouchGesturesEnabled(): Boolean? = null
    actual fun saveTouchGesturesEnabled(enabled: Boolean) {}
    actual fun loadExternalPlayerEnabled(): Boolean? = null
    actual fun saveExternalPlayerEnabled(enabled: Boolean) {}
    actual fun loadExternalPlayerForwardSubtitles(): Boolean? = null
    actual fun saveExternalPlayerForwardSubtitles(enabled: Boolean) {}
    actual fun loadExternalPlayerSendSkipSegments(): Boolean? = null
    actual fun saveExternalPlayerSendSkipSegments(enabled: Boolean) {}
    actual fun loadExternalPlayerId(): String? = null
    actual fun saveExternalPlayerId(playerId: String?) {}
    actual fun loadPreferredAudioLanguage(): String? = null
    actual fun savePreferredAudioLanguage(language: String) {}
    actual fun loadSecondaryPreferredAudioLanguage(): String? = null
    actual fun saveSecondaryPreferredAudioLanguage(language: String?) {}
    actual fun loadPreferredSubtitleLanguage(): String? = null
    actual fun savePreferredSubtitleLanguage(language: String) {}
    actual fun loadSecondaryPreferredSubtitleLanguage(): String? = null
    actual fun saveSecondaryPreferredSubtitleLanguage(language: String?) {}
    actual fun loadSubtitleTextColor(): String? = null
    actual fun saveSubtitleTextColor(colorHex: String) {}
    actual fun loadSubtitleBackgroundColor(): String? = null
    actual fun saveSubtitleBackgroundColor(colorHex: String) {}
    actual fun loadSubtitleAppearance(): String? = null
    actual fun saveSubtitleAppearance(value: String) {}
    actual fun loadAssSubtitleStyle(): String? = null
    actual fun saveAssSubtitleStyle(value: String) {}
    actual fun loadSubtitleOutlineColor(): String? = null
    actual fun saveSubtitleOutlineColor(colorHex: String) {}
    actual fun loadSubtitleOutlineEnabled(): Boolean? = null
    actual fun saveSubtitleOutlineEnabled(enabled: Boolean) {}
    actual fun loadSubtitleOutlineWidth(): Int? = null
    actual fun saveSubtitleOutlineWidth(width: Int) {}
    actual fun loadSubtitleBold(): Boolean? = null
    actual fun saveSubtitleBold(enabled: Boolean) {}
    actual fun loadSubtitleFontSizeSp(): Int? = null
    actual fun saveSubtitleFontSizeSp(fontSizeSp: Int) {}
    actual fun loadSubtitleBottomOffset(): Int? = null
    actual fun saveSubtitleBottomOffset(bottomOffset: Int) {}
    actual fun loadSubtitleStripSdh(): Boolean? = null
    actual fun saveSubtitleStripSdh(enabled: Boolean) {}
    actual fun loadSubtitleUseForcedSubtitles(): Boolean? = null
    actual fun saveSubtitleUseForcedSubtitles(enabled: Boolean) {}
    actual fun loadSubtitleShowOnlyPreferredLanguages(): Boolean? = null
    actual fun saveSubtitleShowOnlyPreferredLanguages(enabled: Boolean) {}
    actual fun loadStreamReuseLastLinkEnabled(): Boolean? = null
    actual fun saveStreamReuseLastLinkEnabled(enabled: Boolean) {}
    actual fun loadStreamReuseLastLinkCacheHours(): Int? = null
    actual fun saveStreamReuseLastLinkCacheHours(hours: Int) {}
    actual fun loadAndroidPlaybackEngine(): String? = null
    actual fun saveAndroidPlaybackEngine(engine: String) {}
    actual fun loadAndroidLibmpvVideoOutput(): String? = null
    actual fun saveAndroidLibmpvVideoOutput(output: String) {}
    actual fun loadAndroidLibmpvHardwareDecodingEnabled(): Boolean? = null
    actual fun saveAndroidLibmpvHardwareDecodingEnabled(enabled: Boolean) {}
    actual fun loadAndroidLibmpvYuv420pEnabled(): Boolean? = null
    actual fun loadAndroidExoChaptersEnabled(): Boolean? = null
    actual fun loadChapterTitleEnabled(): Boolean? = null
    actual fun saveAndroidLibmpvYuv420pEnabled(enabled: Boolean) {}
    actual fun saveAndroidExoChaptersEnabled(enabled: Boolean) {}
    actual fun saveChapterTitleEnabled(enabled: Boolean) {}
    actual fun loadRememberAudioDelayPerDevice(): Boolean? = null
    actual fun saveRememberAudioDelayPerDevice(enabled: Boolean) {}
    actual fun loadPersistAudioAmplification(): Boolean? = null
    actual fun savePersistAudioAmplification(enabled: Boolean) {}
    actual fun loadAudioAmplificationDb(): Int? = null
    actual fun saveAudioAmplificationDb(db: Int) {}
    actual fun loadDownmixEnabled(): Boolean? = null
    actual fun saveDownmixEnabled(enabled: Boolean) {}
    actual fun loadAudioOutputChannels(): String? = null
    actual fun saveAudioOutputChannels(value: String) {}
    actual fun loadMaintainOriginalAudioOnDownmix(): Boolean? = null
    actual fun saveMaintainOriginalAudioOnDownmix(enabled: Boolean) {}
    actual fun loadCenterMixLevelDb(): Int? = null
    actual fun saveCenterMixLevelDb(db: Int) {}
    actual fun loadNightMode(): String? = null
    actual fun saveNightMode(value: String) {}
    actual fun loadDecoderPriority(): Int? = null
    actual fun saveDecoderPriority(priority: Int) {}
    actual fun loadMapDV7ToHevc(): Boolean? = null
    actual fun saveMapDV7ToHevc(enabled: Boolean) {}
    actual fun loadTunnelingEnabled(): Boolean? = null
    actual fun saveTunnelingEnabled(enabled: Boolean) {}
    actual fun loadExoNativeMemoryEnabled(): Boolean? = null
    actual fun saveExoNativeMemoryEnabled(enabled: Boolean) {}
    actual fun loadVodCacheEnabled(): Boolean? = null
    actual fun saveVodCacheEnabled(enabled: Boolean) {}
    actual fun loadVodCacheSizeMode(): String? = null
    actual fun saveVodCacheSizeMode(mode: String) {}
    actual fun loadVodCacheSizeMb(): Int? = null
    actual fun saveVodCacheSizeMb(sizeMb: Int) {}
    actual fun loadBufferEngineEnabled(): Boolean? = null
    actual fun saveBufferEngineEnabled(enabled: Boolean) {}
    actual fun loadMinBufferMs(): Int? = null
    actual fun saveMinBufferMs(value: Int) {}
    actual fun loadMaxBufferMs(): Int? = null
    actual fun saveMaxBufferMs(value: Int) {}
    actual fun loadBufferForPlaybackMs(): Int? = null
    actual fun saveBufferForPlaybackMs(value: Int) {}
    actual fun loadBufferForPlaybackAfterRebufferMs(): Int? = null
    actual fun saveBufferForPlaybackAfterRebufferMs(value: Int) {}
    actual fun loadBackBufferDurationMs(): Int? = null
    actual fun saveBackBufferDurationMs(value: Int) {}
    actual fun loadTargetBufferSizeMb(): Int? = null
    actual fun saveTargetBufferSizeMb(value: Int) {}
    actual fun loadStreamAutoPlayMode(): String? = null
    actual fun saveStreamAutoPlayMode(mode: String) {}
    actual fun loadStreamAutoPlaySource(): String? = null
    actual fun saveStreamAutoPlaySource(source: String) {}
    actual fun loadStreamAutoPlaySelectedAddons(): Set<String>? = null
    actual fun saveStreamAutoPlaySelectedAddons(addons: Set<String>) {}
    actual fun loadStreamAutoPlaySelectedPlugins(): Set<String>? = null
    actual fun saveStreamAutoPlaySelectedPlugins(plugins: Set<String>) {}
    actual fun loadStreamAutoPlayRegex(): String? = null
    actual fun saveStreamAutoPlayRegex(regex: String) {}
    actual fun loadStreamAutoPlayTimeoutSeconds(): Int? = null
    actual fun saveStreamAutoPlayTimeoutSeconds(seconds: Int) {}
    actual fun loadSkipIntroEnabled(): Boolean? = null
    actual fun loadAutoSkipMovieCredits(): Boolean? = null
    actual fun loadAutoSkipSegmentTypes(): Set<String>? = null
    actual fun saveAutoSkipSegmentTypes(types: Set<String>) {}
    actual fun saveAutoSkipMovieCredits(enabled: Boolean) {}
    actual fun loadAutoSkipPostCredits(): Boolean? = null
    actual fun saveAutoSkipPostCredits(enabled: Boolean) {}
    actual fun saveSkipIntroEnabled(enabled: Boolean) {}
    actual fun loadAnimeSkipEnabled(): Boolean? = null
    actual fun saveAnimeSkipEnabled(enabled: Boolean) {}
    actual fun loadAnimeSkipClientId(): String? = null
    actual fun saveAnimeSkipClientId(clientId: String) {}
    actual fun loadIntroDbApiKey(): String? = null
    actual fun saveIntroDbApiKey(apiKey: String) {}
    actual fun loadIntroSubmitEnabled(): Boolean? = null
    actual fun saveIntroSubmitEnabled(enabled: Boolean) {}
    actual fun loadStreamAutoPlayNextEpisodeEnabled(): Boolean? = null
    actual fun saveStreamAutoPlayNextEpisodeEnabled(enabled: Boolean) {}
    actual fun loadStreamAutoPlayNextEpisodeFallbackEnabled(): Boolean? = null
    actual fun saveStreamAutoPlayNextEpisodeFallbackEnabled(enabled: Boolean) {}
    actual fun loadStreamAutoPlayPreferBingeGroup(): Boolean? = null
    actual fun saveStreamAutoPlayPreferBingeGroup(enabled: Boolean) {}
    actual fun loadStreamAutoPlayReuseBingeGroup(): Boolean? = null
    actual fun saveStreamAutoPlayReuseBingeGroup(enabled: Boolean) {}
    actual fun loadNextEpisodeThresholdMode(): String? = null
    actual fun saveNextEpisodeThresholdMode(mode: String) {}
    actual fun loadNextEpisodeThresholdPercent(): Float? = null
    actual fun saveNextEpisodeThresholdPercent(percent: Float) {}
    actual fun loadNextEpisodeThresholdMinutesBeforeEnd(): Float? = null
    actual fun saveNextEpisodeThresholdMinutesBeforeEnd(minutes: Float) {}
    actual fun loadPreloadNextEpisodeSources(): Boolean? = null
    actual fun savePreloadNextEpisodeSources(enabled: Boolean) {}
    actual fun loadStillWatchingEnabled(): Boolean? = null
    actual fun saveStillWatchingEnabled(enabled: Boolean) {}
    actual fun loadStillWatchingEpisodeThreshold(): Int? = null
    actual fun saveStillWatchingEpisodeThreshold(threshold: Int) {}
    actual fun loadUseLibass(): Boolean? = null
    actual fun saveUseLibass(enabled: Boolean) {}
    actual fun loadLibassRenderType(): String? = null
    actual fun saveLibassRenderType(renderType: String) {}
    actual fun loadLibassRenderScale(): String? = null
    actual fun saveLibassRenderScale(scale: String) {}
    actual fun loadLibassRenderMode(): String? = null
    actual fun saveLibassRenderMode(mode: String) {}
    actual fun loadIosVideoOutputPreset(): String? = null
    actual fun saveIosVideoOutputPreset(preset: String) {}
    actual fun loadIosToneMappingMode(): String? = null
    actual fun saveIosToneMappingMode(mode: String) {}
    actual fun loadIosTargetPrimaries(): String? = null
    actual fun saveIosTargetPrimaries(primaries: String) {}
    actual fun loadIosTargetTransfer(): String? = null
    actual fun saveIosTargetTransfer(transfer: String) {}
    actual fun loadIosHardwareDecoderMode(): String? = null
    actual fun saveIosHardwareDecoderMode(mode: String) {}
    actual fun loadIosAudioOutputMode(): String? = null
    actual fun saveIosAudioOutputMode(mode: String) {}
    actual fun loadIosExtendedDynamicRangeEnabled(): Boolean? = null
    actual fun saveIosExtendedDynamicRangeEnabled(enabled: Boolean) {}
    actual fun loadIosTargetColorspaceHintEnabled(): Boolean? = null
    actual fun saveIosTargetColorspaceHintEnabled(enabled: Boolean) {}
    actual fun loadIosHdrComputePeakEnabled(): Boolean? = null
    actual fun saveIosHdrComputePeakEnabled(enabled: Boolean) {}
    actual fun loadIosDebandEnabled(): Boolean? = null
    actual fun saveIosDebandEnabled(enabled: Boolean) {}
    actual fun loadIosInterpolationEnabled(): Boolean? = null
    actual fun saveIosInterpolationEnabled(enabled: Boolean) {}
    actual fun loadIosBrightness(): Int? = null
    actual fun saveIosBrightness(value: Int) {}
    actual fun loadIosContrast(): Int? = null
    actual fun saveIosContrast(value: Int) {}
    actual fun loadIosSaturation(): Int? = null
    actual fun saveIosSaturation(value: Int) {}
    actual fun loadIosGamma(): Int? = null
    actual fun saveIosGamma(value: Int) {}
    actual fun exportToSyncPayload(): JsonObject = buildJsonObject {}
    actual fun replaceFromSyncPayload(payload: JsonObject) {}
}
