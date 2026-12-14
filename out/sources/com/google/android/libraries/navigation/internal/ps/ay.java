package com.google.android.libraries.navigation.internal.ps;

/* JADX INFO: loaded from: classes4.dex */
public final class ay {
    public static float a(int i7) {
        return i7 / 8.0f;
    }

    public static float b(int i7, int i8) {
        if (i8 == 0) {
            return 30.0f;
        }
        return i7 + a(i8);
    }

    public static float c(int i7, int i8) {
        if (i8 == 0) {
            return 30.0f;
        }
        return i7 + a(i8);
    }

    public static float d(int i7, int i8) {
        if (i7 > 0) {
            return i8 == 0 ? i7 - 1 : i7 + a(i8);
        }
        return a(i8);
    }

    public static float e(int i7, int i8) {
        return i8 == 0 ? Math.max(0, i7 - 4) : i7 + a(i8);
    }

    public static boolean f(int i7, int i8) {
        return (i7 & i8) != 0;
    }
}
