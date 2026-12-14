package com.google.android.libraries.navigation.internal.yc;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class bx extends AbstractCollection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ by f39764a;

    public bx(by byVar) {
        this.f39764a = byVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f39764a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        by byVar = this.f39764a;
        Map mapN = byVar.n();
        return mapN != null ? mapN.values().iterator() : new bs(byVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f39764a.size();
    }
}
