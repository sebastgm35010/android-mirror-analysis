package com.google.android.libraries.navigation.internal.di;

import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f22646a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f22647b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f22648c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f22649d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ int[] f22650e = {f22646a, f22647b, f22648c, f22649d};

    public static /* synthetic */ String a(int i7) {
        if (i7 == 1) {
            return "UNKNOWN_PROVIDER";
        }
        if (i7 == 2) {
            return "AUTOMOTIVE_HEADING";
        }
        if (i7 != 3) {
            return i7 != 4 ? BuildConfig.TRAVIS : "GNSS_BEARING";
        }
        return "INERTIALS_MONITOR";
    }

    public static int b(int i7) {
        if (i7 == 0) {
            return f22646a;
        }
        if (i7 == 1) {
            return f22647b;
        }
        if (i7 == 2) {
            return f22648c;
        }
        if (i7 != 3) {
            return 0;
        }
        return f22649d;
    }

    public static int[] values$ar$edu$4ac19ef6_0() {
        return new int[]{f22646a, f22647b, f22648c, f22649d};
    }
}
