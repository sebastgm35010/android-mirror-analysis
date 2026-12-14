package com.google.android.libraries.navigation.internal.ea;

/* JADX INFO: loaded from: classes4.dex */
public final class ae {
    public static float a(float f7) {
        if (f7 >= 16.0f) {
            return 1.0f;
        }
        if (f7 < 12.0f) {
            return 0.75f;
        }
        return ((f7 - 12.0f) * 0.0625f) + 0.75f;
    }

    public static float b(float f7, float f8) {
        return (f7 / 2.0f) * f8;
    }
}
