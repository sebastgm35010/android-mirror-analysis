package com.google.android.libraries.navigation.internal.go;

import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f25072a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f25073b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f25074c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ int[] f25075d = {f25072a, f25073b, f25074c};

    public static /* synthetic */ String a(int i7) {
        if (i7 == 1) {
            return "UNSPECIFIED";
        }
        if (i7 != 2) {
            return i7 != 3 ? BuildConfig.TRAVIS : "TIME_DEFERRABLE";
        }
        return "TIME_CRITICAL";
    }

    public static /* synthetic */ int b(int i7) {
        if (i7 != 0) {
            return i7;
        }
        throw null;
    }

    public static int c(int i7) {
        if (i7 == 0) {
            return f25072a;
        }
        if (i7 == 1) {
            return f25073b;
        }
        if (i7 != 2) {
            return 0;
        }
        return f25074c;
    }

    public static int[] values$ar$edu$cdf3099a_0() {
        return new int[]{f25072a, f25073b, f25074c};
    }
}
