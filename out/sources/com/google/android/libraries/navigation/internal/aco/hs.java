package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public enum hs implements com.google.android.libraries.navigation.internal.adh.bm {
    TURN_UNKNOWN(0),
    TURN_SLIGHT(1),
    TURN_NORMAL(2),
    TURN_SHARP(3),
    TURN_KEEP(4),
    TURN_UTURN(5),
    TURN_STRAIGHT(6),
    TURN_MERGE(7),
    TURN_FORK(8);


    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f14082j;

    hs(int i7) {
        this.f14082j = i7;
    }

    public static hs b(int i7) {
        switch (i7) {
            case 0:
                return TURN_UNKNOWN;
            case 1:
                return TURN_SLIGHT;
            case 2:
                return TURN_NORMAL;
            case 3:
                return TURN_SHARP;
            case 4:
                return TURN_KEEP;
            case 5:
                return TURN_UTURN;
            case 6:
                return TURN_STRAIGHT;
            case 7:
                return TURN_MERGE;
            case 8:
                return TURN_FORK;
            default:
                return null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f14082j;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f14082j);
    }
}
