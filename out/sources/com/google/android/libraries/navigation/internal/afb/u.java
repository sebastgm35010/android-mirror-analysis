package com.google.android.libraries.navigation.internal.afb;

import com.mapbox.search.result.SearchAddress;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class u extends n implements gy {
    protected u() {
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gy
    public final /* synthetic */ Long A(int i7) {
        return Long.valueOf(m(i7));
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gy
    public final /* synthetic */ Long B(int i7) {
        return Long.valueOf(n(i7));
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gy
    public final /* synthetic */ Long C(int i7, Long l6) {
        return Long.valueOf(o(i7, l6.longValue()));
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gy
    public final /* synthetic */ void D(int i7, Long l6) {
        q(i7, l6.longValue());
    }

    protected final void E(int i7) {
        if (i7 < 0) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.j(i7, "Index (", ") is negative"));
        }
        if (i7 <= size()) {
            return;
        }
        throw new IndexOutOfBoundsException("Index (" + i7 + ") is greater than list size (" + size() + ")");
    }

    protected final void F(int i7) {
        if (i7 < 0) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.j(i7, "Index (", ") is negative"));
        }
        if (i7 < size()) {
            return;
        }
        throw new IndexOutOfBoundsException("Index (" + i7 + ") is greater than or equal to list size (" + size() + ")");
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gy
    public final /* synthetic */ void G(long[] jArr) {
        I(jArr);
    }

    public /* synthetic */ void H(gk gkVar) {
        if (gkVar == null) {
            J();
            return;
        }
        long[] jArrK = k();
        fz.f(jArrK, jArrK.length, gkVar);
        G(jArrK);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gy
    public final /* synthetic */ void I(long[] jArr) {
        u(0, jArr, jArr.length);
    }

    public /* synthetic */ void J() {
        long[] jArrK = k();
        fz.g(jArrK, jArrK.length);
        G(jArrK);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i7, Object obj) {
        D(i7, (Long) obj);
    }

    public boolean addAll(int i7, Collection collection) {
        if (collection instanceof gf) {
            return t(i7, (gf) collection);
        }
        E(i7);
        Iterator it = collection.iterator();
        boolean zHasNext = it.hasNext();
        while (it.hasNext()) {
            q(i7, ((Long) it.next()).longValue());
            i7++;
        }
        return zHasNext;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf, com.google.android.libraries.navigation.internal.afb.he
    /* JADX INFO: renamed from: b */
    public /* synthetic */ hl spliterator() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf
    public boolean c(long j7) {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        s(0, size());
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf
    public final boolean d(gf gfVar) {
        return t(size(), gfVar);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf
    public final boolean e(long j7) {
        return w(j7) >= 0;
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
        if (list instanceof gy) {
            ha it = iterator();
            ha it2 = ((gy) list).iterator();
            while (true) {
                int i7 = size - 1;
                if (size == 0) {
                    return true;
                }
                if (it.nextLong() != it2.nextLong()) {
                    return false;
                }
                size = i7;
            }
        } else {
            ha it3 = iterator();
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

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf
    public boolean g(long j7) {
        throw null;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i7) {
        return A(i7);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        ha it = iterator();
        int iC = 1;
        for (int size = size(); size != 0; size--) {
            iC = (iC * 31) + com.google.android.libraries.navigation.internal.aew.e.c(it.nextLong());
        }
        return iC;
    }

    @Override // java.util.List
    public final /* synthetic */ int indexOf(Object obj) {
        return w(((Long) obj).longValue());
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf
    public final long[] k() {
        int size = size();
        if (size == 0) {
            return fz.f19550a;
        }
        long[] jArr = new long[size];
        r(0, jArr, 0, size);
        return jArr;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public gy subList(int i7, int i8) {
        throw null;
    }

    @Override // java.util.List
    public final /* synthetic */ int lastIndexOf(Object obj) {
        return x(((Long) obj).longValue());
    }

    public long n(int i7) {
        throw null;
    }

    public long o(int i7, long j7) {
        throw null;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public ha listIterator(int i7) {
        throw null;
    }

    public void q(int i7, long j7) {
        throw null;
    }

    public void r(int i7, long[] jArr, int i8, int i9) {
        throw null;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i7) {
        return B(i7);
    }

    public void s(int i7, int i8) {
        throw null;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i7, Object obj) {
        return C(i7, (Long) obj);
    }

    @Override // java.util.List
    public final /* synthetic */ void sort(Comparator comparator) {
        H((comparator == null || (comparator instanceof gk)) ? (gk) comparator : new gl(comparator));
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }

    public boolean t(int i7, gf gfVar) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        ha it = iterator();
        int size = size();
        sb.append("[");
        boolean z6 = true;
        while (size != 0) {
            if (!z6) {
                sb.append(SearchAddress.SEPARATOR);
            }
            sb.append(String.valueOf(it.nextLong()));
            size--;
            z6 = false;
        }
        sb.append("]");
        return sb.toString();
    }

    public void u(int i7, long[] jArr, int i8) {
        throw null;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public int compareTo(List list) {
        int iCompareTo;
        if (list == this) {
            return 0;
        }
        if (list instanceof gy) {
            ha it = iterator();
            ha it2 = ((gy) list).iterator();
            while (it.hasNext() && it2.hasNext()) {
                iCompareTo = Long.compare(it.nextLong(), it2.nextLong());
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
        ha it3 = iterator();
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

    public int w(long j7) {
        ha it = iterator();
        while (it.hasNext()) {
            if (j7 == it.nextLong()) {
                return it.previousIndex();
            }
        }
        return -1;
    }

    public int x(long j7) {
        ha haVarListIterator = listIterator(size());
        while (haVarListIterator.hasPrevious()) {
            if (j7 == haVarListIterator.a()) {
                return haVarListIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gy
    public final ha y() {
        return iterator();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final ha listIterator() {
        return listIterator(0);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
