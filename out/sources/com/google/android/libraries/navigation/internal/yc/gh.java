package com.google.android.libraries.navigation.internal.yc;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
public abstract class gh extends fu implements NavigableSet, mn {
    private static final long serialVersionUID = 912559;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final transient Comparator f39936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient gh f39937b;

    public gh(Comparator comparator) {
        this.f39936a = comparator;
    }

    static ly F(Comparator comparator) {
        if (lc.f40119a.equals(comparator)) {
            return ly.f40166c;
        }
        int i7 = er.f39868d;
        return new ly(lr.f40142a, comparator);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    static gh v(Comparator comparator, int i7, Object... objArr) {
        if (i7 == 0) {
            return F(comparator);
        }
        lf.d(objArr, i7);
        Arrays.sort(objArr, 0, i7, comparator);
        int i8 = 1;
        for (int i9 = 1; i9 < i7; i9++) {
            Object obj = objArr[i9];
            if (comparator.compare(obj, objArr[i8 - 1]) != 0) {
                objArr[i8] = obj;
                i8++;
            }
        }
        Arrays.fill(objArr, i8, i7, (Object) null);
        if (i8 < (objArr.length >> 1)) {
            objArr = Arrays.copyOf(objArr, i8);
        }
        return new ly(er.l(objArr, i8), comparator);
    }

    public static gh w(Collection collection) {
        lc lcVar = lc.f40119a;
        mo.a(lcVar, collection);
        Object[] objArrI = go.i(collection);
        return v(lcVar, objArrI.length, objArrI);
    }

    public abstract gh A(Object obj, boolean z6);

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final gh subSet(Object obj, boolean z6, Object obj2, boolean z7) {
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        com.google.android.libraries.navigation.internal.ya.ar.q(obj2);
        com.google.android.libraries.navigation.internal.ya.ar.a(this.f39936a.compare(obj, obj2) <= 0);
        return C(obj, z6, obj2, z7);
    }

    public abstract gh C(Object obj, boolean z6, Object obj2, boolean z7);

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final gh tailSet(Object obj, boolean z6) {
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        return E(obj, z6);
    }

    public abstract gh E(Object obj, boolean z6);

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public abstract nj descendingIterator();

    @Override // java.util.NavigableSet
    public Object ceiling(Object obj) {
        return go.c(tailSet(obj, true), null);
    }

    @Override // java.util.SortedSet, com.google.android.libraries.navigation.internal.yc.mn
    public final Comparator comparator() {
        return this.f39936a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: e */
    public abstract nj listIterator();

    @Override // java.util.SortedSet
    public Object first() {
        return listIterator().next();
    }

    @Override // java.util.NavigableSet
    public Object floor(Object obj) {
        return gx.b(headSet(obj, true).descendingIterator(), null);
    }

    final int h(Object obj, Object obj2) {
        return this.f39936a.compare(obj, obj2);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* bridge */ /* synthetic */ SortedSet headSet(Object obj) {
        return headSet(obj, false);
    }

    @Override // java.util.NavigableSet
    public Object higher(Object obj) {
        return go.c(tailSet(obj, false), null);
    }

    @Override // java.util.SortedSet
    public Object last() {
        return descendingIterator().next();
    }

    @Override // java.util.NavigableSet
    public Object lower(Object obj) {
        return gx.b(headSet(obj, false).descendingIterator(), null);
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* bridge */ /* synthetic */ SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* bridge */ /* synthetic */ SortedSet tailSet(Object obj) {
        return tailSet(obj, true);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg
    public Object writeReplace() {
        return new gg(this.f39936a, toArray());
    }

    public abstract gh x();

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final gh descendingSet() {
        gh ghVar = this.f39937b;
        if (ghVar != null) {
            return ghVar;
        }
        gh ghVarX = x();
        this.f39937b = ghVarX;
        ghVarX.f39937b = this;
        return ghVarX;
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final gh headSet(Object obj, boolean z6) {
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        return A(obj, z6);
    }
}
