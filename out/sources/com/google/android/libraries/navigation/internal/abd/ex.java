package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public enum ex implements com.google.android.libraries.navigation.internal.adh.bm {
    UNKNOWN_SEVERITY(0),
    HIGH_SEVERITY(1),
    MODERATE_SEVERITY(2),
    LOW_SEVERITY(3);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f10305f;

    ex(int i7) {
        this.f10305f = i7;
    }

    public static ex b(int i7) {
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
        return this.f10305f;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f10305f);
    }
}
