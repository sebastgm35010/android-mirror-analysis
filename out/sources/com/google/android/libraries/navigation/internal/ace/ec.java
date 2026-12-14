package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public enum ec implements com.google.android.libraries.navigation.internal.adh.bm {
    BOTTOM_RIGHT_TO_TOP_LEFT(0),
    BOTTOM_RIGHT_TO_TOP_RIGHT(1),
    BOTTOM_CENTER_TO_TOP_CENTER(2),
    BOTTOM_LEFT_TO_TOP_LEFT(3),
    BOTTOM_LEFT_TO_TOP_RIGHT(4),
    TOP_RIGHT_TO_TOP_LEFT(5),
    CENTER_RIGHT_TO_CENTER_LEFT(6),
    BOTTOM_RIGHT_TO_BOTTOM_LEFT(7),
    TOP_LEFT_TO_TOP_RIGHT(8),
    CENTER_LEFT_TO_CENTER_RIGHT(9),
    BOTTOM_LEFT_TO_BOTTOM_RIGHT(10),
    TOP_RIGHT_TO_BOTTOM_LEFT(11),
    TOP_RIGHT_TO_BOTTOM_RIGHT(12),
    TOP_CENTER_TO_BOTTOM_CENTER(13),
    TOP_LEFT_TO_BOTTOM_LEFT(14),
    TOP_LEFT_TO_BOTTOM_RIGHT(15);


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f11865q;

    ec(int i7) {
        this.f11865q = i7;
    }

    public static ec b(int i7) {
        switch (i7) {
            case 0:
                return BOTTOM_RIGHT_TO_TOP_LEFT;
            case 1:
                return BOTTOM_RIGHT_TO_TOP_RIGHT;
            case 2:
                return BOTTOM_CENTER_TO_TOP_CENTER;
            case 3:
                return BOTTOM_LEFT_TO_TOP_LEFT;
            case 4:
                return BOTTOM_LEFT_TO_TOP_RIGHT;
            case 5:
                return TOP_RIGHT_TO_TOP_LEFT;
            case 6:
                return CENTER_RIGHT_TO_CENTER_LEFT;
            case 7:
                return BOTTOM_RIGHT_TO_BOTTOM_LEFT;
            case 8:
                return TOP_LEFT_TO_TOP_RIGHT;
            case 9:
                return CENTER_LEFT_TO_CENTER_RIGHT;
            case 10:
                return BOTTOM_LEFT_TO_BOTTOM_RIGHT;
            case 11:
                return TOP_RIGHT_TO_BOTTOM_LEFT;
            case 12:
                return TOP_RIGHT_TO_BOTTOM_RIGHT;
            case 13:
                return TOP_CENTER_TO_BOTTOM_CENTER;
            case 14:
                return TOP_LEFT_TO_BOTTOM_LEFT;
            case 15:
                return TOP_LEFT_TO_BOTTOM_RIGHT;
            default:
                return null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f11865q;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f11865q);
    }
}
