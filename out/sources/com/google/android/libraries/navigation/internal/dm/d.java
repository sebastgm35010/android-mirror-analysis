package com.google.android.libraries.navigation.internal.dm;

/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public static float a(float f7, float f8, float f9) {
        return (f7 * f8) + ((1.0f - f7) * f9);
    }

    public static float b(float f7, float f8, float f9) {
        while (f7 >= f9) {
            f7 -= 360.0f;
        }
        while (f7 < f8) {
            f7 += 360.0f;
        }
        return f7;
    }
}
