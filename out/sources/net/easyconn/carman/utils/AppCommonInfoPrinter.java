package net.easyconn.carman.utils;

import android.app.Application;
import android.os.Build;
import net.easyconn.carman.bridge.PermissionBridge;

/* JADX INFO: loaded from: classes8.dex */
public class AppCommonInfoPrinter {
    private static final String TAG = "AppCommonInfoPrinter";

    public static void printAntiDisconnectInfo(boolean z6) {
        try {
            Application applicationA = net.easyconn.carman.common.base.x.a();
            net.easyconn.carman.permission.e floatCheckingPermission = PermissionBridge.getImpl().getFloatCheckingPermission(applicationA);
            net.easyconn.carman.permission.e commonPermission = PermissionBridge.getImpl().getCommonPermission(applicationA, 8);
            net.easyconn.carman.permission.e notificationPermission = PermissionBridge.getImpl().getNotificationPermission(applicationA);
            StringBuilder sb = new StringBuilder();
            sb.append("EasyConn hasIgnoreBatteryOptimization: ");
            sb.append(PermissionCheck.hasIgnoreBatteryOptimization(applicationA));
            sb.append("\n floatPermission = ");
            net.easyconn.carman.permission.e.a aVarF = floatCheckingPermission.f();
            net.easyconn.carman.permission.e.a aVar = net.easyconn.carman.permission.e.a.STATE_GRANT;
            sb.append(aVarF == aVar);
            sb.append(" , window is showing = ");
            sb.append(z6);
            sb.append("\n backgroundLocationPermission: ");
            sb.append(commonPermission.f() == aVar);
            sb.append("\n notificationPermission: ");
            sb.append(notificationPermission.f() == aVar);
            L.c(TAG, sb.toString());
        } catch (Exception e7) {
            L.d(TAG, "printAntiDisconnectInfo: " + e7.getMessage());
        }
    }

    public static void printDisconnectReason(String str, String str2) {
        L.c(TAG, "EasyConn disconnect reason: " + str + ", from : " + str2);
    }

    public static void printInitInfo() {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        String strG = f2.b.g(applicationA);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("EasyConn Version: ");
        stringBuffer.append(strG);
        stringBuffer.append("\n");
        stringBuffer.append("phoneUUID : ");
        stringBuffer.append(f2.a.g(applicationA));
        stringBuffer.append("\n");
        stringBuffer.append("phoneBrand: ");
        stringBuffer.append(Build.BRAND);
        stringBuffer.append("\n");
        stringBuffer.append("phoneModel: ");
        stringBuffer.append(Build.MODEL);
        stringBuffer.append("\n");
        stringBuffer.append("phoneOsVersion: ");
        stringBuffer.append(Build.VERSION.SDK_INT);
        stringBuffer.append("\n");
        stringBuffer.append("phoneOs: ");
        stringBuffer.append(f2.a.f());
        stringBuffer.append("\n");
        stringBuffer.append("package: ");
        stringBuffer.append(f2.a.i());
        stringBuffer.append("\n");
        stringBuffer.append("versionCode: ");
        stringBuffer.append(f2.a.c());
        stringBuffer.append("\n");
        L.c(TAG, stringBuffer.toString());
    }
}
