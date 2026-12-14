package com.huawei.hms.framework.common;

import android.content.ContentResolver;
import android.provider.Settings;

/* JADX INFO: loaded from: classes5.dex */
public class SettingUtil {
    private static final String TAG = "SettingUtil";

    public static int getSecureInt(ContentResolver contentResolver, String str, int i7) {
        try {
            return Settings.Secure.getInt(contentResolver, str, i7);
        } catch (RuntimeException e7) {
            Logger.e(TAG, "Settings Secure getInt throwFromSystemServer:", e7);
            return i7;
        }
    }

    public static int getSystemInt(ContentResolver contentResolver, String str, int i7) {
        try {
            return Settings.System.getInt(contentResolver, str, i7);
        } catch (RuntimeException e7) {
            Logger.e(TAG, "Settings System getInt throwFromSystemServer:", e7);
            return i7;
        }
    }
}
