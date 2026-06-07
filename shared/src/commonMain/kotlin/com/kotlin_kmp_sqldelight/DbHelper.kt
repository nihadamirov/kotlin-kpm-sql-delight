package com.kotlin_kmp_sqldelight

import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import org.example.app_db.app_db

class DbHelper(
    private val databaseDriverFactory: DatabaseDriverFactory
) {
    private var db: app_db? = null
    private val mutex = Mutex()

    suspend fun <Result> withDb(block: (app_db) -> Result): Result {
        return mutex.withLock {
            val database = db ?: app_db(
                databaseDriverFactory.createDriver()
            ).also { db = it }

            block(database)
        }
    }
}
