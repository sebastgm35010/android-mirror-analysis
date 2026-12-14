package com.google.android.libraries.navigation.internal.wg;

import com.google.android.libraries.navigation.internal.aco.bm;

/* JADX INFO: loaded from: classes4.dex */
public final class n {
    public static float a(float f7, int i7) {
        return (i7 * (f7 + 100.0f)) / 100.0f;
    }

    public static int b(int i7, bm.a aVar) {
        return i7 + (aVar == bm.a.MILES ? 10 : 20);
    }

    public static int c(int i7, bm.a aVar) {
        return i7 + (aVar == bm.a.MILES ? 5 : 10);
    }
}
