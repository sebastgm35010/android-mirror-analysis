package com.google.android.libraries.navigation.internal.na;

import com.google.android.libraries.navigation.internal.adh.bm;

/* JADX INFO: loaded from: classes4.dex */
public enum o implements bm {
    GMM_SERVER_ONLY(0),
    CLEARCUT_SERVICE_ONLY(1),
    DUAL_WRITE(2),
    NON_LOG204_CLEARCUT_ONLY_LOG204_GMM_SERVER_ONLY(3),
    NON_LOG204_CLEARCUT_ONLY_LOG204_DUAL_WRITE(4);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f29208f;

    o(int i7) {
        this.f29208f = i7;
    }

    public static o b(int i7) {
        if (i7 == 0) {
            return GMM_SERVER_ONLY;
        }
        if (i7 == 1) {
            return CLEARCUT_SERVICE_ONLY;
        }
        if (i7 == 2) {
            return DUAL_WRITE;
        }
        if (i7 == 3) {
            return NON_LOG204_CLEARCUT_ONLY_LOG204_GMM_SERVER_ONLY;
        }
        if (i7 != 4) {
            return null;
        }
        return NON_LOG204_CLEARCUT_ONLY_LOG204_DUAL_WRITE;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f29208f;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f29208f);
    }
}
