package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public enum ik implements com.google.android.libraries.navigation.internal.adh.bm {
    UNKNOWN_STYLE(0),
    SLOWER_TRAFFIC(1),
    TRAFFIC_JAM(2);


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f14174e;

    ik(int i7) {
        this.f14174e = i7;
    }

    public static ik b(int i7) {
        if (i7 == 0) {
            return UNKNOWN_STYLE;
        }
        if (i7 == 1) {
            return SLOWER_TRAFFIC;
        }
        if (i7 != 2) {
            return null;
        }
        return TRAFFIC_JAM;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f14174e;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f14174e);
    }
}
