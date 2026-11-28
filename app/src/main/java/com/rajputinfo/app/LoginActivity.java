package com.rajputinfo.app;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONObject;
public class LoginActivity extends AppCompatActivity {
    private EditText usernameField, passwordField;
    private Button loginBtn; private TextView errorText, contactOwner;
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_login);
        VideoView videoView = findViewById(R.id.videoView);
        Uri uri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.background_video);
        videoView.setVideoURI(uri);
        videoView.setOnPreparedListener(mp -> { mp.setLooping(true); mp.setVolume(1f, 1f); videoView.start(); });
        usernameField = findViewById(R.id.usernameField); passwordField = findViewById(R.id.passwordField);
        loginBtn = findViewById(R.id.loginBtn); errorText = findViewById(R.id.errorText); contactOwner = findViewById(R.id.contactOwner);
        loginBtn.setOnClickListener(v -> doLogin());
        contactOwner.setOnClickListener(v -> { try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://t.me/AnonymouschatbotR"))); } catch (Exception e) {} });
    }
    private void doLogin() {
        String u = usernameField.getText().toString().trim(); String p = passwordField.getText().toString();
        if (TextUtils.isEmpty(u) || TextUtils.isEmpty(p)) { errorText.setText("Enter ID and password"); return; }
        loginBtn.setEnabled(false); loginBtn.setText("AUTHENTICATING..."); errorText.setText("");
        ApiClient.login(u, p, DeviceId.get(this), DeviceId.getLabel(), new ApiClient.Callback() {
            @Override public void onSuccess(JSONObject json) {
                String token = json.optString("token", "");
                new SessionManager(LoginActivity.this).save(token, u, 0L);
                startActivity(new Intent(LoginActivity.this, MainActivity.class)); finish();
            }
            @Override public void onError(String message) { errorText.setText(message); loginBtn.setEnabled(true); loginBtn.setText("LOGIN"); }
        });
    }
}
