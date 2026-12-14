package com.google.android.libraries.navigation.internal.yc;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
class y extends AbstractCollection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f40236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Collection f40237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final y f40238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Collection f40239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ ae f40240e;

    public y(ae aeVar, Object obj, Collection collection, y yVar) {
        this.f40240e = aeVar;
        this.f40236a = obj;
        this.f40237b = collection;
        this.f40238c = yVar;
        this.f40239d = yVar == null ? null : yVar.f40237b;
    }

    final void a() {
        y yVar = this.f40238c;
        if (yVar != null) {
            yVar.a();
            return;
        }
        ae aeVar = this.f40240e;
        aeVar.f39722a.put(this.f40236a, this.f40237b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        b();
        boolean zIsEmpty = this.f40237b.isEmpty();
        boolean zAdd = this.f40237b.add(obj);
        if (zAdd) {
            this.f40240e.f39723b++;
            if (zIsEmpty) {
                a();
                return true;
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.f40237b.addAll(collection);
        if (!zAddAll) {
            return zAddAll;
        }
        int size2 = this.f40237b.size();
        this.f40240e.f39723b += size2 - size;
        if (size != 0) {
            return zAddAll;
        }
        a();
        return true;
    }

    final void b() {
        y yVar = this.f40238c;
        if (yVar != null) {
            yVar.b();
            y yVar2 = this.f40238c;
            if (yVar2.f40237b != this.f40239d) {
                throw new ConcurrentModificationException();
            }
            return;
        }
        if (this.f40237b.isEmpty()) {
            ae aeVar = this.f40240e;
            Collection collection = (Collection) aeVar.f39722a.get(this.f40236a);
            if (collection != null) {
                this.f40237b = collection;
            }
        }
    }

    final void c() {
        y yVar = this.f40238c;
        if (yVar != null) {
            yVar.c();
        } else if (this.f40237b.isEmpty()) {
            ae aeVar = this.f40240e;
            aeVar.f39722a.remove(this.f40236a);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f40237b.clear();
        this.f40240e.f39723b -= size;
        c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        b();
        return this.f40237b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        b();
        return this.f40237b.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        b();
        return this.f40237b.equals(obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        b();
        return this.f40237b.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        b();
        return new x(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        b();
        boolean zRemove = this.f40237b.remove(obj);
        if (zRemove) {
            this.f40240e.f39723b--;
            c();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.f40237b.removeAll(collection);
        if (zRemoveAll) {
            int size2 = this.f40237b.size();
            this.f40240e.f39723b += size2 - size;
            c();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        com.google.android.libraries.navigation.internal.ya.ar.q(collection);
        int size = size();
        boolean zRetainAll = this.f40237b.retainAll(collection);
        if (zRetainAll) {
            int size2 = this.f40237b.size();
            this.f40240e.f39723b += size2 - size;
            c();
        }
        return zRetainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        b();
        return this.f40237b.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        b();
        return this.f40237b.toString();
    }
}
