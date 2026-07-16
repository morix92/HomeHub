package com.example.homehub

import android.os.Bundle
import android.webkit.WebView
import androidx.activity.ComponentActivity
import com.example.homehub.database.DatabaseHelper

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ✅ fullscreen moderno
        window.decorView.post {
            window.decorView.systemUiVisibility =
                (android.view.View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        or android.view.View.SYSTEM_UI_FLAG_FULLSCREEN
                        or android.view.View.SYSTEM_UI_FLAG_HIDE_NAVIGATION)
        }

        // ✅ schermo sempre acceso
        window.addFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

        // ✅ sblocco rete LAN
        val wifiManager = applicationContext.getSystemService(android.net.wifi.WifiManager::class.java)
        val multicastLock = wifiManager.createMulticastLock("homehub_lock")
        multicastLock.setReferenceCounted(false)
        multicastLock.acquire()

        DatabaseHelper.initialize()
        startServer()

        val webView = WebView(this)
        setContentView(webView)

        webView.settings.javaScriptEnabled = true

        webView.postDelayed({
            webView.loadUrl("http://localhost:8080")
        }, 300)
    }

    private fun startServer() {
        val server = MyServer(8080)
        server.start()
    }
}