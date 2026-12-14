package com.google.android.libraries.navigation.internal.pf;

import com.google.android.libraries.navigation.internal.ace.ix;

/* JADX INFO: loaded from: classes4.dex */
abstract class aq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final aq f31370a = e(ar.f31372b, ar.f31373c, 3);

    static aq e(ix ixVar, com.google.android.libraries.navigation.internal.pk.i iVar, int i7) {
        if (iVar == null) {
            iVar = ar.f31373c;
        }
        return new l(ixVar, iVar, i7);
    }

    public abstract com.google.android.libraries.navigation.internal.pk.i a();

    public abstract ix b();

    public abstract int c();

    public final boolean d() {
        if (c() != 1 || (b().f12362b & 1) == 0) {
            return c() == 2 && (b().f12362b & 2) != 0;
        }
        return true;
    }
}
