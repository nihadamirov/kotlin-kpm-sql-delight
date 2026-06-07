package com.kotlin_kmp_sqldelight

import app.cash.sqldelight.db.SqlDriver

const val DB_FILE_NAME = "app_db"

expect class DatabaseDriverFactory {
    fun createDriver(): SqlDriver
}

