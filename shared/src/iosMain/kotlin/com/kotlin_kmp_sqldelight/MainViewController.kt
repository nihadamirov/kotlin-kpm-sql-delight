package com.kotlin_kmp_sqldelight

import androidx.compose.ui.window.ComposeUIViewController

fun MainViewController() = ComposeUIViewController { App(
    databaseDriverFactory = DatabaseDriverFactory()
) }