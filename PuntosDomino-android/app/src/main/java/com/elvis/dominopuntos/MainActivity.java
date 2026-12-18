package com.elvis.dominopuntos;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {

    private WebView web;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Barras del sistema oscuras, a juego con el marcador
        getWindow().setStatusBarColor(Color.parseColor("#0f1512"));
        getWindow().setNavigationBarColor(Color.parseColor("#0f1512"));

        web = new WebView(this);
        WebSettings settings = web.getSettings();
        settings.setJavaScriptEnabled(true);
        // Necesario para que la página guarde la partida con localStorage
        settings.setDomStorageEnabled(true);

        web.setWebViewClient(new WebViewClient());
        setContentView(web);

        web.loadUrl("file:///android_asset/index.html");
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (web != null) {
            web.onPause();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (web != null) {
            web.onResume();
        }
    }

    @Override
    protected void onDestroy() {
        if (web != null) {
            web.destroy();
            web = null;
        }
        super.onDestroy();
    }
}
