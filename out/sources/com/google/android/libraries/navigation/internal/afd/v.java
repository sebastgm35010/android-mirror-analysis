package com.google.android.libraries.navigation.internal.afd;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v implements Serializable, x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f20158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f20159b;

    public /* synthetic */ v(x xVar, x xVar2) {
        this.f20158a = xVar;
        this.f20159b = xVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.x
    public final /* synthetic */ int a(Short sh, Short sh2) {
        return w.b(this, sh, sh2);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.x
    public final int b(short s6, short s7) {
        int iB = this.f20158a.b(s6, s7);
        return iB == 0 ? this.f20159b.b(s6, s7) : iB;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.x
    public final /* synthetic */ x c() {
        return ac.a(this);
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
    public final /* bridge */ /* synthetic */ Comparator reversed() {
        return c();
    }

    @Override // java.util.Comparator
    public final /* synthetic */ Comparator thenComparing(Comparator comparator) {
        return w.d(this, comparator);
    }
}
