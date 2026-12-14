package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
final class gg implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Comparator f39934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f39935b;

    public gg(Comparator comparator, Object[] objArr) {
        this.f39934a = comparator;
        this.f39935b = objArr;
    }

    Object readResolve() {
        gf gfVar = new gf(this.f39934a);
        gfVar.o(this.f39935b);
        return gfVar.i();
    }
}
