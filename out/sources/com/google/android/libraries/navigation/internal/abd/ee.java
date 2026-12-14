package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public enum ee implements com.google.android.libraries.navigation.internal.adh.bm {
    UNKNOWN_SEVERITY(0),
    HIGH_SEVERITY(1),
    MODERATE_SEVERITY(2),
    LOW_SEVERITY(3);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f10240f;

    ee(int i7) {
        this.f10240f = i7;
    }

    public static ee b(int i7) {
        if (i7 == 0) {
            return UNKNOWN_SEVERITY;
        }
        if (i7 == 1) {
            return HIGH_SEVERITY;
        }
        if (i7 == 2) {
            return MODERATE_SEVERITY;
        }
        if (i7 != 3) {
            return null;
        }
        return LOW_SEVERITY;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f10240f;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f10240f);
    }
}
