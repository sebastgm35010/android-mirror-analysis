package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class gk extends da {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Iterable f39939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.ya.as f39940b;

    public gk(Iterable iterable, com.google.android.libraries.navigation.internal.ya.as asVar) {
        this.f39939a = iterable;
        this.f39940b = asVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator it = this.f39939a.iterator();
        com.google.android.libraries.navigation.internal.ya.ar.q(it);
        com.google.android.libraries.navigation.internal.ya.as asVar = this.f39940b;
        com.google.android.libraries.navigation.internal.ya.ar.q(asVar);
        return new gq(it, asVar);
    }
}
