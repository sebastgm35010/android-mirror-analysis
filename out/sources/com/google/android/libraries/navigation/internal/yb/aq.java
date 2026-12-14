package com.google.android.libraries.navigation.internal.yb;

/* JADX INFO: loaded from: classes4.dex */
enum aq {
    STRONG,
    SOFT,
    WEAK;

    final com.google.android.libraries.navigation.internal.ya.y a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return com.google.android.libraries.navigation.internal.ya.w.f39546a;
        }
        if (iOrdinal == 1 || iOrdinal == 2) {
            return com.google.android.libraries.navigation.internal.ya.x.f39547a;
        }
        throw null;
    }
}
