package com.google.android.libraries.navigation.internal.afa;

import com.mapbox.search.result.SearchAddress;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class o extends h implements er {
    protected o() {
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final et listIterator() {
        return listIterator(0);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.er
    public final /* synthetic */ Integer B(int i7) {
        return eq.a(this, i7);
    }

    public /* synthetic */ Integer C(int i7) {
        return Integer.valueOf(o(i7));
    }

    public /* synthetic */ Integer D(int i7, Integer num) {
        return Integer.valueOf(p(i7, num.intValue()));
    }

    public /* synthetic */ void E(int i7, Integer num) {
        r(i7, num.intValue());
    }

    protected final void F(int i7) {
        if (i7 < 0) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.j(i7, "Index (", ") is negative"));
        }
        if (i7 <= size()) {
            return;
        }
        throw new IndexOutOfBoundsException("Index (" + i7 + ") is greater than list size (" + size() + ")");
    }

    protected final void G(int i7) {
        if (i7 < 0) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.j(i7, "Index (", ") is negative"));
        }
        if (i7 < size()) {
            return;
        }
        throw new IndexOutOfBoundsException("Index (" + i7 + ") is greater than or equal to list size (" + size() + ")");
    }

    @Override // com.google.android.libraries.navigation.internal.afa.er
    public final /* synthetic */ void H(int[] iArr) {
        J(iArr);
    }

    public /* synthetic */ void I(dt dtVar) {
        if (dtVar == null) {
            K();
            return;
        }
        int[] iArrL = l();
        di.f(iArrL, iArrL.length, dtVar);
        H(iArrL);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.er
    public final /* synthetic */ void J(int[] iArr) {
        v(0, iArr, iArr.length);
    }

    public /* synthetic */ void K() {
        int[] iArrL = l();
        di.g(iArrL, iArrL.length);
        H(iArrL);
    }

    public /* bridge */ /* synthetic */ void add(int i7, Object obj) {
        E(i7, (Integer) obj);
    }

    public boolean addAll(int i7, Collection collection) {
        if (collection instanceof Cdo) {
            return u(i7, (Cdo) collection);
        }
        F(i7);
        Iterator it = collection.iterator();
        boolean zHasNext = it.hasNext();
        while (it.hasNext()) {
            r(i7, ((Integer) it.next()).intValue());
            i7++;
        }
        return zHasNext;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    /* JADX INFO: renamed from: b */
    public /* synthetic */ fg spliterator() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo, com.google.android.libraries.navigation.internal.afa.er
    public boolean c(int i7) {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        t(0, size());
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    public boolean e(Cdo cdo) {
        return u(size(), cdo);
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
        if (list instanceof er) {
            et it = iterator();
            et it2 = ((er) list).iterator();
            while (true) {
                int i7 = size - 1;
                if (size == 0) {
                    return true;
                }
                if (it.nextInt() != it2.nextInt()) {
                    return false;
                }
                size = i7;
            }
        } else {
            et it3 = iterator();
            ListIterator listIterator = list.listIterator();
            while (true) {
                int i8 = size - 1;
                if (size == 0) {
                    return true;
                }
                if (!Objects.equals(it3.next(), listIterator.next())) {
                    return false;
                }
                size = i8;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    public final boolean f(int i7) {
        return x(i7) >= 0;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i7) {
        return B(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    public boolean h(int i7) {
        throw null;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        et it = iterator();
        int size = size();
        int iNextInt = 1;
        while (size != 0) {
            size--;
            iNextInt = (iNextInt * 31) + it.nextInt();
        }
        return iNextInt;
    }

    @Override // java.util.List
    public final /* synthetic */ int indexOf(Object obj) {
        return x(((Integer) obj).intValue());
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    public int[] l() {
        int size = size();
        if (size == 0) {
            return di.f19189a;
        }
        int[] iArr = new int[size];
        s(0, iArr, 0, size);
        return iArr;
    }

    @Override // java.util.List
    public final /* synthetic */ int lastIndexOf(Object obj) {
        return y(((Integer) obj).intValue());
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public er subList(int i7, int i8) {
        throw null;
    }

    public int o(int i7) {
        throw null;
    }

    public int p(int i7, int i8) {
        throw null;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public et listIterator(int i7) {
        throw null;
    }

    public void r(int i7, int i8) {
        throw null;
    }

    public /* bridge */ /* synthetic */ Object remove(int i7) {
        return C(i7);
    }

    public void s(int i7, int[] iArr, int i8, int i9) {
        throw null;
    }

    public /* bridge */ /* synthetic */ Object set(int i7, Object obj) {
        return D(i7, (Integer) obj);
    }

    public /* synthetic */ void sort(Comparator comparator) {
        I((comparator == null || (comparator instanceof dt)) ? (dt) comparator : new du(comparator));
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }

    public void t(int i7, int i8) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        et it = iterator();
        int size = size();
        sb.append("[");
        boolean z6 = true;
        while (size != 0) {
            if (!z6) {
                sb.append(SearchAddress.SEPARATOR);
            }
            sb.append(String.valueOf(it.nextInt()));
            size--;
            z6 = false;
        }
        sb.append("]");
        return sb.toString();
    }

    public boolean u(int i7, Cdo cdo) {
        throw null;
    }

    public void v(int i7, int[] iArr, int i8) {
        throw null;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public int compareTo(List list) {
        int iCompareTo;
        if (list == this) {
            return 0;
        }
        if (list instanceof er) {
            et it = iterator();
            et it2 = ((er) list).iterator();
            while (it.hasNext() && it2.hasNext()) {
                iCompareTo = Integer.compare(it.nextInt(), it2.nextInt());
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            if (!it2.hasNext()) {
                if (!it.hasNext()) {
                    return 0;
                }
                return 1;
            }
            return -1;
        }
        et it3 = iterator();
        ListIterator listIterator = list.listIterator();
        while (it3.hasNext() && listIterator.hasNext()) {
            iCompareTo = ((Comparable) it3.next()).compareTo(listIterator.next());
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        if (!listIterator.hasNext()) {
            if (!it3.hasNext()) {
                return 0;
            }
            return 1;
        }
        return -1;
    }

    public int x(int i7) {
        et it = iterator();
        while (it.hasNext()) {
            if (i7 == it.nextInt()) {
                return it.previousIndex();
            }
        }
        return -1;
    }

    public int y(int i7) {
        et etVarListIterator = listIterator(size());
        while (etVarListIterator.hasPrevious()) {
            if (i7 == etVarListIterator.a()) {
                return etVarListIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.er
    public final et z() {
        return iterator();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
