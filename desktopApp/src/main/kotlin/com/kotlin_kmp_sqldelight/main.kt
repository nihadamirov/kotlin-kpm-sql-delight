package com.kotlin_kmp_sqldelight

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Kotlinkmpsqldelight",
    ) {
        App(
            databaseDriverFactory = DatabaseDriverFactory(),
        )
    }
}