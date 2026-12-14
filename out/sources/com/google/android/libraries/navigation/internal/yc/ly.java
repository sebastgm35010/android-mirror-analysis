package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class ly extends gh {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ly f40166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient er f40167d;

    static {
        int i7 = er.f39868d;
        f40166c = new ly(lr.f40142a, lc.f40119a);
    }

    public ly(er erVar, Comparator comparator) {
        super(comparator);
        this.f40167d = erVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.gh
    public final gh A(Object obj, boolean z6) {
        return J(0, H(obj, z6));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.gh
    public final gh C(Object obj, boolean z6, Object obj2, boolean z7) {
        return E(obj, z6).A(obj2, z7);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.gh
    public final gh E(Object obj, boolean z6) {
        return J(I(obj, z6), size());
    }

    @Override // com.google.android.libraries.navigation.internal.yc.gh, java.util.NavigableSet
    /* JADX INFO: renamed from: G */
    public final nj descendingIterator() {
        return this.f40167d.h().iterator();
    }

    final int H(Object obj, boolean z6) {
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        int iBinarySearch = Collections.binarySearch(this.f40167d, obj, ((gh) this).f39936a);
        if (iBinarySearch >= 0) {
            return z6 ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    final int I(Object obj, boolean z6) {
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        int iBinarySearch = Collections.binarySearch(this.f40167d, obj, ((gh) this).f39936a);
        if (iBinarySearch >= 0) {
            return z6 ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    final ly J(int i7, int i8) {
        if (i7 == 0) {
            if (i8 == size()) {
                return this;
            }
            i7 = 0;
        }
        if (i7 >= i8) {
            return gh.F(((gh) this).f39936a);
        }
        er erVar = this.f40167d;
        return new ly(erVar.subList(i7, i8), ((gh) this).f39936a);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final int a(Object[] objArr, int i7) {
        return this.f40167d.a(objArr, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final int b() {
        return this.f40167d.b();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final int c() {
        return this.f40167d.c();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.gh, java.util.NavigableSet
    public final Object ceiling(Object obj) {
        int I = I(obj, true);
        if (I == size()) {
            return null;
        }
        return this.f40167d.get(I);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.f40167d, obj, ((gh) this).f39936a) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof kq) {
            collection = ((kq) collection).l();
        }
        if (!mo.a(((gh) this).f39936a, collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        nj njVarListIterator = listIterator();
        Iterator it = collection.iterator();
        if (!njVarListIterator.hasNext()) {
            return false;
        }
        Object next = it.next();
        Object next2 = njVarListIterator.next();
        while (true) {
            try {
                int iH = h(next2, next);
                if (iH < 0) {
                    if (!njVarListIterator.hasNext()) {
                        return false;
                    }
                    next2 = njVarListIterator.next();
                } else {
                    if (iH != 0) {
                        return false;
                    }
                    if (!it.hasNext()) {
                        return true;
                    }
                    next = it.next();
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg
    public final er d() {
        return this.f40167d;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.gh, com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: e */
    public final nj listIterator() {
        return this.f40167d.iterator();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        if (!mo.a(((gh) this).f39936a, set)) {
            return containsAll(set);
        }
        Iterator it = set.iterator();
        try {
            nj njVarListIterator = listIterator();
            while (njVarListIterator.hasNext()) {
                Object next = njVarListIterator.next();
                Object next2 = it.next();
                if (next2 == null || h(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final boolean f() {
        return this.f40167d.f();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.gh, java.util.SortedSet
    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f40167d.get(0);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.gh, java.util.NavigableSet
    public final Object floor(Object obj) {
        int iH = H(obj, true) - 1;
        if (iH == -1) {
            return null;
        }
        return this.f40167d.get(iH);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final Object[] g() {
        return this.f40167d.g();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.gh, java.util.NavigableSet
    public final Object higher(Object obj) {
        int I = I(obj, false);
        if (I == size()) {
            return null;
        }
        return this.f40167d.get(I);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.gh, java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f40167d.get(size() - 1);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.gh, java.util.NavigableSet
    public final Object lower(Object obj) {
        int iH = H(obj, false) - 1;
        if (iH == -1) {
            return null;
        }
        return this.f40167d.get(iH);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f40167d.size();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.gh, com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.gh
    public final gh x() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(((gh) this).f39936a);
        return isEmpty() ? gh.F(comparatorReverseOrder) : new ly(this.f40167d.h(), comparatorReverseOrder);
    }
}
