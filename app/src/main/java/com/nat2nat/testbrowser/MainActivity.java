package com.nat2nat.testbrowser;

import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import android.webkit.WebViewClient;

import androidx.activity.OnBackPressedCallback;

public class MainActivity extends AppCompatActivity {

    TextView responseOutput;
    Button btnGetWeather;
    EditText messageInput;
    WebView webView;
    WebSettings webSettings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        webView = findViewById(R.id.webview);

        webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webView.setWebViewClient(new WebViewClient());
        webView.loadUrl("https://www.google.com");

        // Обработка кнопки "Назад" для WebView
        getOnBackPressedDispatcher().addCallback(new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (webView.canGoBack()) {
                    webView.goBack(); // Возврат на предыдущую страницу в WebView
                } else {
                    finish(); // Закрыть приложение
                }
            }
        });
    }
}