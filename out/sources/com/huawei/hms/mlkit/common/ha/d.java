package com.huawei.hms.mlkit.common.ha;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import net.easyconn.carman.mirror.PalaceGridItemLocal;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f43588a = "d";

    public static String a(Context context) {
        return context == null ? "" : ((TelephonyManager) context.getSystemService(PalaceGridItemLocal.KEY_PHONE)).getNetworkOperator();
    }

    public static String b() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getDeclaredMethod("get", String.class).invoke(cls, "ro.build.version.emui");
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException | Exception unused2) {
            return "";
        }
    }

    public static String c() {
        return Build.VERSION.RELEASE;
    }

    public static String d() {
        return "";
    }

    public static String e() {
        return "MLKit";
    }

    public static String a() {
        return Build.MODEL;
    }

    public static String b(Context context) {
        if (context == null) {
            return "Unknown";
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.getType() == 1) {
            return "wifi";
        }
        if (activeNetworkInfo == null || activeNetworkInfo.getType() != 0) {
            return "Unknown";
        }
        String subtypeName = activeNetworkInfo.getSubtypeName();
        switch (((TelephonyManager) context.getSystemService(PalaceGridItemLocal.KEY_PHONE)).getNetworkType()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return "2G";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return "3G";
            case 13:
                return "4G";
            default:
                return (subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000")) ? "3G" : subtypeName;
        }
    }

    public static LinkedHashMap<String, String> a(HianalyticsLog hianalyticsLog) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put(WiseOpenHianalyticsData.UNION_PACKAGE, hianalyticsLog.f43549a);
        linkedHashMap.put("appid", hianalyticsLog.f43550b);
        linkedHashMap.put(WiseOpenHianalyticsData.UNION_VERSION, hianalyticsLog.f43551c);
        linkedHashMap.put("service", hianalyticsLog.f43552d);
        linkedHashMap.put(WiseOpenHianalyticsData.UNION_API_NAME, hianalyticsLog.f43553e);
        linkedHashMap.put("result", hianalyticsLog.f43554f);
        linkedHashMap.put(WiseOpenHianalyticsData.UNION_COSTTIME, hianalyticsLog.f43555g);
        linkedHashMap.put(WiseOpenHianalyticsData.UNION_CALLTIME, hianalyticsLog.f43556h);
        linkedHashMap.put("transId", hianalyticsLog.f43557i);
        linkedHashMap.put("operator", hianalyticsLog.f43558j);
        linkedHashMap.put("networkType", hianalyticsLog.f43559k);
        linkedHashMap.put("apkVersion", hianalyticsLog.f43561m);
        linkedHashMap.put("appName", hianalyticsLog.f43562n);
        linkedHashMap.put("countryCode", hianalyticsLog.f43563o);
        linkedHashMap.put("deviceType", hianalyticsLog.f43564p);
        linkedHashMap.put("emuiVersion", hianalyticsLog.f43565q);
        linkedHashMap.put("androidVersion", hianalyticsLog.f43566r);
        linkedHashMap.put("moduleName", hianalyticsLog.f43567s);
        linkedHashMap.put("moduleVersion", hianalyticsLog.f43568t);
        linkedHashMap.put("deviceCategory", hianalyticsLog.f43569u);
        return linkedHashMap;
    }

    public static a a(Context context, Bundle bundle) {
        if (bundle == null) {
            return new a();
        }
        String string = bundle.getString("packageName");
        if (string == null || string.equals("")) {
            b.b(f43588a, "packageName from bundle is null.");
            string = context.getPackageName();
        }
        return new a(string, bundle.getString("appid"), bundle.getString("com.huawei.hms.client.service.name:ml-computer-vision"), bundle.getString("appName"), bundle.getBoolean("openHa"), bundle.getString("countryCode"));
    }
}
