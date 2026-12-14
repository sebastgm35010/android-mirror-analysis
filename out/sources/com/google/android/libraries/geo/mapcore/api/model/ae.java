package com.google.android.libraries.geo.mapcore.api.model;

/* JADX INFO: loaded from: classes4.dex */
final class ae {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f3622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f3623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f3624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f3625d;

    static {
        int i7 = z.A(0.0d, 180.0d).f3783a;
        f3622a = i7;
        f3623b = i7 + 1;
        f3624c = i7 + 17;
        f3625d = z.A(0.0d, 90.0d).f3783a;
    }

    public static int a(int i7, int i8) {
        int i9 = i7 + 1;
        return i9 < i8 ? i9 : i9 % i8;
    }

    public static boolean b(int i7, int i8) {
        int i9;
        int iAbs = Math.abs(i8);
        int i10 = f3623b;
        return iAbs != i10 && Math.abs(i7) != i10 && (i9 = f3625d) <= i7 && i7 <= i10 && (-i10) <= i8 && i8 <= (-i9);
    }
}
