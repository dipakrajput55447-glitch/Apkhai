package com.rajputinfo.app;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import java.security.MessageDigest;
public class DeviceId {
    public static String get(Context c) {
        String androidId = Settings.Secure.getString(c.getContentResolver(), Settings.Secure.ANDROID_ID);
        String raw = (androidId == null ? "" : androidId) + "|" + Build.FINGERPRINT + "|" + Build.MODEL;
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] h = md.digest(raw.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : h) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) { return Integer.toHexString(raw.hashCode()); }
    }
    public static String getLabel() { return Build.MANUFACTURER + " " + Build.MODEL; }
}
