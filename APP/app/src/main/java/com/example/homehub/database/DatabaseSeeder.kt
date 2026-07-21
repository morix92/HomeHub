package com.example.homehub.database

object DatabaseSeeder {

    fun seed() {

        val db = DatabaseHelper.getDb()

        val cursor = db.rawQuery(
            """
            SELECT value
            FROM ${DatabaseContract.Tables.APP_CONFIG}
            WHERE key = 'initialized'
            """.trimIndent(),
            null
        )

        var initialized = "0"

        if (cursor.moveToFirst()) {
            initialized = cursor.getString(0)
        }

        cursor.close()

        if (initialized == "1") {
            return
        }

        // TEST DATA

        db.execSQL(
            """
            INSERT INTO ${DatabaseContract.Tables.TEST}(message)
            VALUES('Hello from SQLite')
            """
        )

        // DEFAULT LIST

        db.execSQL(
            """
            INSERT INTO ${DatabaseContract.Tables.MY_LISTS_LISTS}
            (
                name,
                icon,
                use_units,
                position,
                created_at,
                updated_at
            )
            VALUES
            (
                'Spesa',
                'shopping-cart',
                1,
                0,
                datetime('now'),
                datetime('now')
            )
            """
        )

        db.execSQL(
            """
            INSERT INTO ${DatabaseContract.Tables.MY_SPACE_CATEGORIES}
            (
                name,
                icon,
                position,
                created_at,
                updated_at
            )
            VALUES
            (
                'Tessere',
                'credit-card',
                0,
                datetime('now'),
                datetime('now')
            )
            """
        )

        db.execSQL(
            """
            INSERT INTO ${DatabaseContract.Tables.MY_SPACE_CATEGORIES}
            (
                name,
                icon,
                position,
                created_at,
                updated_at
            )
            VALUES
            (
                'Documenti',
                'file-text',
                1,
                datetime('now'),
                datetime('now')
            )
            """
        )

        db.execSQL(
            """
            INSERT INTO ${DatabaseContract.Tables.MY_SPACE_CATEGORIES}
            (
                name,
                icon,
                position,
                created_at,
                updated_at
            )
            VALUES
            (
                'Foto',
                'image',
                2,
                datetime('now'),
                datetime('now')
            )
            """
        )

        db.execSQL(
            """
            INSERT INTO ${DatabaseContract.Tables.MY_SPACE_CATEGORIES}
            (
                name,
                icon,
                position,
                created_at,
                updated_at
            )
            VALUES
            (
                'Altro',
                'folder',
                3,
                datetime('now'),
                datetime('now')
            )
            """
        )

        // APP CONFIG UPDATE

        db.execSQL(
            """
            UPDATE ${DatabaseContract.Tables.APP_CONFIG}
            SET value = '1'
            WHERE key = 'initialized'
            """
        )
    }
}