package cat.itb.lamevaprimeraapp

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "La Meva Primera APP",
    ) {
        App()
    }
}
