import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import com.nuvio.app.App
import kotlinx.browser.document

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    try {
        val target = document.getElementById("ComposeTarget") ?: document.body
        if (target != null) {
            ComposeViewport(target) {
                App()
            }
        }
    } catch (e: Throwable) {
        showErrorOnScreen(e)
    }
}

private fun showErrorOnScreen(e: Throwable) {
    val el = document.getElementById("error-log")
    if (el != null) {
        el.setAttribute("style", "color: #ff5555; background: #1e1e2e; padding: 20px; font-family: monospace; display: block; white-space: pre-wrap; word-break: break-all; position: fixed; top: 0; left: 0; right: 0; bottom: 0; z-index: 999999; overflow: auto;")
        val existing = el.textContent ?: ""
        el.textContent = existing + "\n[KOTLIN EXCEPTION]: " + (e.message ?: e.toString()) + "\n" + e.stackTraceToString()
    }
}

