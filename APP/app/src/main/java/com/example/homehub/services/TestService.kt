package com.example.homehub.services

import com.example.homehub.models.TestItem
import com.example.homehub.repositories.TestRepository

class TestService {

    private val repository = TestRepository()

    fun getTestItem(): TestItem {
        return repository.getTestItem()
    }
}