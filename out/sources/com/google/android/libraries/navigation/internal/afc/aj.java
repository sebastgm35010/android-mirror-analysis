package com.google.android.libraries.navigation.internal.afc;

import com.mapbox.search.result.SearchAddress;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class aj extends ad implements la {
    protected aj() {
    }

    public void add(int i7, Object obj) {
        throw new UnsupportedOperationException();
    }

    public boolean addAll(int i7, Collection collection) {
        j(i7);
        Iterator it = collection.iterator();
        boolean zHasNext = it.hasNext();
        while (it.hasNext()) {
            add(i7, it.next());
            i7++;
        }
        return zHasNext;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ad, com.google.android.libraries.navigation.internal.afc.kx
    /* JADX INFO: renamed from: b */
    public /* synthetic */ hj spliterator() {
        throw null;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public la subList(int i7, int i8) {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        f(0, size());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public gw listIterator(int i7) {
        throw null;
    }

    public void e(int i7, Object[] objArr, int i8, int i9) {
        throw null;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list = (List) obj;
        int size = size();
        if (size != list.size()) {
            return false;
        }
        gw it = iterator();
        ListIterator listIterator = list.listIterator();
        while (size != 0) {
            if (it.next() != listIterator.next()) {
                return false;
            }
            size--;
        }
        return true;
    }

    public void f(int i7, int i8) {
        throw null;
    }

    public void g(int i7, Object[] objArr, int i8) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.la
    public final gw h() {
        return iterator();
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        gw it = iterator();
        int size = size();
        int iIdentityHashCode = 1;
        while (size != 0) {
            size--;
            iIdentityHashCode = (iIdentityHashCode * 31) + System.identityHashCode(it.next());
        }
        return iIdentityHashCode;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final gw listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        gw it = iterator();
        while (it.hasNext()) {
            if (obj == it.next()) {
                return it.previousIndex();
            }
        }
        return -1;
    }

    protected final void j(int i7) {
        if (i7 < 0) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.j(i7, "Index (", ") is negative"));
        }
        if (i7 <= size()) {
            return;
        }
        throw new IndexOutOfBoundsException("Index (" + i7 + ") is greater than list size (" + size() + ")");
    }

    protected final void k(int i7) {
        if (i7 < 0) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.j(i7, "Index (", ") is negative"));
        }
        if (i7 < size()) {
            return;
        }
        throw new IndexOutOfBoundsException("Index (" + i7 + ") is greater than or equal to list size (" + size() + ")");
    }

    @Override // com.google.android.libraries.navigation.internal.afc.la
    public final /* synthetic */ void l(Object[] objArr) {
        n(objArr);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        gw gwVarListIterator = listIterator(size());
        while (gwVarListIterator.hasPrevious()) {
            if (obj == gwVarListIterator.previous()) {
                return gwVarListIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.la
    public /* synthetic */ boolean m(int i7, la laVar) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.la
    public final /* synthetic */ void n(Object[] objArr) {
        g(0, objArr, objArr.length);
    }

    public Object remove(int i7) {
        throw new UnsupportedOperationException();
    }

    public Object set(int i7, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public /* synthetic */ void sort(Comparator comparator) {
        Object[] array = toArray();
        if (comparator == null) {
            gd.b(array);
        } else {
            gd.c(array, comparator);
        }
        l(array);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ad, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        int size = size();
        if (size == 0) {
            return gd.f19890a;
        }
        Object[] objArr = new Object[size];
        e(0, objArr, 0, size);
        return objArr;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ad, java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        gw it = iterator();
        int size = size();
        sb.append("[");
        boolean z6 = true;
        while (size != 0) {
            if (!z6) {
                sb.append(SearchAddress.SEPARATOR);
            }
            size--;
            E next = it.next();
            if (this == next) {
                sb.append("(this list)");
            } else {
                sb.append(String.valueOf(next));
            }
            z6 = false;
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        add(size(), obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        int size = size();
        if (objArr.length < size) {
            objArr = Arrays.copyOf(objArr, size);
        }
        e(0, objArr, 0, size);
        if (objArr.length > size) {
            objArr[size] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
