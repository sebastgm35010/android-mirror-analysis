package com.google.android.libraries.navigation.internal.aca;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f11191a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f11192b = 3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f11193c = 4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f11194d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ int[] f11195e = {f11191a, f11192b, f11193c, f11194d};

    public static int a(int i7) {
        if (i7 == 0) {
            throw null;
        }
        if (i7 != f11194d) {
            return i7 - 2;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static int[] values$ar$edu$c0f6bdeb_0() {
        return new int[]{f11191a, f11192b, f11193c, f11194d};
    }
}
