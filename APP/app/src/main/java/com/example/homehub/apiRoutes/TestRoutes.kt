package com.example.homehub.apiRoutes

import com.example.homehub.controllers.TestController
import fi.iki.elonen.NanoHTTPD

class TestRoutes {

    companion object {

        fun handle(path: String): NanoHTTPD.Response {

            val controller = TestController()

            return when (path) {

                "/api/test" -> {
                    controller.getTest()
                }

                else -> {
                    NanoHTTPD.newFixedLengthResponse(
                        NanoHTTPD.Response.Status.NOT_FOUND,
                        "text/plain",
                        "Route not found"
                    )
                }
            }
        }
    }
}