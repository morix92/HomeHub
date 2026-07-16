package com.example.homehub.controllers

import com.example.homehub.services.TestService
import fi.iki.elonen.NanoHTTPD

class TestController {

    private val service = TestService()

    fun getTest(): NanoHTTPD.Response {

        val item = service.getTestItem()

        val json = """
            {
                "message": "${item.message}"
            }
        """.trimIndent()

        return NanoHTTPD.newFixedLengthResponse(
            NanoHTTPD.Response.Status.OK,
            "application/json",
            json
        )
    }
}