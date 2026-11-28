package com.rajputinfo.app;
import android.annotation.SuppressLint;
import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.webkit.*;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity {
    private static final String SITE_URL = "https://dipakrajput55447-glitch.github.io/RajputInfox/index.html";
    private static final String OWNER_TG = "https://t.me/AnonymouschatbotR";
    private WebView webView;
    
    @SuppressLint("SetJavaScriptEnabled") @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_main);
        
        VideoView bgVideo = findViewById(R.id.bgVideo);
        Uri uri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.search_video);
        bgVideo.setVideoURI(uri);
        bgVideo.setOnPreparedListener(mp -> { mp.setLooping(true); mp.setVolume(1f, 1f); bgVideo.start(); });

        webView = findViewById(R.id.webView);
        webView.setBackgroundColor(Color.TRANSPARENT);
        
        WebSettings s = webView.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true);
        webView.setWebViewClient(new WebViewClient() { 
            @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest req) { 
                String u = req.getUrl().toString();
                if (u.startsWith("tg://") || u.startsWith("https://t.me/")) {
                    try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(u))); return true; } catch (Exception e) {}
                }
                return false;
            } 
            @Override public void onPageFinished(WebView view, String url) {
                view.evaluateJavascript("document.body.style.backgroundColor = \x27transparent\x27;", null);
            }
        });
        
        webView.setDownloadListener((url, ua, cd, mime, len) -> {
            try {
                DownloadManager.Request req = new DownloadManager.Request(Uri.parse(url));
                req.setMimeType(mime); String file = URLUtil.guessFileName(url, cd, mime);
                req.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, file);
                ((DownloadManager) getSystemService(Context.DOWNLOAD_SERVICE)).enqueue(req);
                Toast.makeText(this, "Downloading " + file, Toast.LENGTH_SHORT).show();
            } catch (Exception e) {}
        });
        
        FloatingActionButton fab = findViewById(R.id.fabContact); 
        fab.setOnClickListener(v -> { try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(OWNER_TG))); } catch (Exception e) {} });
        
        TextView expiryPill = findViewById(R.id.expiryPill);
        expiryPill.setText("ACTIVE");
        expiryPill.setBackgroundColor(0xFF0a3d1c);
        expiryPill.setTextColor(0xFF00ff59);

        webView.loadUrl(SITE_URL);
    }
    @Override public void onBackPressed() { if (webView.canGoBack()) webView.goBack(); else super.onBackPressed(); }
}
