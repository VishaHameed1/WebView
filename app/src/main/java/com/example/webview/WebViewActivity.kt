package com.example.WebView

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// Sahi WebView class import kiya
// Browsing ke liye
class WebViewActivity : AppCompatActivity() {
    private var webView: WebView? = null // Type ko 'WebView' rakha hai
    private var button3: Button? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        this.enableEdgeToEdge()
        setContentView(R.layout.activity_web_view)

        // Components ko initialize kiya
        webView = findViewById<WebView?>(R.id.webView)
        button3 = findViewById<Button?>(R.id.button3)

        // WebView settings
        // Ye client set karna zaroori hai taki links app ke andar hi khulein
        webView!!.setWebViewClient(WebViewClient())
        webView!!.getSettings().setJavaScriptEnabled(true) // JavaScript support on kiya

        // URL load kiya
        webView!!.loadUrl("https://www.google.com")

        // Button click listener set kiya
        button3!!.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                val intent: Intent = Intent(this@WebViewActivity, MainActivity::class.java)
                startActivity(intent)
                finish() // Current activity ko band kiya
            }
        })

        // EdgeToEdge handling
        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById<View?>(R.id.main),
            OnApplyWindowInsetsListener { v: View?, insets: WindowInsetsCompat? ->
                val systemBars = insets!!.getInsets(WindowInsetsCompat.Type.systemBars())
                v!!.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            })
    }

    // Back button dabane par web page mein piche jaane ki functionality
    override fun onBackPressed() {
        if (webView!!.canGoBack()) {
            webView!!.goBack()
        } else {
            super.onBackPressed() // Agar koi pichla page nahi hai, toh app exit ho jayegi
        }
    }
}