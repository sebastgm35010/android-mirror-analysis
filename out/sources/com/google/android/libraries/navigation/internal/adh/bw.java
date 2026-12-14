package com.google.android.libraries.navigation.internal.adh;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class bw implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ by f15136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Iterator f15137b;

    public bw(by byVar, Iterator it) {
        this.f15136a = byVar;
        this.f15137b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15137b.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return new bv(this.f15136a, (Map.Entry) this.f15137b.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f15137b.remove();
    }
}
