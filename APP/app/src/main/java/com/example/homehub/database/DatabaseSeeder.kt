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