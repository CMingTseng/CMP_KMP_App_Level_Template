package idv.neo.app.level.template.desktop

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import idv.neo.app.level.template.App

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Template",
    ) {
        App()
    }
}