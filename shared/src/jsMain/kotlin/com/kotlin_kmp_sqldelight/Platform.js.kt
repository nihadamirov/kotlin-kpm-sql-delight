package com.kotlin_kmp_sqldelight

external val navigator: dynamic

class JsPlatform : Platform {
    override val name: String =
        navigator.userAgent as String
}

actual fun getPlatform(): Platform = JsPlatform()
