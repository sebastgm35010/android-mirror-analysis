package com.google.android.libraries.navigation.internal.nw;

/* JADX INFO: loaded from: classes4.dex */
public final class e {
    static int a(int i7, float f7) {
        float f8 = f7 * (((i7 >> 24) & 255) / 255.0f);
        return (((int) (f8 * ((i7 >> 16) & 255))) << 24) + (((int) (((i7 >> 8) & 255) * f8)) << 16) + (((int) ((i7 & 255) * f8)) << 8) + ((int) (255.0f * f8));
    }
}
