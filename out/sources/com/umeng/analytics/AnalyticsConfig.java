package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.ay;
import com.umeng.analytics.pro.l;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class AnalyticsConfig {
    public static boolean CATCH_EXCEPTION = false;
    public static boolean CHANGE_CATCH_EXCEPTION_NOTALLOW = true;
    public static boolean CLEAR_EKV_BL = false;
    public static boolean CLEAR_EKV_WL = false;
    public static final String DEBUG_KEY = "debugkey";
    public static final String DEBUG_MODE_PERIOD = "sendaging";
    public static String GPU_RENDERER = "";
    public static String GPU_VENDER = "";
    public static final String RTD_PERIOD = "period";
    public static final String RTD_START_TIME = "startTime";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static double[] f45815a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f45816b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f45817c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f45818d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f45819e = 0;
    public static boolean enable = true;
    public static long kContinueSessionMillis = 30000;
    public static String mWrapperType;
    public static String mWrapperVersion;
    public static final String RTD_SP_FILE = ay.b().b(ay.A);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Object f45820f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f45821g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f45822h = "";

    static void a(String str) {
        f45817c = str;
    }

    public static String getAppkey(Context context) {
        return UMUtils.getAppkey(context);
    }

    public static String getChannel(Context context) {
        return UMUtils.getChannel(context);
    }

    public static String getGameSdkVersion(Context context) {
        try {
            Class<?> cls = Class.forName("com.umeng.analytics.game.GameSdkVersion");
            return (String) cls.getDeclaredField("SDK_VERSION").get(cls);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static double[] getLocation() {
        return f45815a;
    }

    public static String getRealTimeDebugKey() {
        String str;
        synchronized (f45820f) {
            str = f45822h;
        }
        return str;
    }

    public static String getSecretKey(Context context) {
        if (TextUtils.isEmpty(f45818d)) {
            f45818d = com.umeng.common.b.a(context).c();
        }
        return f45818d;
    }

    public static int getVerticalType(Context context) {
        if (f45819e == 0) {
            f45819e = com.umeng.common.b.a(context).d();
        }
        return f45819e;
    }

    public static boolean isRealTimeDebugMode() {
        boolean z6;
        synchronized (f45820f) {
            z6 = f45821g;
        }
        return z6;
    }

    public static void turnOffRealTimeDebug() {
        synchronized (f45820f) {
            f45821g = false;
            f45822h = "";
        }
    }

    public static void turnOnRealTimeDebug(Map<String, String> map) {
        synchronized (f45820f) {
            try {
                f45821g = true;
                if (map != null && map.containsKey(DEBUG_KEY)) {
                    f45822h = map.get(DEBUG_KEY);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            UMLog.aq(l.A, 0, "\\|");
        } else {
            f45818d = str;
            com.umeng.common.b.a(context).a(f45818d);
        }
    }

    static void a(Context context, int i7) {
        f45819e = i7;
        com.umeng.common.b.a(context).a(f45819e);
    }
}
