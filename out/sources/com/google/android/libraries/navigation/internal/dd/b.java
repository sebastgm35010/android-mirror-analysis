package com.google.android.libraries.navigation.internal.dd;

import com.google.maps.android.BuildConfig;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f22422a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f22423b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f22424c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f22425d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f22426e = 5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ int[] f22427f = {f22422a, f22423b, f22424c, f22425d, f22426e};

    public static /* synthetic */ String a(int i7) {
        if (i7 == 1) {
            return GrsBaseInfo.CountryCodeSource.UNKNOWN;
        }
        if (i7 == 2) {
            return "HARDWARE_MISSING";
        }
        if (i7 == 3) {
            return "ENABLED";
        }
        if (i7 != 4) {
            return i7 != 5 ? BuildConfig.TRAVIS : "DISABLED_BY_SECURITY";
        }
        return "DISABLED_BY_SETTING";
    }

    public static int[] values$ar$edu$bcdb10f3_0() {
        return new int[]{f22422a, f22423b, f22424c, f22425d, f22426e};
    }
}
