package com.umeng.commonsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.pro.ay;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f47165b = "lastReqTime";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f47166c = 48;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f47167d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f47168e = 720;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f47169f = "iss";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f47170g = "sinr";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f47171h = "clean";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f47172i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static int f47173j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f47164a = ay.b().b(ay.f46009z);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Object f47174k = new Object();

    static {
        f47172i = false;
        f47173j = f47168e;
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            String strImprintProperty = UMEnvelopeBuild.imprintProperty(appContext, f47169f, "");
            if (TextUtils.isEmpty(strImprintProperty) || !"1".equals(strImprintProperty)) {
                return;
            }
            synchronized (f47174k) {
                f47172i = true;
            }
            String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(appContext, f47170g, "");
            if (TextUtils.isEmpty(strImprintProperty)) {
                f47173j = 48;
                return;
            }
            try {
                f47173j = a(Integer.parseInt(strImprintProperty2));
            } catch (Throwable unused) {
                f47173j = 48;
            }
        }
    }

    private static int a(int i7) {
        if (i7 > f47168e) {
            return f47168e;
        }
        if (i7 < 1) {
            return 1;
        }
        return i7;
    }

    public static long b(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f47164a, 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getLong(f47165b, 0L);
        }
        return 0L;
    }

    public static void c(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f47164a, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putBoolean(f47171h, true).commit();
        }
    }

    public static void d(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f47164a, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putBoolean(f47171h, false).commit();
        }
    }

    public static boolean e(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f47164a, 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getBoolean(f47171h, false);
        }
        return false;
    }

    public static boolean a() {
        boolean z6;
        synchronized (f47174k) {
            z6 = f47172i;
        }
        return z6;
    }

    public static int a(Context context) {
        int i7;
        synchronized (f47174k) {
            i7 = f47173j;
        }
        return i7;
    }

    public static boolean a(long j7, long j8, int i7) {
        Date date = new Date(j8);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j7));
        calendar.add(10, i7);
        return date.after(calendar.getTime());
    }

    public static void a(Context context, long j7) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f47164a, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong(f47165b, j7).commit();
        }
    }
}
