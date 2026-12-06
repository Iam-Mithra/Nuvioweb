package com.nuvio.app.core.ui

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal actual fun NuvioNativeModalBottomSheet(
    onDismissRequest: () -> Unit,
    modifier: Modifier,
    containerColor: Color,
    contentColor: Color,
    showDragHandle: Boolean,
    fullHeight: Boolean,
    content: @Composable ColumnScope.() -> Unit,
) {
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        containerColor = containerColor,
        contentColor = contentColor,
        content = content,
    )
}

internal actual val usesNativeNuvioBottomSheet: Boolean = false

internal actual fun dismissNativeNuvioBottomSheet() {}

internal actual fun isLiquidGlassNativeTabBarSupported(): Boolean = false
internal actual fun publishLiquidGlassNativeTabBarEnabled(enabled: Boolean) {}
internal actual fun publishNativeTabBarVisible(visible: Boolean) {}
internal actual fun publishNativeSelectedTab(tabName: String) {}
internal actual fun publishNativeTabAccentColor(hexColor: String) {}
internal actual fun publishNativeTabTitles(home: String, search: String, library: String, profile: String) {}
internal actual fun publishNativeProfileTabIcon(name: String?, avatarColorHex: String?, avatarImageUrl: String?, avatarBackgroundColorHex: String?) {}
