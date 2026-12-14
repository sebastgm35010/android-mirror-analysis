package com.google.android.libraries.navigation.internal.acv;

import com.google.android.libraries.navigation.internal.adh.bm;

/* JADX INFO: loaded from: classes4.dex */
public enum s implements bm {
    PNG(0),
    SVG(1),
    JPG(2);


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f14856d;

    s(int i7) {
        this.f14856d = i7;
    }

    public static s b(int i7) {
        if (i7 == 0) {
            return PNG;
        }
        if (i7 == 1) {
            return SVG;
        }
        if (i7 != 2) {
            return null;
        }
        return JPG;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f14856d;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f14856d);
    }
}
