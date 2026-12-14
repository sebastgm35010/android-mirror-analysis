package com.google.android.libraries.navigation.internal.afd;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final class aa implements Serializable, x {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final x f20108a;

    protected aa(x xVar) {
        this.f20108a = xVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.x
    public final /* synthetic */ int a(Short sh, Short sh2) {
        return w.b(this, sh, sh2);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.x
    public final int b(short s6, short s7) {
        return this.f20108a.b(s7, s6);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.x
    public final x c() {
        return this.f20108a;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return a((Short) obj, (Short) obj2);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.x
    public final /* synthetic */ x d(x xVar) {
        return new v(this, xVar);
    }

    @Override // java.util.Comparator
    public final /* synthetic */ Comparator reversed() {
        return this.f20108a;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ Comparator thenComparing(Comparator comparator) {
        return w.d(this, comparator);
    }
}
