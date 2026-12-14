package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class ne extends jr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterable f40209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ng f40210b;

    public ne(ng ngVar, Iterable iterable) {
        this.f40210b = ngVar;
        this.f40209a = iterable;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jr
    public final Iterator a() {
        return this.f40209a.iterator();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (!(obj instanceof ln)) {
            return null;
        }
        ln lnVar = (ln) obj;
        ng ngVar = this.f40210b;
        nf nfVar = (nf) ngVar.f40213a.get(lnVar.f40140b);
        if (nfVar == null || !nfVar.f40211a.equals(lnVar)) {
            return null;
        }
        return nfVar.f40212b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f40210b.f40213a.size();
    }
}
