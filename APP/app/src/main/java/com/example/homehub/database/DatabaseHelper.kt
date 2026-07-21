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
        db.execSQL("PRAGMA foreign_keys = ON")
        createTables()
        initializeConfig()
        DatabaseSeeder.seed()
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

        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS ${DatabaseContract.Tables.MY_LISTS_LISTS} (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                icon TEXT NOT NULL,
                use_units INTEGER NOT NULL DEFAULT 0,
                use_quantity INTEGER NOT NULL DEFAULT 0,
                position INTEGER NOT NULL DEFAULT 0,
                created_at TEXT NOT NULL,
                updated_at TEXT NOT NULL
            )
            """.trimIndent()
        )

        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS ${DatabaseContract.Tables.MY_LISTS_ITEMS} (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                list_id INTEGER NOT NULL,
                name TEXT NOT NULL,
                description TEXT,
                quantity REAL,
                unit TEXT,
                checked INTEGER NOT NULL DEFAULT 0,
                position INTEGER NOT NULL DEFAULT 0,
                created_at TEXT NOT NULL,
                updated_at TEXT NOT NULL,
                FOREIGN KEY(list_id)
                    REFERENCES ${DatabaseContract.Tables.MY_LISTS_LISTS}(id)
                    ON DELETE CASCADE
            )
            """.trimIndent()
        )

        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS ${DatabaseContract.Tables.MY_NOTES_NOTES} (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                title TEXT NOT NULL,
                content TEXT NOT NULL,
                color TEXT NOT NULL,
                pinned INTEGER NOT NULL DEFAULT 0,
                position INTEGER NOT NULL DEFAULT 0,
                archived INTEGER NOT NULL DEFAULT 0,
                created_at TEXT NOT NULL,
                updated_at TEXT NOT NULL
            )
            """.trimIndent()
        )

        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS ${DatabaseContract.Tables.MY_SPACE_CATEGORIES} (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                icon TEXT NOT NULL,
                position INTEGER NOT NULL DEFAULT 0,
                created_at TEXT NOT NULL,
                updated_at TEXT NOT NULL
            )
            """.trimIndent()
        )

        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS ${DatabaseContract.Tables.MY_SPACE_FILES} (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                category_id INTEGER NOT NULL,
                name TEXT NOT NULL,
                original_name TEXT NOT NULL,
                mime_type TEXT NOT NULL,
                file_size INTEGER NOT NULL,
                file_path TEXT NOT NULL,
                favorite INTEGER NOT NULL DEFAULT 0,
                position INTEGER NOT NULL DEFAULT 0,
                created_at TEXT NOT NULL,
                updated_at TEXT NOT NULL,
        
                FOREIGN KEY(category_id)
                    REFERENCES ${DatabaseContract.Tables.MY_SPACE_CATEGORIES}(id)
                    ON DELETE CASCADE
            )
            """.trimIndent()
        )


        db.execSQL(
            """
            CREATE INDEX IF NOT EXISTS idx_my_lists_items_list_id
            ON ${DatabaseContract.Tables.MY_LISTS_ITEMS}(list_id)
            """
        )

        db.execSQL(
            """
            CREATE INDEX IF NOT EXISTS idx_my_space_files_category_id
            ON ${DatabaseContract.Tables.MY_SPACE_FILES}(category_id)
            """
        )
    }

    fun getDb(): SQLiteDatabase {
        return db
    }
}