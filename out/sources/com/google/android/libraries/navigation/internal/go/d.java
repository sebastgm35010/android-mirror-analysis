package com.google.android.libraries.navigation.internal.go;

import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f25062a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f25063b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ int[] f25064c = {f25062a, f25063b};

    public static /* synthetic */ String a(int i7) {
        if (i7 != 1) {
            return i7 != 2 ? BuildConfig.TRAVIS : "GET";
        }
        return "DEFAULT";
    }

    public static int b(int i7) {
        if (i7 == 0) {
            return f25062a;
        }
        if (i7 != 1) {
            return 0;
        }
        return f25063b;
    }

    public static int[] values$ar$edu$167bf89d_0() {
        return new int[]{f25062a, f25063b};
    }
}
