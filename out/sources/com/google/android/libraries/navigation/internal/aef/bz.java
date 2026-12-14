package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public enum bz implements com.google.android.libraries.navigation.internal.adh.bm {
    GMM_SERVER_ONLY(1),
    CLEARCUT_SERVICE_ONLY(2),
    DUAL_WRITE(3),
    NON_LOG204_CLEARCUT_ONLY_LOG204_GMM_SERVER_ONLY(4),
    NON_LOG204_CLEARCUT_ONLY_LOG204_DUAL_WRITE(5);


    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f16538g;

    bz(int i7) {
        this.f16538g = i7;
    }

    public static bz b(int i7) {
        if (i7 == 1) {
            return GMM_SERVER_ONLY;
        }
        if (i7 == 2) {
            return CLEARCUT_SERVICE_ONLY;
        }
        if (i7 == 3) {
            return DUAL_WRITE;
        }
        if (i7 == 4) {
            return NON_LOG204_CLEARCUT_ONLY_LOG204_GMM_SERVER_ONLY;
        }
        if (i7 != 5) {
            return null;
        }
        return NON_LOG204_CLEARCUT_ONLY_LOG204_DUAL_WRITE;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f16538g;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f16538g);
    }
}
