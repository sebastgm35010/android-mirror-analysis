package com.google.android.libraries.navigation.internal.gc;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.maps.android.BuildConfig;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f24773a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f24774b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f24775c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f24776d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ int[] f24777e = {f24773a, f24774b, f24775c, f24776d};

    public static /* synthetic */ String a(int i7) {
        if (i7 == 1) {
            return GrsBaseInfo.CountryCodeSource.UNKNOWN;
        }
        if (i7 == 2) {
            return "LOW";
        }
        if (i7 != 3) {
            return i7 != 4 ? BuildConfig.TRAVIS : "HIGH";
        }
        return "MID";
    }

    public static int b(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService(EasyDriveProp.ACTIVITY);
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ar.q(activityManager);
        activityManager.getMemoryInfo(memoryInfo);
        Resources resources = context.getResources();
        ar.q(resources);
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        ar.q(displayMetrics);
        int iMax = (int) Math.max(displayMetrics.xdpi, displayMetrics.ydpi);
        int i7 = Build.VERSION.SDK_INT;
        long j7 = memoryInfo.totalMem;
        if ((j7 >= 8589934592L && i7 >= 31 && iMax >= 371) || (j7 >= 6442450944L && i7 >= 33 && iMax >= 371)) {
            return f24776d;
        }
        if ((j7 < 6442450944L || (i7 >= 33 && iMax >= 371)) && (j7 <= 2147483648L || i7 < 31)) {
            return (j7 <= 2147483648L || i7 < 31) ? f24774b : f24773a;
        }
        return f24775c;
    }

    public static int[] values$ar$edu$a4c0f0f2_0() {
        return new int[]{f24773a, f24774b, f24775c, f24776d};
    }
}
