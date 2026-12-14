package com.google.android.libraries.navigation.internal.yc;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class bt extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ by f39755a;

    public bt(by byVar) {
        this.f39755a = byVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f39755a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Map mapN = this.f39755a.n();
        if (mapN != null) {
            return mapN.entrySet().contains(obj);
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            int iF = this.f39755a.f(entry.getKey());
            if (iF != -1 && com.google.android.libraries.navigation.internal.ya.am.a(this.f39755a.j(iF), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return this.f39755a.k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Map mapN = this.f39755a.n();
        if (mapN != null) {
            return mapN.entrySet().remove(obj);
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        by byVar = this.f39755a;
        if (byVar.u()) {
            return false;
        }
        int iE = byVar.e();
        Object key = entry.getKey();
        Object value = entry.getValue();
        by byVar2 = this.f39755a;
        int iD = cb.d(key, value, iE, byVar2.i(), byVar2.v(), byVar2.w(), byVar2.x());
        if (iD == -1) {
            return false;
        }
        this.f39755a.r(iD, iE);
        by byVar3 = this.f39755a;
        byVar3.f39770f--;
        byVar3.o();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f39755a.size();
    }
}
