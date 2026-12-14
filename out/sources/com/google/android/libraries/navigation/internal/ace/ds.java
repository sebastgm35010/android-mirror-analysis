package com.google.android.libraries.navigation.internal.ace;

import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class ds {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f11811a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f11812b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f11813c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ int[] f11814d = {f11811a, f11812b, f11813c};

    public static /* synthetic */ String a(int i7) {
        if (i7 == 1) {
            return "CENTER_JUSTIFY";
        }
        if (i7 != 2) {
            return i7 != 3 ? BuildConfig.TRAVIS : "RIGHT_JUSTIFY";
        }
        return "LEFT_JUSTIFY";
    }

    public static /* synthetic */ int b(int i7) {
        if (i7 != 0) {
            return i7;
        }
        throw null;
    }

    public static int c(int i7) {
        if (i7 == 1) {
            return f11811a;
        }
        if (i7 == 2) {
            return f11812b;
        }
        if (i7 != 3) {
            return 0;
        }
        return f11813c;
    }

    public static int[] values$ar$edu$9906cc93_0() {
        return new int[]{f11811a, f11812b, f11813c};
    }
}
