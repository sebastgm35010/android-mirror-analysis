package com.google.android.libraries.navigation.internal.acv;

import com.google.android.libraries.navigation.internal.adh.bm;

/* JADX INFO: loaded from: classes4.dex */
public enum al implements bm {
    DRIVE(0),
    BICYCLE(1),
    WALK(2),
    TRANSIT(3),
    FLY(4),
    TWO_WHEELER(9),
    MIXED(6),
    TAXI(8),
    BIKESHARING(11),
    TAXICAB(10);


    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f14776k;

    al(int i7) {
        this.f14776k = i7;
    }

    public static al b(int i7) {
        switch (i7) {
            case 0:
                return DRIVE;
            case 1:
                return BICYCLE;
            case 2:
                return WALK;
            case 3:
                return TRANSIT;
            case 4:
                return FLY;
            case 5:
            case 7:
            default:
                return null;
            case 6:
                return MIXED;
            case 8:
                return TAXI;
            case 9:
                return TWO_WHEELER;
            case 10:
                return TAXICAB;
            case 11:
                return BIKESHARING;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f14776k;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f14776k);
    }
}
