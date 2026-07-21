package com.example.homehub

import fi.iki.elonen.NanoHTTPD
import com.example.homehub.apiRoutes.TestRoutes

class MyServer(port: Int) : NanoHTTPD(port) {

    companion object {
        var counter = 1
    }

    private fun withCors(response: Response): Response {
        response.addHeader("Access-Control-Allow-Origin", "http://localhost:4200")
        response.addHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS")
        response.addHeader("Access-Control-Allow-Headers", "Content-Type, Authorization")
        return response
    }

    override fun serve(session: IHTTPSession): Response {

        if (session.method == Method.OPTIONS) {
            return withCors(
                newFixedLengthResponse(Response.Status.OK, "text/plain", "")
            )
        }

        val path = session.uri

        val response = if (path.startsWith("/api/test")) {

            TestRoutes.handle(path)

        } else {

            when (path) {

                "/icon.png", "/favicon.ico" -> {
                    val inputStream = MyApp.context.assets.open("icon.png")
                    val bytes = inputStream.readBytes()

                    newFixedLengthResponse(
                        Response.Status.OK,
                        "image/png",
                        bytes.inputStream(),
                        bytes.size.toLong()
                    )
                }

                "/manifest.json" -> {
					val json = """
						{
						  "name": "Home Hub",
						  "short_name": "HomeHub",
						  "start_url": "/",
						  "display": "standalone",
						  "background_color": "#ffffff",
						  "theme_color": "#ffffff",
						  "icons": [
							{
							  "src": "/icon.png",
							  "sizes": "192x192",
							  "type": "image/png"
							},
							{
							  "src": "/icon.png",
							  "sizes": "512x512",
							  "type": "image/png"
							}
						  ]
						}
					""".trimIndent()

					newFixedLengthResponse(
						Response.Status.OK,
						"application/json",
						json
					)
				}

                "/" -> {
                    serveAsset("web/index.html")
                }

                else -> {
                    try {
                        serveAsset("web$path")
                    } catch (e: Exception) {
                        serveAsset("web/index.html")
                    }
                }
            }
        }

        return withCors(response)
    }

    private fun serveAsset(filePath: String): Response {
        val inputStream = MyApp.context.assets.open(filePath)

        return newChunkedResponse(
            Response.Status.OK,
            getMimeType(filePath),
            inputStream
        )
    }

    private fun getMimeType(path: String): String {
        return when {
            path.endsWith(".html") -> "text/html"
            path.endsWith(".js") -> "application/javascript"
            path.endsWith(".css") -> "text/css"
            path.endsWith(".png") -> "image/png"
            path.endsWith(".jpg") -> "image/jpeg"
            path.endsWith(".svg") -> "image/svg+xml"
            path.endsWith(".json") -> "application/json"
            else -> "application/octet-stream"
        }
    }


}