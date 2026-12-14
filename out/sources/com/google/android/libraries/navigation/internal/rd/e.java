package com.google.android.libraries.navigation.internal.rd;

import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f34011a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f34012b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f34013c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ int[] f34014d = {f34011a, f34012b, f34013c};

    public static /* synthetic */ String a(int i7) {
        if (i7 == 1) {
            return "SIDE_UNSPECIFIED";
        }
        if (i7 != 2) {
            return i7 != 3 ? BuildConfig.TRAVIS : "SIDE_RIGHT";
        }
        return "SIDE_LEFT";
    }

    public static /* synthetic */ int b(int i7) {
        if (i7 != 0) {
            return i7;
        }
        throw null;
    }

    public static int[] values$ar$edu$95315e4_0() {
        return new int[]{f34011a, f34012b, f34013c};
    }
}
