package com.google.android.libraries.navigation.internal.yc;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public abstract class er<E> extends eg<E> implements List<E>, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final nk f39867a = new en(lr.f40142a, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f39868d = 0;
    private static final long serialVersionUID = -889275714;

    public static em j(int i7) {
        bo.d(i7, "expectedSize");
        return new em(i7);
    }

    public static er k(Object[] objArr) {
        return l(objArr, objArr.length);
    }

    static er l(Object[] objArr, int i7) {
        return i7 == 0 ? lr.f40142a : new lr(objArr, i7);
    }

    public static er m(Object... objArr) {
        lf.c(objArr);
        return k(objArr);
    }

    public static er n(Iterable iterable) {
        com.google.android.libraries.navigation.internal.ya.ar.q(iterable);
        if (iterable instanceof Collection) {
            return o((Collection) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return lr.f40142a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return q(next);
        }
        em emVar = new em();
        emVar.h(next);
        emVar.k(it);
        return emVar.g();
    }

    public static er o(Collection collection) {
        if (!(collection instanceof eg)) {
            return m(collection.toArray());
        }
        er erVarD = ((eg) collection).d();
        return erVarD.f() ? k(erVarD.toArray()) : erVarD;
    }

    public static er p(Object[] objArr) {
        return objArr.length == 0 ? lr.f40142a : m((Object[]) objArr.clone());
    }

    public static er q(Object obj) {
        return m(obj);
    }

    public static er r(Object obj, Object obj2) {
        return m(obj, obj2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static er s(Object obj, Object obj2, Object obj3) {
        return m(obj, obj2, obj3);
    }

    public static er t(Object obj, Object obj2, Object obj3, Object obj4) {
        return m(obj, obj2, obj3, obj4);
    }

    @SafeVarargs
    public static er u(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object... objArr) {
        com.google.android.libraries.navigation.internal.ya.ar.b(true, "the total number of elements must fit in an int");
        int length = objArr.length;
        Object[] objArr2 = new Object[length + 12];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        objArr2[6] = obj7;
        objArr2[7] = obj8;
        objArr2[8] = obj9;
        objArr2[9] = obj10;
        objArr2[10] = obj11;
        objArr2[11] = obj12;
        System.arraycopy(objArr, 0, objArr2, 12, length);
        return m(objArr2);
    }

    public static er v(Comparator comparator, Iterable iterable) {
        Object[] objArrI = go.i(iterable);
        lf.c(objArrI);
        Arrays.sort(objArrI, comparator);
        return k(objArrI);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public int a(Object[] objArr, int i7) {
        int size = size();
        for (int i8 = 0; i8 < size; i8++) {
            objArr[i7 + i8] = get(i8);
        }
        return i7 + size;
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i7, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i7, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    @Deprecated
    public final er d() {
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    /* JADX INFO: renamed from: e */
    public final nj listIterator() {
        return iterator();
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        return ht.i(this, obj);
    }

    public er h() {
        return size() <= 1 ? this : new eo(this);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i7 = 0; i7 < size; i7++) {
            iHashCode = (iHashCode * 31) + get(i7).hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public er subList(int i7, int i8) {
        com.google.android.libraries.navigation.internal.ya.ar.j(i7, i8, size());
        int i9 = i8 - i7;
        if (i9 == size()) {
            return this;
        }
        return i9 == 0 ? lr.f40142a : new eq(this, i7, i9);
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            if (obj.equals(get(i7))) {
                return i7;
            }
        }
        return -1;
    }

    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    @Deprecated
    public final Object remove(int i7) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final Object set(int i7, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final nk listIterator() {
        return listIterator(0);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public Object writeReplace() {
        return new ep(toArray());
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final nk listIterator(int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.u(i7, size());
        return isEmpty() ? f39867a : new en(this, i7);
    }
}
