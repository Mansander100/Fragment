package fr.fragments.jeu;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {

    private WebView web;

    /** Sauvegarde de la progression (bibliothèque, plumes, messages) dans le téléphone. */
    public static class Store {
        private final SharedPreferences prefs;

        Store(Context ctx) {
            prefs = ctx.getSharedPreferences("fragments", Context.MODE_PRIVATE);
        }

        @JavascriptInterface
        public String get() {
            return prefs.getString("data", "");
        }

        @JavascriptInterface
        public void set(String value) {
            prefs.edit().putString("data", value).apply();
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        web = new WebView(this);
        web.setBackgroundColor(Color.parseColor("#FBFAF7"));
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        web.addJavascriptInterface(new Store(this), "AndroidStore");
        web.setWebViewClient(new WebViewClient());
        setContentView(web);
        web.loadUrl("file:///android_asset/index.html");
    }

    @Override
    public void onBackPressed() {
        // Le jeu gère lui-même le retour ; on ne quitte l'appli que depuis l'accueil.
        web.evaluateJavascript("(window.appBack && window.appBack()) ? '1' : '0'", value -> {
            if (!"\"1\"".equals(value)) {
                finish();
            }
        });
    }
}
