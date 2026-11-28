package com.rajputinfo.app;
import android.os.Handler;
import android.os.Looper;
import org.json.JSONObject;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.*;
public class ApiClient {
    public static final String BASE_URL = "https://broken-union-3b29.dipakrajput55447.workers.dev";
    private static final OkHttpClient client = new OkHttpClient.Builder().connectTimeout(20, TimeUnit.SECONDS).readTimeout(20, TimeUnit.SECONDS).build();
    private static final MediaType JSON = MediaType.get("application/json; charset=utf-8");
    private static final Handler main = new Handler(Looper.getMainLooper());
    public interface Callback { void onSuccess(JSONObject json); void onError(String message); }
    public static void login(String username, String password, String deviceId, String deviceLabel, Callback cb) {
        try {
            JSONObject body = new JSONObject();
            body.put("username", username); body.put("password", password); body.put("deviceId", deviceId); body.put("deviceLabel", deviceLabel);
            Request req = new Request.Builder().url(BASE_URL + "/api/login").post(RequestBody.create(body.toString(), JSON)).build();
            client.newCall(req).enqueue(new okhttp3.Callback() {
                @Override public void onFailure(Call call, IOException e) { main.post(() -> cb.onError("Network Error")); }
                @Override public void onResponse(Call call, Response response) {
                    try (ResponseBody b = response.body()) {
                        String s = b != null ? b.string() : "";
                        JSONObject json = new JSONObject(s);
                        if (response.isSuccessful()) main.post(() -> cb.onSuccess(json));
                        else main.post(() -> cb.onError(json.optString("error", "Failed")));
                    } catch (Exception e) { main.post(() -> cb.onError("Parse Error")); }
                }
            });
        } catch (Exception e) { main.post(() -> cb.onError(e.getMessage())); }
    }
    public static void verify(String token, String deviceId, Callback cb) {
        Request req = new Request.Builder().url(BASE_URL + "/api/verify?deviceId=" + deviceId).addHeader("Authorization", "Bearer " + token).get().build();
        client.newCall(req).enqueue(new okhttp3.Callback() {
            @Override public void onFailure(Call call, IOException e) { main.post(() -> cb.onError("Network Error")); }
            @Override public void onResponse(Call call, Response response) {
                try (ResponseBody b = response.body()) {
                    String s = b != null ? b.string() : "";
                    JSONObject json = new JSONObject(s);
                    if (response.isSuccessful()) main.post(() -> cb.onSuccess(json));
                    else main.post(() -> cb.onError("Invalid Session"));
                } catch (Exception e) { main.post(() -> cb.onError("Parse Error")); }
            }
        });
    }
}
