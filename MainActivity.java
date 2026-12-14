package com.noorglow.app;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
import android.view.ViewGroup;

public class MainActivity extends Activity {
  @Override public void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    WebView web = new WebView(this);
    web.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
    web.getSettings().setJavaScriptEnabled(true);
    web.getSettings().setDomStorageEnabled(true);
    web.setWebViewClient(new WebViewClient());
    web.setWebChromeClient(new WebChromeClient());
    setContentView(web);
    String page = getFlavor().equals("admin") ? "file:///android_asset/admin.html" : "file:///android_asset/customer.html";
    web.loadUrl(page);
  }
  private String getFlavor() {
    String id = getPackageName();
    return id.endsWith(".admin") ? "admin" : "customer";
  }
}
