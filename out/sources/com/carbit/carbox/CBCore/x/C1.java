package com.carbit.carbox.CBCore.x;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import androidx.annotation.RequiresApi;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨丨丨1丨, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class C1 {
    @RequiresApi(api = 23)
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static boolean m743O8oO888(Context context) {
        return Settings.canDrawOverlays(context.getApplicationContext());
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static boolean m744Ooo(Context context) {
        int i7 = Build.VERSION.SDK_INT;
        if (context == null) {
            return false;
        }
        if (i7 < 26) {
            return m743O8oO888(context);
        }
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        if (appOpsManager == null) {
            return false;
        }
        return Settings.canDrawOverlays(context) || appOpsManager.checkOpNoThrow("android:system_alert_window", Process.myUid(), context.getPackageName()) == 0;
    }
}
