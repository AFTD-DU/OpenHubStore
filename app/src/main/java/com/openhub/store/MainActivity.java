package com.openhub.store;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

public class MainActivity extends Activity {
    private WebView web;
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(android.graphics.Color.rgb(13, 18, 35));
        getWindow().setNavigationBarColor(android.graphics.Color.rgb(13, 18, 35));
        web = new WebView(this);
        web.setBackgroundColor(android.graphics.Color.rgb(13,18,35));
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);
        web.getSettings().setLoadsImagesAutomatically(true);
        web.setWebViewClient(new WebViewClient());
        web.setWebChromeClient(new WebChromeClient());
        web.addJavascriptInterface(new StoreBridge(this), "StoreBridge");
        setContentView(web);
        web.loadUrl("file:///android_asset/index.html");
    }
    @Override public void onBackPressed() {
        if (web != null && web.canGoBack()) web.goBack(); else super.onBackPressed();
    }
    public static class StoreBridge {
        private final Context context;
        StoreBridge(Context c) { context = c; }
        @JavascriptInterface public void download(String url, String name) {
            try {
                DownloadManager.Request req = new DownloadManager.Request(Uri.parse(url));
                req.setTitle(name == null ? "应用下载" : name);
                req.setDescription("正在下载 APK 文件");
                req.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
                req.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, (name == null ? "app.apk" : name).replaceAll("[^a-zA-Z0-9._-]", "_") );
                req.setMimeType("application/vnd.android.package-archive");
                DownloadManager dm = (DownloadManager) context.getSystemService(Context.DOWNLOAD_SERVICE);
                dm.enqueue(req);
                Toast.makeText(context, "已加入下载，完成后点击系统通知安装", Toast.LENGTH_LONG).show();
            } catch (Exception e) {
                Toast.makeText(context, "下载失败：" + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        }
        @JavascriptInterface public void toast(String message) { Toast.makeText(context, message, Toast.LENGTH_SHORT).show(); }
    }
}