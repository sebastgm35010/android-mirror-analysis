package net.easyconn.carman.utils;

import android.app.AppOpsManager;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes8.dex */
public class BackgroundStartUtil {
    private static final String TAG = "BackgroundStartUtil";

    private static boolean checkManufacturer(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equalsIgnoreCase(Build.MANUFACTURER);
    }

    private static int getVivoBgStartPermissionStatus(Context context) {
        int i7 = 1;
        try {
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://com.vivo.permissionmanager.provider.permission/start_bg_activity"), null, "pkgname = ?", new String[]{context.getPackageName()}, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                i7 = cursorQuery.getInt(cursorQuery.getColumnIndex("currentstate"));
                cursorQuery.close();
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        L.d(TAG, "getVivoBgStartPermissionStatus: " + i7);
        return i7;
    }

    public static boolean isBackgroundStartAllowed(Context context) {
        boolean zIsXiaomiBgStartPermissionAllowed = isXiaoMi() ? isXiaomiBgStartPermissionAllowed(context) : true;
        if (isVivo()) {
            zIsXiaomiBgStartPermissionAllowed = isVivoBgStartPermissionAllowed(context);
        }
        if (isOppo()) {
            zIsXiaomiBgStartPermissionAllowed = Settings.canDrawOverlays(context);
        }
        L.d(TAG, "manufacturer: " + Build.MANUFACTURER + ", version: " + Build.VERSION.SDK_INT + ", result: " + zIsXiaomiBgStartPermissionAllowed);
        return zIsXiaomiBgStartPermissionAllowed;
    }

    public static boolean isOppo() {
        return checkManufacturer("oppo");
    }

    public static boolean isVivo() {
        return checkManufacturer("vivo");
    }

    private static boolean isVivoBgStartPermissionAllowed(Context context) {
        return getVivoBgStartPermissionStatus(context) == 0;
    }

    public static boolean isXiaoMi() {
        return checkManufacturer("xiaomi");
    }

    private static boolean isXiaomiBgStartPermissionAllowed(Context context) {
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        try {
            Class<?> cls = appOpsManager.getClass();
            Class<?> cls2 = Integer.TYPE;
            Object objInvoke = cls.getMethod("checkOpNoThrow", cls2, cls2, String.class).invoke(appOpsManager, 10021, Integer.valueOf(Process.myUid()), context.getPackageName());
            return (objInvoke instanceof Integer) && ((Integer) objInvoke).intValue() == 0;
        } catch (Exception e7) {
            L.e(TAG, e7);
            return false;
        }
    }
}
