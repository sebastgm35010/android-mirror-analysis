package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public enum hq implements com.google.android.libraries.navigation.internal.adh.bm {
    SIDE_LEFT(1),
    SIDE_RIGHT(2),
    SIDE_UNSPECIFIED(3);


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f14070d;

    hq(int i7) {
        this.f14070d = i7;
    }

    public static hq b(int i7) {
        if (i7 == 1) {
            return SIDE_LEFT;
        }
        if (i7 == 2) {
            return SIDE_RIGHT;
        }
        if (i7 != 3) {
            return null;
        }
        return SIDE_UNSPECIFIED;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f14070d;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f14070d);
    }
}
