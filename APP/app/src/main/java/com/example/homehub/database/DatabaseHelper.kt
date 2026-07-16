package com.example.homehub.database

import android.database.sqlite.SQLiteDatabase
import com.example.homehub.MyApp

object DatabaseHelper {

    private lateinit var db: SQLiteDatabase

    fun initialize() {

        val dbFile =
            MyApp.context.getDatabasePath("homehub.db")

        db = SQLiteDatabase.openOrCreateDatabase(
            dbFile,
            null
        )

        createTables()
        initializeConfig()
        DatabaseSeeder.seed()
    }

    private fun createTables() {

        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS ${DatabaseContract.Tables.APP_CONFIG} (
                key TEXT PRIMARY KEY,
                value TEXT NOT NULL
            )
            """.trimIndent()
        )

        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS ${DatabaseContract.Tables.TEST} (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                message TEXT NOT NULL
            )
            """.trimIndent()
        )
    }

    private fun initializeConfig() {

        db.execSQL(
            """
            INSERT OR IGNORE INTO ${DatabaseContract.Tables.APP_CONFIG}
            (key, value)
            VALUES
            ('initialized', '0')
            """.trimIndent()
        )

        db.execSQL(
            """
            INSERT OR IGNORE INTO ${DatabaseContract.Tables.APP_CONFIG}
            (key, value)
            VALUES
            ('db_version', '1')
            """.trimIndent()
        )
    }

    fun getDb(): SQLiteDatabase {
        return db
    }
}