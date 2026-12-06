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
    actual fun loadSelectedTheme(profileId: Int): String? = localStorage.getItem("nuvio_theme_$profileId")
    actual fun saveSelectedTheme(themeName: String) {}
    actual fun loadCustomThemeColors(profileId: Int): String? = null
    actual fun saveCustomThemeColors(colors: String) {}
    actual fun loadAmoledEnabled(): Boolean? = null
    actual fun saveAmoledEnabled(enabled: Boolean) {}
    actual fun loadLiquidGlassNativeTabBarEnabled(): Boolean? = null
    actual fun saveLiquidGlassNativeTabBarEnabled(enabled: Boolean) {}
    actual fun loadSelectedAppLanguage(): String? = null
    actual fun saveSelectedAppLanguage(languageCode: String) {}
    actual fun applySelectedAppLanguage(languageCode: String) {}
    actual fun loadNavBarStyle(): String? = null
    actual fun saveNavBarStyle(styleKey: String) {}
    actual fun loadNavBarGlowEnabled(): Boolean? = null
    actual fun saveNavBarGlowEnabled(enabled: Boolean) {}
    actual fun exportToSyncPayload(): JsonObject = buildJsonObject {}
    actual fun replaceFromSyncPayload(payload: JsonObject) {}
}
