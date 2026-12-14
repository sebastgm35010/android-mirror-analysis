package com.google.android.libraries.navigation.internal.dl;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f22775a = -1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f22776b = Float.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f22777c = Long.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f22778d = Long.MIN_VALUE;

    public static float a(float f7, float f8, float f9) {
        float f10;
        if (f7 < 0.0f) {
            return f8;
        }
        float f11 = 1.0f - f9;
        if (Math.abs(f8 - f7) < 180.0f) {
            return (f9 * f7) + (f11 * f8);
        }
        if (f8 > f7) {
            f10 = f9 * f7;
            f8 -= 360.0f;
        } else {
            f10 = f9 * (f7 - 360.0f);
        }
        return com.google.android.libraries.navigation.internal.dm.d.b(f10 + (f11 * f8), 0.0f, 360.0f);
    }
}
