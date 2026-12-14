package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public enum ej implements com.google.android.libraries.navigation.internal.adh.bm {
    UNKNOWN_PROJECTION_BEHAVIOR(0),
    PROJECTION_SCREEN_ALIGNED(1),
    PROJECTION_WORLD_ALIGNED(2);


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f11899e;

    ej(int i7) {
        this.f11899e = i7;
    }

    public static ej b(int i7) {
        if (i7 == 0) {
            return UNKNOWN_PROJECTION_BEHAVIOR;
        }
        if (i7 == 1) {
            return PROJECTION_SCREEN_ALIGNED;
        }
        if (i7 != 2) {
            return null;
        }
        return PROJECTION_WORLD_ALIGNED;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f11899e;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f11899e);
    }
}
