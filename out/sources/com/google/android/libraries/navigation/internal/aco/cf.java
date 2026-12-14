package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public enum cf implements com.google.android.libraries.navigation.internal.adh.bm {
    POSITION_UNKNOWN(0),
    POSITION_START(1),
    POSITION_END(2);


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f13544e;

    cf(int i7) {
        this.f13544e = i7;
    }

    public static cf b(int i7) {
        if (i7 == 0) {
            return POSITION_UNKNOWN;
        }
        if (i7 == 1) {
            return POSITION_START;
        }
        if (i7 != 2) {
            return null;
        }
        return POSITION_END;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f13544e;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f13544e);
    }
}
