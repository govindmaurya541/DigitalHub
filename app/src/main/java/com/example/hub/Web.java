package com.example.hub;

import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class Web extends AppCompatActivity {

    EditText searchBox;
    Button btnSearch, btnAI, btnIncognito;
    WebView webView;
    ImageView v1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web);
        v1=findViewById(R.id.imageView7);
        searchBox = findViewById(R.id.searchBox);
        btnSearch = findViewById(R.id.btnSearch);
        btnAI = findViewById(R.id.btnAI);
        btnIncognito = findViewById(R.id.btnIncognito);
        webView = findViewById(R.id.webView);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);

        webView.setWebViewClient(new WebViewClient());
        webView.setWebChromeClient(new WebChromeClient());

        webView.loadUrl("https://www.google.com");

        btnSearch.setOnClickListener(v -> search());

        searchBox.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH ||
                    (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER)) {
                search();
                return true;
            }
            return false;
        });

        btnAI.setOnClickListener(v ->
                webView.loadUrl("https://www.google.com/search?udm=50"));

        btnIncognito.setOnClickListener(v ->
                webView.clearHistory());
    }

    private void search() {

        String text = searchBox.getText().toString().trim();

        if (text.isEmpty()) return;

        if (text.startsWith("http://") || text.startsWith("https://")) {
            webView.loadUrl(text);
        } else {
            webView.loadUrl("https://www.google.com/search?q=" + Uri.encode(text));
        }
    }

    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}