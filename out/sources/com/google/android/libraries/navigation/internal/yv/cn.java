package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public enum cn implements com.google.android.libraries.navigation.internal.adh.bm {
    UNKNOWN(0),
    RAW(1),
    RAW_ONLY(2),
    CLIENT_SNAPPED(3),
    CLIENT_SNAPPED_ONLY(6);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f41626f;

    cn(int i7) {
        this.f41626f = i7;
    }

    public static cn b(int i7) {
        if (i7 == 0) {
            return UNKNOWN;
        }
        if (i7 == 1) {
            return RAW;
        }
        if (i7 == 2) {
            return RAW_ONLY;
        }
        if (i7 == 3) {
            return CLIENT_SNAPPED;
        }
        if (i7 != 6) {
            return null;
        }
        return CLIENT_SNAPPED_ONLY;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f41626f;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f41626f);
    }
}
