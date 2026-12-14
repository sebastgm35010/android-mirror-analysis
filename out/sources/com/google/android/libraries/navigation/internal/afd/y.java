package com.google.android.libraries.navigation.internal.afd;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
final class y implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Comparator f20160a;

    public y(Comparator comparator) {
        this.f20160a = comparator;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compare(Short sh, Short sh2) {
        return this.f20160a.compare(sh, sh2);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.x
    public final int b(short s6, short s7) {
        return this.f20160a.compare(Short.valueOf(s6), Short.valueOf(s7));
    }

    @Override // com.google.android.libraries.navigation.internal.afd.x
    public final /* synthetic */ x c() {
        return ac.a(this);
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
