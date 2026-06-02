package com.kotlin_kmp_sqldelight

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform