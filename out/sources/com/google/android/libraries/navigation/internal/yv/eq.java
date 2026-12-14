package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public enum eq implements com.google.android.libraries.navigation.internal.adh.bm {
    UNKNOWN_CLIENT_SIDE_DEVICE_TIER(0),
    LOW(1),
    MID(2),
    HIGH(3);


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f41794e;

    eq(int i7) {
        this.f41794e = i7;
    }

    public static eq b(int i7) {
        if (i7 == 0) {
            return UNKNOWN_CLIENT_SIDE_DEVICE_TIER;
        }
        if (i7 == 1) {
            return LOW;
        }
        if (i7 == 2) {
            return MID;
        }
        if (i7 != 3) {
            return null;
        }
        return HIGH;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f41794e;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f41794e);
    }
}
