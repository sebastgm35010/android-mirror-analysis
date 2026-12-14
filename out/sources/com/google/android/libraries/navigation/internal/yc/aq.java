package com.google.android.libraries.navigation.internal.yc;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
abstract class aq<E> extends AbstractCollection<E> implements kq<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Set f39740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient Set f39741b;

    public int a(Object obj, int i7) {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.android.libraries.navigation.internal.yc.kq
    public boolean add(Object obj) {
        a(obj, 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        com.google.android.libraries.navigation.internal.ya.ar.q(collection);
        if (!(collection instanceof kq)) {
            if (collection.isEmpty()) {
                return false;
            }
            return gx.f(this, collection.iterator());
        }
        kq kqVar = (kq) collection;
        if (kqVar instanceof ai) {
            ai aiVar = (ai) kqVar;
            if (aiVar.isEmpty()) {
                return false;
            }
            for (int iA = aiVar.f39730a.a(); iA >= 0; iA = aiVar.f39730a.f(iA)) {
                a(aiVar.f39730a.k(iA), aiVar.f39730a.c(iA));
            }
        } else {
            if (kqVar.isEmpty()) {
                return false;
            }
            for (kp kpVar : kqVar.m()) {
                a(kpVar.b(), kpVar.a());
            }
        }
        return true;
    }

    public abstract int c();

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.android.libraries.navigation.internal.yc.kq
    public final boolean contains(Object obj) {
        return b(obj) > 0;
    }

    public int d(Object obj, int i7) {
        throw null;
    }

    public abstract Iterator e();

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kq) {
            kq kqVar = (kq) obj;
            if (size() == kqVar.size() && m().size() == kqVar.m().size()) {
                for (kp kpVar : kqVar.m()) {
                    if (b(kpVar.b()) != kpVar.a()) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public abstract Iterator f();

    public void h(Object obj) {
        throw null;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return m().hashCode();
    }

    public boolean i(Object obj, int i7) {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return m().isEmpty();
    }

    public Set j() {
        return new ao(this);
    }

    public Set k() {
        return new ap(this);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.kq
    public final Set l() {
        Set set = this.f39740a;
        if (set != null) {
            return set;
        }
        Set setJ = j();
        this.f39740a = setJ;
        return setJ;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.kq
    public final Set m() {
        Set set = this.f39741b;
        if (set != null) {
            return set;
        }
        Set setK = k();
        this.f39741b = setK;
        return setK;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.android.libraries.navigation.internal.yc.kq
    public boolean remove(Object obj) {
        return d(obj, 1) > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection instanceof kq) {
            collection = ((kq) collection).l();
        }
        return l().removeAll(collection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        com.google.android.libraries.navigation.internal.ya.ar.q(collection);
        if (collection instanceof kq) {
            collection = ((kq) collection).l();
        }
        return l().retainAll(collection);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return m().toString();
    }
}
