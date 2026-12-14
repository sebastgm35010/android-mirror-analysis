package com.google.android.libraries.navigation.internal.jx;

import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f27201a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f27202b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ int[] f27203c = {f27201a, f27202b};

    public static /* synthetic */ String a(int i7) {
        if (i7 != 1) {
            return i7 != 2 ? BuildConfig.TRAVIS : "AUXILIARY";
        }
        return "MAIN";
    }

    public static int[] values$ar$edu$c2d38ee0_0() {
        return new int[]{f27201a, f27202b};
    }
}
