package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public enum ej implements com.google.android.libraries.navigation.internal.adh.bm {
    UNKNOWN_STARTUP_EVENT_ACCOUNT_STATE(0),
    SIGNED_OUT_AS_UNKNOWN(1),
    RESTORED_AS_SIGNED_IN(2);


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f41318d;

    ej(int i7) {
        this.f41318d = i7;
    }

    public static ej b(int i7) {
        if (i7 == 0) {
            return UNKNOWN_STARTUP_EVENT_ACCOUNT_STATE;
        }
        if (i7 == 1) {
            return SIGNED_OUT_AS_UNKNOWN;
        }
        if (i7 != 2) {
            return null;
        }
        return RESTORED_AS_SIGNED_IN;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f41318d;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f41318d);
    }
}
