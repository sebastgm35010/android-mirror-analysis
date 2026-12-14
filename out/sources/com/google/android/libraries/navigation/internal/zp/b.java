package com.google.android.libraries.navigation.internal.zp;

import com.google.android.libraries.navigation.internal.adh.bm;

/* JADX INFO: loaded from: classes4.dex */
public enum b implements bm {
    UNKNOWN_CAMERA_SURFACE(0),
    LEGACY_CAMERA_SURFACE(1),
    SHARED_CAMERA_SURFACE(2),
    IGMM_CARPLAY_SURFACE(3),
    AGMM_PROJECTED_SURFACE(4);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f42549f;

    b(int i7) {
        this.f42549f = i7;
    }

    public static b b(int i7) {
        if (i7 == 0) {
            return UNKNOWN_CAMERA_SURFACE;
        }
        if (i7 == 1) {
            return LEGACY_CAMERA_SURFACE;
        }
        if (i7 == 2) {
            return SHARED_CAMERA_SURFACE;
        }
        if (i7 == 3) {
            return IGMM_CARPLAY_SURFACE;
        }
        if (i7 != 4) {
            return null;
        }
        return AGMM_PROJECTED_SURFACE;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f42549f;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f42549f);
    }
}
