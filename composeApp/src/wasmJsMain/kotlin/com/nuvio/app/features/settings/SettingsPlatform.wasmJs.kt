package com.nuvio.app.features.settings

import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.graphics.painter.Painter
import kotlinx.browser.localStorage
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject

internal actual object AppIconPlatform {
    actual val requiresCloseConfirmation: Boolean = false
    actual fun loadSelectedIconKey(): String? = null
    actual fun saveSelectedIconKey(key: String) {}
    actual fun currentIconName(): String? = null
    actual suspend fun activateIcon(name: String?): Boolean = true
}

@Composable
internal actual fun integrationLogoPainter(logo: IntegrationLogo): Painter = ColorPainter(Color.Gray)

internal actual fun LazyListScope.pluginsSettingsContent() {}

internal actual object SentrySettingsPlatform {
    actual val crashReportsSupported: Boolean = false
}

internal actual object SentrySettingsStorage {
    actual fun loadEnabled(): Boolean? = false
    actual fun saveEnabled(enabled: Boolean) {}
}

internal actual object ThemeSettingsStorage {
    actual fun loadSelectedTheme(profileId: Int): String? = runCatching { localStorage.getItem("nuvio_theme_$profileId") }.getOrNull()
    actual fun saveSelectedTheme(themeName: String) { runCatching { localStorage.setItem("nuvio_theme_1", themeName) } }
    actual fun loadCustomThemeColors(profileId: Int): String? = runCatching { localStorage.getItem("nuvio_custom_theme_$profileId") }.getOrNull()
    actual fun saveCustomThemeColors(colors: String) { runCatching { localStorage.setItem("nuvio_custom_theme_1", colors) } }
    actual fun loadAmoledEnabled(): Boolean? = runCatching { localStorage.getItem("nuvio_amoled")?.toBoolean() }.getOrNull()
    actual fun saveAmoledEnabled(enabled: Boolean) { runCatching { localStorage.setItem("nuvio_amoled", enabled.toString()) } }
    actual fun loadLiquidGlassNativeTabBarEnabled(): Boolean? = false
    actual fun saveLiquidGlassNativeTabBarEnabled(enabled: Boolean) {}
    actual fun loadSelectedAppLanguage(): String? = runCatching { localStorage.getItem("nuvio_language") }.getOrNull()
    actual fun saveSelectedAppLanguage(languageCode: String) { runCatching { localStorage.setItem("nuvio_language", languageCode) } }
    actual fun applySelectedAppLanguage(languageCode: String) {}
    actual fun loadNavBarStyle(): String? = runCatching { localStorage.getItem("nuvio_nav_style") }.getOrNull()
    actual fun saveNavBarStyle(styleKey: String) { runCatching { localStorage.setItem("nuvio_nav_style", styleKey) } }
    actual fun loadNavBarGlowEnabled(): Boolean? = runCatching { localStorage.getItem("nuvio_nav_glow")?.toBoolean() }.getOrNull()
    actual fun saveNavBarGlowEnabled(enabled: Boolean) { runCatching { localStorage.setItem("nuvio_nav_glow", enabled.toString()) } }
    actual fun exportToSyncPayload(): JsonObject = buildJsonObject {}
    actual fun replaceFromSyncPayload(payload: JsonObject) {}
}
