package com.google.android.libraries.navigation.internal.afc;

import com.mapbox.search.result.SearchAddress;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class t extends m implements gu {
    protected t() {
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public gu subList(int i7, int i8) {
        throw null;
    }

    public void add(int i7, Object obj) {
        throw new UnsupportedOperationException();
    }

    public boolean addAll(int i7, Collection collection) {
        k(i7);
        Iterator it = collection.iterator();
        boolean zHasNext = it.hasNext();
        while (it.hasNext()) {
            add(i7, it.next());
            i7++;
        }
        return zHasNext;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public /* synthetic */ hj spliterator() {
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
            if (!Objects.equals(it.next(), listIterator.next())) {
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

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public int compareTo(List list) {
        int iCompareTo;
        if (list == this) {
            return 0;
        }
        if (!(list instanceof gu)) {
            gw it = iterator();
            ListIterator listIterator = list.listIterator();
            while (it.hasNext() && listIterator.hasNext()) {
                iCompareTo = ((Comparable) it.next()).compareTo(listIterator.next());
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            if (!listIterator.hasNext()) {
                if (!it.hasNext()) {
                    return 0;
                }
                return 1;
            }
            return -1;
        }
        gw it2 = iterator();
        gw it3 = ((gu) list).iterator();
        while (it2.hasNext() && it3.hasNext()) {
            iCompareTo = ((Comparable) it2.next()).compareTo(it3.next());
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        if (!it3.hasNext()) {
            if (!it2.hasNext()) {
                return 0;
            }
            return 1;
        }
        return -1;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        gw it = iterator();
        int iHashCode = 1;
        for (int size = size(); size != 0; size--) {
            E next = it.next();
            iHashCode = (iHashCode * 31) + (next == 0 ? 0 : next.hashCode());
        }
        return iHashCode;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gu
    public final gw i() {
        return iterator();
    }

    public int indexOf(Object obj) {
        gw it = iterator();
        while (it.hasNext()) {
            if (Objects.equals(obj, it.next())) {
                return it.previousIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final gw listIterator() {
        return listIterator(0);
    }

    protected final void k(int i7) {
        if (i7 < 0) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.j(i7, "Index (", ") is negative"));
        }
        if (i7 <= size()) {
            return;
        }
        throw new IndexOutOfBoundsException("Index (" + i7 + ") is greater than list size (" + size() + ")");
    }

    protected final void l(int i7) {
        if (i7 < 0) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.j(i7, "Index (", ") is negative"));
        }
        if (i7 < size()) {
            return;
        }
        throw new IndexOutOfBoundsException("Index (" + i7 + ") is greater than or equal to list size (" + size() + ")");
    }

    public int lastIndexOf(Object obj) {
        gw gwVarListIterator = listIterator(size());
        while (gwVarListIterator.hasPrevious()) {
            if (Objects.equals(obj, gwVarListIterator.previous())) {
                return gwVarListIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gu
    public final /* synthetic */ void m(Object[] objArr) {
        o(objArr);
    }

    public /* synthetic */ boolean n(int i7, gu guVar) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gu
    public final /* synthetic */ void o(Object[] objArr) {
        g(0, objArr, objArr.length);
    }

    public Object remove(int i7) {
        throw new UnsupportedOperationException();
    }

    public Object set(int i7, Object obj) {
        throw new UnsupportedOperationException();
    }

    public /* synthetic */ void sort(Comparator comparator) {
        Object[] array = toArray();
        if (comparator == null) {
            gd.b(array);
        } else {
            gd.c(array, comparator);
        }
        m(array);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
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

    @Override // com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection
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
