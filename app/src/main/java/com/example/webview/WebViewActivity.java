package com.example.loginpage;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView; // Sahi WebView class import kiya
import android.webkit.WebViewClient; // Browsing ke liye
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class WebViewActivity extends AppCompatActivity {

    private WebView webView; // Type ko 'WebView' rakha hai
    private Button button3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_web_view);

        // Components ko initialize kiya
        webView = findViewById(R.id.webView);
        button3 = findViewById(R.id.button3);

        // WebView settings
        // Ye client set karna zaroori hai taki links app ke andar hi khulein
        webView.setWebViewClient(new WebViewClient());
        webView.getSettings().setJavaScriptEnabled(true); // JavaScript support on kiya

        // URL load kiya
        webView.loadUrl("https://www.google.com");

        // Button click listener set kiya
        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(WebViewActivity.this, MainActivity.class);
                startActivity(intent);
                finish(); // Current activity ko band kiya
            }
        });

        // EdgeToEdge handling
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // Back button dabane par web page mein piche jaane ki functionality
    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed(); // Agar koi pichla page nahi hai, toh app exit ho jayegi
        }
    }
}