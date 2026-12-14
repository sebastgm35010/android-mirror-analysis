package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class js extends mi {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Map f40089d;

    public js(Map map) {
        com.google.android.libraries.navigation.internal.ya.ar.q(map);
        this.f40089d = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f40089d.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f40089d.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f40089d.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new jj(this.f40089d.entrySet().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        this.f40089d.remove(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f40089d.size();
    }
}
