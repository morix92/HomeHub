package com.example.homehub.repositories

import com.example.homehub.database.DatabaseHelper
import com.example.homehub.database.DatabaseContract
import com.example.homehub.models.TestItem

class TestRepository {

    fun getTestItem(): TestItem {

        val db = DatabaseHelper.getDb()

        val cursor = db.rawQuery(
            """
            SELECT message
            FROM ${DatabaseContract.Tables.TEST}
            LIMIT 1
            """.trimIndent(),
            null
        )

        cursor.moveToFirst()

        val message = cursor.getString(0)

        cursor.close()

        return TestItem(
            message = message
        )
    }
}