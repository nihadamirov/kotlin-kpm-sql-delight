package com.kotlin_kmp_sqldelight

import app.cash.sqldelight.db.SqlDriver
import org.example.app_db.app_db

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        val driver = createDriver()
        driver.execute(null, "PRAGMA foreign_keys = ON;", 0)
        app_db.Schema.create(driver)
        return driver
    }
}