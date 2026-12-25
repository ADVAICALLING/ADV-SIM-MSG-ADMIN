package com.adv.superfastsms;
import android.app.*;import android.os.*;import android.webkit.*;
public class MainActivity extends Activity{
 public class Bridge{
  @JavascriptInterface public String getConfig(){
   return "{\"gist\":\""+Config.GIST_ID+"\",\"token\":\""+Config.ADMIN_TOKEN+"\",\"pin\":\""+Config.ADMIN_PIN+"\"}";}
 }
 protected void onCreate(Bundle b){super.onCreate(b);
  WebView w=new WebView(this);w.getSettings().setJavaScriptEnabled(true);
  w.getSettings().setDomStorageEnabled(true);
  w.setWebViewClient(new WebViewClient());
  w.addJavascriptInterface(new Bridge(),"Android");
  w.loadUrl("file:///android_asset/admin.html");setContentView(w);}
}
