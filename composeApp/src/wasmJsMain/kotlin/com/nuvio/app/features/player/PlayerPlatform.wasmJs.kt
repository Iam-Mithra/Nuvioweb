package com.nuvio.app.features.player

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily

internal actual object ExternalPlayerPlatform {
    actual fun defaultPlayerId(): String? = null
    actual fun availablePlayers(): List<ExternalPlayerApp> = emptyList()
    actual fun open(request: ExternalPlayerPlaybackRequest, playerId: String?): ExternalPlayerOpenResult =
        ExternalPlayerOpenResult.NoPlayerAvailable
    actual fun buildIntent(request: ExternalPlayerPlaybackRequest, playerId: String?): ExternalPlayerIntentResult =
        ExternalPlayerIntentResult.Failed
}

@Composable
actual fun rememberExternalPlayerLauncher(
    onResult: (ExternalPlaybackResult?) -> Unit,
): (ExternalPlayerIntentResult.Success) -> Boolean = { false }

internal actual fun applyExoPlayerNativeMemory(enabled: Boolean) {}
internal actual fun isExoNativeMemorySupported(): Boolean = false
internal actual fun exoNativeMemoryInfo(): ExoNativeMemoryInfo? = null
internal actual fun playbackCacheUsableSpaceBytes(): Long = 0L

internal actual fun playbackHeapBufferMaxMb(): Int = 256

@Composable
actual fun PlatformPlayerSurface(
    sourceUrl: String,
    sourceAudioUrl: String?,
    sourceHeaders: Map<String, String>,
    sourceResponseHeaders: Map<String, String>,
    clearKeys: String?,
    externalSubtitles: List<com.nuvio.app.features.streams.StreamSubtitle>,
    streamType: String?,
    useYoutubeChunkedPlayback: Boolean,
    modifier: Modifier,
    playWhenReady: Boolean,
    initialPositionMs: Long?,
    initialPositionRequestKey: String?,
    resizeMode: PlayerResizeMode,
    playbackEngine: AndroidPlaybackEngine?,
    useNativeController: Boolean,
    onInitialPositionHandled: (key: String, handled: Boolean) -> Unit,
    onControllerReady: (PlayerEngineController) -> Unit,
    onSnapshot: (PlayerPlaybackSnapshot) -> Unit,
    onError: (String?) -> Unit,
) {
}

internal actual object DeviceLanguagePreferences {
    actual fun preferredLanguageCodes(): List<String> = emptyList()
}

@Composable actual fun LockPlayerToLandscape() {}
@Composable actual fun FullscreenPlayerDialog(onDismiss: () -> Unit, content: @Composable () -> Unit) { content() }
@Composable actual fun HidePlayerSystemBars() {}
@Composable actual fun EnterImmersivePlayerMode(keepScreenAwake: Boolean) {}
@Composable actual fun ManagePlayerPictureInPicture(isPlaying: Boolean, videoSize: androidx.compose.ui.unit.IntSize) {}
@Composable actual fun rememberIsInPictureInPicture(): Boolean = false
@Composable internal actual fun rememberAudioOutputKey(enabled: Boolean): String? = null
@Composable internal actual fun rememberPlatformPlayerGestureController(): PlayerGestureController? = null

internal actual object PlayerTrackPreferenceStorage {
    actual fun load(contentId: String): PersistedPlayerTrackPreference? = null
    actual fun save(contentId: String, preference: PersistedPlayerTrackPreference) {}
    actual fun loadSubtitleDelayMs(videoId: String): Int? = null
    actual fun saveSubtitleDelayMs(videoId: String, delayMs: Int) {}
    actual fun loadAudioDelayMs(audioOutputKey: String): Int? = null
    actual fun saveAudioDelayMs(audioOutputKey: String, delayMs: Int) {}
}

actual object SubtitleCacheProvider {
    actual suspend fun cacheForExternalPlayer(subtitles: List<SubtitleInput>): List<SubtitleInput>? = subtitles
}

internal actual object SubtitleFontStorage {
    actual fun defaultFamily(): FontFamily = FontFamily.SansSerif
    actual fun read(name: String): ByteArray? = null
    actual fun write(name: String, bytes: ByteArray) {}
    actual fun remove(name: String) {}
    actual fun fontFamily(id: String): FontFamily? = null
}

@Composable
internal actual fun rememberSubtitleFontImporter(onResult: (Result<SubtitleFont>) -> Unit): () -> Unit = {}

internal actual suspend fun computeVideoHash(url: String, headers: Map<String, String>): Pair<String, Long>? = null
