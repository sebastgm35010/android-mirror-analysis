package net.easyconn.carman.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes8.dex */
public class PermissionChecker {
    private static final String TAG = "PermissionChecker";

    public static boolean checkPermissionAndShowToast(final Context context, final String str) {
        if (ContextCompat.checkSelfPermission(context, str) == 0) {
            return true;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.easyconn.carman.utils.PermissionChecker.1
            @Override // java.lang.Runnable
            public void run() {
                l2.e.c(context, PermissionChecker.getString(str));
            }
        });
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getString(String str) {
        str.hashCode();
        switch (str) {
            case "android.permission.ACCESS_FINE_LOCATION":
                return "缺少定位权限";
            case "android.permission.SYSTEM_ALERT_WINDOW":
                return "缺少悬浮窗权限";
            case "android.permission.READ_EXTERNAL_STORAGE":
                return "缺少读取外部存储设备权限";
            case "android.permission.READ_PHONE_STATE":
                return "缺少读取手机设备状态权限";
            case "android.permission.CALL_PHONE":
                return "缺少拨打电话权限";
            case "android.permission.WRITE_EXTERNAL_STORAGE":
                return "缺少写文件权限";
            case "android.permission.READ_CONTACTS":
                return "缺少读取通讯录权限";
            default:
                return "缺少" + str + "权限";
        }
    }

    public static void requestOverLay(Activity activity) {
        if (activity != null) {
            try {
                Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + activity.getPackageName()));
                intent.putExtra("name", "name");
                activity.startActivityForResult(intent, 10006);
            } catch (Exception e7) {
                L.e(TAG, e7);
            }
        }
    }
}
