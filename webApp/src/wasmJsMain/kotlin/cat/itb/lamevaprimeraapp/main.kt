package cat.itb.lamevaprimeraapp

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    // Pinta l'App dins del <div id="composeApp"> de l'index.html
    ComposeViewport("composeApp") { App() }
}
