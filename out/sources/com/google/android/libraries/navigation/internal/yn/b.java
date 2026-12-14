package com.google.android.libraries.navigation.internal.yn;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final double f40494a = Math.sqrt(3.0d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final double f40495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final double f40496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f40497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f40498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[][] f40499f;

    static {
        double d7;
        double d8 = 1.0d;
        do {
            d8 /= 2.0d;
            d7 = d8 / 2.0d;
        } while (d7 + 1.0d != 1.0d);
        f40495b = d8;
        f40496c = d7;
        f40497d = new a(d7 * 8.0d);
        f40498e = new int[]{1, 0, 0, 3};
        f40499f = new int[][]{new int[]{0, 1, 3, 2}, new int[]{0, 2, 3, 1}, new int[]{3, 2, 0, 1}, new int[]{3, 1, 0, 2}};
    }
}
