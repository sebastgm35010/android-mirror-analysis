package com.google.android.libraries.navigation.internal.aeg;

/* JADX INFO: loaded from: classes4.dex */
public enum ca implements com.google.android.libraries.navigation.internal.adh.bm {
    FRONT(1),
    LEFT(2),
    BACK(3),
    RIGHT(4),
    UP(5),
    DOWN(6);


    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f17885h;

    ca(int i7) {
        this.f17885h = i7;
    }

    public static ca b(int i7) {
        switch (i7) {
            case 1:
                return FRONT;
            case 2:
                return LEFT;
            case 3:
                return BACK;
            case 4:
                return RIGHT;
            case 5:
                return UP;
            case 6:
                return DOWN;
            default:
                return null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f17885h;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f17885h);
    }
}
