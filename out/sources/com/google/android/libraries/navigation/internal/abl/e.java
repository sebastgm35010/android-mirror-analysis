package com.google.android.libraries.navigation.internal.abl;

import com.google.android.libraries.navigation.internal.adh.bm;

/* JADX INFO: loaded from: classes4.dex */
public enum e implements bm {
    ALL(0),
    EXPLICIT(1),
    LACA(2),
    LACA_INTERNAL(3),
    MAJOR_ROADS_V1_LAUNCH(4),
    MAJOR_ROADS_V1_LAUNCH_INTERNAL(5);


    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10713g;

    e(int i7) {
        this.f10713g = i7;
    }

    public static e b(int i7) {
        if (i7 == 0) {
            return ALL;
        }
        if (i7 == 1) {
            return EXPLICIT;
        }
        if (i7 == 2) {
            return LACA;
        }
        if (i7 == 3) {
            return LACA_INTERNAL;
        }
        if (i7 == 4) {
            return MAJOR_ROADS_V1_LAUNCH;
        }
        if (i7 != 5) {
            return null;
        }
        return MAJOR_ROADS_V1_LAUNCH_INTERNAL;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f10713g;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f10713g);
    }
}
