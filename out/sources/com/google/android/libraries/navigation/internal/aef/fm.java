package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public enum fm implements com.google.android.libraries.navigation.internal.adh.bm {
    UNKNOWN_RELEASE_LEVEL(0),
    DEV(100),
    FISHFOOD(200),
    DOGFOOD(300),
    PREVIEW(400),
    RELEASE(500);


    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f16915g;

    fm(int i7) {
        this.f16915g = i7;
    }

    public static fm b(int i7) {
        if (i7 == 0) {
            return UNKNOWN_RELEASE_LEVEL;
        }
        if (i7 == 100) {
            return DEV;
        }
        if (i7 == 200) {
            return FISHFOOD;
        }
        if (i7 == 300) {
            return DOGFOOD;
        }
        if (i7 == 400) {
            return PREVIEW;
        }
        if (i7 != 500) {
            return null;
        }
        return RELEASE;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f16915g;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f16915g);
    }
}
