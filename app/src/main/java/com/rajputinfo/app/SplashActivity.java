package com.rajputinfo.app;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONObject;
public class SplashActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_splash);
        VideoView videoView = findViewById(R.id.videoView);
        android.net.Uri uri = android.net.Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.background_video);
        videoView.setVideoURI(uri);
        videoView.setOnPreparedListener(mp -> { mp.setLooping(true); mp.setVolume(1f, 1f); videoView.start(); });
        SessionManager sm = new SessionManager(this);
        String token = sm.getToken(); String deviceId = DeviceId.get(this);
        if (token == null) { new Handler(Looper.getMainLooper()).postDelayed(this::goLogin, 2500); return; }
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            ApiClient.verify(token, deviceId, new ApiClient.Callback() {
                @Override public void onSuccess(JSONObject json) { goMain(); }
                @Override public void onError(String msg) { sm.clear(); goLogin(); }
            });
        }, 2500);
    }
    private void goMain() { startActivity(new Intent(this, MainActivity.class)); finish(); }
    private void goLogin() { startActivity(new Intent(this, LoginActivity.class)); finish(); }
}
