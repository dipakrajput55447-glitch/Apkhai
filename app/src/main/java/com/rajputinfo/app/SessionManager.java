package com.rajputinfo.app;
import android.content.Context;
import android.content.SharedPreferences;
public class SessionManager {
    private static final String PREF = "rajput_session";
    private final SharedPreferences sp;
    public SessionManager(Context c) { sp = c.getSharedPreferences(PREF, Context.MODE_PRIVATE); }
    public void save(String token, String username, long subscriptionExpiresAt) {
        sp.edit().putString("token", token).putString("username", username).putLong("subExpiresAt", subscriptionExpiresAt).apply();
    }
    public String getToken() { return sp.getString("token", null); }
    public void clear() { sp.edit().clear().apply(); }
}
