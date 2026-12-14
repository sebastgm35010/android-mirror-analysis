package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public enum dt implements com.google.android.libraries.navigation.internal.adh.bm {
    STRAIGHT(0),
    SLIGHT(1),
    NORMAL(2),
    SHARP(3),
    U_TURN(4),
    MERGE(5);


    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f13696g;

    dt(int i7) {
        this.f13696g = i7;
    }

    public static dt b(int i7) {
        if (i7 == 0) {
            return STRAIGHT;
        }
        if (i7 == 1) {
            return SLIGHT;
        }
        if (i7 == 2) {
            return NORMAL;
        }
        if (i7 == 3) {
            return SHARP;
        }
        if (i7 == 4) {
            return U_TURN;
        }
        if (i7 != 5) {
            return null;
        }
        return MERGE;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f13696g;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f13696g);
    }
}
