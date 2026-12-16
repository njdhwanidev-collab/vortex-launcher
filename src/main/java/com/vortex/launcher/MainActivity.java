package com.vortex.launcher;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

public class MainActivity extends Activity {
    static final String SITE_URL = "https://phenomenal-sfogliatella-f72e54.netlify.app/";
    static final String GAME_PACKAGE = "GAME.PACKAGE.NAME";

    WebView web;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        web = new WebView(this);
        setContentView(web);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        web.setWebViewClient(new WebViewClient());
        web.addJavascriptInterface(new Bridge(), "Android");
        web.loadUrl(SITE_URL);
    }

    class Bridge {
        @JavascriptInterface
        public void launchGame() {
            runOnUiThread(() -> {
                Intent i = getPackageManager().getLaunchIntentForPackage(GAME_PACKAGE);
                if (i == null) {
                    Toast.makeText(MainActivity.this, "Game not installed", Toast.LENGTH_LONG).show();
                } else {
                    startActivity(i);
                }
            });
        }
    }

    @Override
    public void onBackPressed() {
        if (web.canGoBack()) web.goBack();
        else super.onBackPressed();
    }
}
