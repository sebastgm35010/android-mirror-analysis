package com.google.android.libraries.navigation.internal.afd;

import com.mapbox.search.result.SearchAddress;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h extends a implements am {
    protected h() {
    }

    @Override // com.google.android.libraries.navigation.internal.afd.am
    public final /* synthetic */ Short A(int i7, Short sh) {
        return Short.valueOf(n(i7, sh.shortValue()));
    }

    @Override // com.google.android.libraries.navigation.internal.afd.am
    public final /* synthetic */ void B(int i7, Short sh) {
        o(i7, sh.shortValue());
    }

    protected final void C(int i7) {
        if (i7 < 0) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.j(i7, "Index (", ") is negative"));
        }
        if (i7 <= size()) {
            return;
        }
        throw new IndexOutOfBoundsException("Index (" + i7 + ") is greater than list size (" + size() + ")");
    }

    protected final void D(int i7) {
        if (i7 < 0) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.j(i7, "Index (", ") is negative"));
        }
        if (i7 < size()) {
            return;
        }
        throw new IndexOutOfBoundsException("Index (" + i7 + ") is greater than or equal to list size (" + size() + ")");
    }

    @Override // com.google.android.libraries.navigation.internal.afd.am
    public final /* synthetic */ void E(short[] sArr) {
        G(sArr);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.am
    public /* synthetic */ void F(x xVar) {
        if (xVar == null) {
            H();
            return;
        }
        short[] sArrH = h();
        p.f(sArrH, sArrH.length, xVar);
        E(sArrH);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.am
    public final /* synthetic */ void G(short[] sArr) {
        s(0, sArr, sArr.length);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.am
    public /* synthetic */ void H() {
        short[] sArrH = h();
        p.g(sArrH, sArrH.length);
        E(sArrH);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i7, Object obj) {
        B(i7, (Short) obj);
    }

    public boolean addAll(int i7, Collection collection) {
        if (collection instanceof u) {
            return r(i7, (u) collection);
        }
        C(i7);
        Iterator it = collection.iterator();
        boolean zHasNext = it.hasNext();
        while (it.hasNext()) {
            o(i7, ((Short) it.next()).shortValue());
            i7++;
        }
        return zHasNext;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.a, com.google.android.libraries.navigation.internal.afd.u
    public /* synthetic */ ay b() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.a
    public final boolean c(u uVar) {
        return r(size(), uVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        q(0, size());
    }

    @Override // com.google.android.libraries.navigation.internal.afd.a, com.google.android.libraries.navigation.internal.afd.u
    public final boolean d(short s6) {
        return u(s6) >= 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.a, com.google.android.libraries.navigation.internal.afd.u
    public boolean e(short s6) {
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
        if (list instanceof am) {
            ao it = iterator();
            ao it2 = ((am) list).iterator();
            while (true) {
                int i7 = size - 1;
                if (size == 0) {
                    return true;
                }
                if (it.d() != it2.d()) {
                    return false;
                }
                size = i7;
            }
        } else {
            ao it3 = iterator();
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

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i7) {
        return y(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.a, com.google.android.libraries.navigation.internal.afd.u
    public final short[] h() {
        int size = size();
        if (size == 0) {
            return p.f20155a;
        }
        short[] sArr = new short[size];
        p(0, sArr, 0, size);
        return sArr;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        ao it = iterator();
        int size = size();
        int iD = 1;
        while (size != 0) {
            size--;
            iD = (iD * 31) + it.d();
        }
        return iD;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.a, com.google.android.libraries.navigation.internal.afd.u
    public void i(short s6) {
        throw null;
    }

    @Override // java.util.List
    public final /* synthetic */ int indexOf(Object obj) {
        return u(((Short) obj).shortValue());
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public am subList(int i7, int i8) {
        throw null;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public ao listIterator(int i7) {
        throw null;
    }

    @Override // java.util.List
    public final /* synthetic */ int lastIndexOf(Object obj) {
        return v(((Short) obj).shortValue());
    }

    public short m(int i7) {
        throw null;
    }

    public short n(int i7, short s6) {
        throw null;
    }

    public void o(int i7, short s6) {
        throw null;
    }

    public void p(int i7, short[] sArr, int i8, int i9) {
        throw null;
    }

    public void q(int i7, int i8) {
        throw null;
    }

    public boolean r(int i7, u uVar) {
        throw null;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i7) {
        return z(i7);
    }

    public void s(int i7, short[] sArr, int i8) {
        throw null;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i7, Object obj) {
        return A(i7, (Short) obj);
    }

    @Override // java.util.List
    public final /* synthetic */ void sort(Comparator comparator) {
        F((comparator == null || (comparator instanceof x)) ? (x) comparator : new y(comparator));
    }

    @Override // com.google.android.libraries.navigation.internal.afd.a, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return b();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public int compareTo(List list) {
        int iCompareTo;
        if (list == this) {
            return 0;
        }
        if (list instanceof am) {
            ao it = iterator();
            ao it2 = ((am) list).iterator();
            while (it.hasNext() && it2.hasNext()) {
                iCompareTo = Short.compare(it.d(), it2.d());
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
        ao it3 = iterator();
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

    @Override // com.google.android.libraries.navigation.internal.afd.a, java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        ao it = iterator();
        int size = size();
        sb.append("[");
        boolean z6 = true;
        while (size != 0) {
            if (!z6) {
                sb.append(SearchAddress.SEPARATOR);
            }
            sb.append(String.valueOf((int) it.d()));
            size--;
            z6 = false;
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // com.google.android.libraries.navigation.internal.afd.am
    public int u(short s6) {
        ao it = iterator();
        while (it.hasNext()) {
            if (s6 == it.d()) {
                return it.previousIndex();
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.am
    public int v(short s6) {
        ao aoVarListIterator = listIterator(size());
        while (aoVarListIterator.hasPrevious()) {
            if (s6 == aoVarListIterator.e()) {
                return aoVarListIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.am
    public final ao w() {
        return iterator();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final ao listIterator() {
        return listIterator(0);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.am
    public final /* synthetic */ Short y(int i7) {
        return Short.valueOf(l(i7));
    }

    @Override // com.google.android.libraries.navigation.internal.afd.am
    public final /* synthetic */ Short z(int i7) {
        return Short.valueOf(m(i7));
    }

    @Override // com.google.android.libraries.navigation.internal.afd.a, java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
