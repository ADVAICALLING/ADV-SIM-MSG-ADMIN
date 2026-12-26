package com.adv.superfastsms;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;
import org.json.JSONObject;

public class MainActivity extends Activity {
    private WebView web;
    public class Bridge {
        @android.webkit.JavascriptInterface public String getConfig() {
            JSONObject o = new JSONObject();
            try {
                o.put("gist", Config.GIST_ID == null ? "" : Config.GIST_ID);
                o.put("pin", Config.ADMIN_PIN == null ? "1234" : Config.ADMIN_PIN);
                return o.toString();
            } catch (Exception e) { return "{}"; }
        }
    }
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        web = new WebView(this);
        web.setWebChromeClient(new WebChromeClient());
        WebSettings s = web.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true);
        s.setAllowFileAccess(true); s.setAllowContentAccess(false);
        s.setAllowFileAccessFromFileURLs(false); s.setAllowUniversalAccessFromFileURLs(false);
        if (android.os.Build.VERSION.SDK_INT >= 26) s.setSafeBrowsingEnabled(true);
        web.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri u = request.getUrl();
                if ("https".equalsIgnoreCase(u.getScheme()) || "http".equalsIgnoreCase(u.getScheme())) {
                    try { startActivity(new Intent(Intent.ACTION_VIEW, u)); } catch (Exception ignored) { }
                    return true;
                }
                return !"file".equalsIgnoreCase(u.getScheme());
            }
        });
        web.addJavascriptInterface(new Bridge(), "Android");
        setContentView(web); web.loadUrl("file:///android_asset/admin.html");
    }
    @Override public void onBackPressed() {
        if (web != null && web.canGoBack()) web.goBack(); else super.onBackPressed();
    }
}
