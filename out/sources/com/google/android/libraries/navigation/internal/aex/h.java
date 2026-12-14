package com.google.android.libraries.navigation.internal.aex;

import com.mapbox.search.result.SearchAddress;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h extends a implements an {
    protected h() {
    }

    @Override // com.google.android.libraries.navigation.internal.aex.an
    public final /* synthetic */ Byte A(int i7) {
        return Byte.valueOf(m(i7));
    }

    @Override // com.google.android.libraries.navigation.internal.aex.an
    public final /* synthetic */ Byte B(int i7, Byte b7) {
        return Byte.valueOf(n(i7, b7.byteValue()));
    }

    @Override // com.google.android.libraries.navigation.internal.aex.an
    public final /* synthetic */ void C(int i7, Byte b7) {
        p(i7, b7.byteValue());
    }

    protected final void D(int i7) {
        if (i7 < 0) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.j(i7, "Index (", ") is negative"));
        }
        if (i7 <= size()) {
            return;
        }
        throw new IndexOutOfBoundsException("Index (" + i7 + ") is greater than list size (" + size() + ")");
    }

    protected final void E(int i7) {
        if (i7 < 0) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.j(i7, "Index (", ") is negative"));
        }
        if (i7 < size()) {
            return;
        }
        throw new IndexOutOfBoundsException("Index (" + i7 + ") is greater than or equal to list size (" + size() + ")");
    }

    @Override // com.google.android.libraries.navigation.internal.aex.an
    public final /* synthetic */ void F(byte[] bArr) {
        H(bArr);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.an
    public /* synthetic */ void G(y yVar) {
        if (yVar == null) {
            I();
            return;
        }
        byte[] bArrJ = j();
        q.c(bArrJ, bArrJ.length, yVar);
        F(bArrJ);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.an
    public final /* synthetic */ void H(byte[] bArr) {
        t(0, bArr, bArr.length);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.an
    public /* synthetic */ void I() {
        byte[] bArrJ = j();
        q.d(bArrJ, bArrJ.length);
        F(bArrJ);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i7, Object obj) {
        C(i7, (Byte) obj);
    }

    public boolean addAll(int i7, Collection collection) {
        if (collection instanceof v) {
            return s(i7, (v) collection);
        }
        D(i7);
        Iterator it = collection.iterator();
        boolean zHasNext = it.hasNext();
        while (it.hasNext()) {
            p(i7, ((Byte) it.next()).byteValue());
            i7++;
        }
        return zHasNext;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.a, com.google.android.libraries.navigation.internal.aex.v
    public /* synthetic */ bd b() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.a, com.google.android.libraries.navigation.internal.aex.v
    public boolean c(byte b7) {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        r(0, size());
    }

    @Override // com.google.android.libraries.navigation.internal.aex.a
    public final boolean d(v vVar) {
        return s(size(), vVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.a, com.google.android.libraries.navigation.internal.aex.v
    public final boolean e(byte b7) {
        return v(b7) >= 0;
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
        if (list instanceof an) {
            ap it = iterator();
            ap it2 = ((an) list).iterator();
            while (true) {
                int i7 = size - 1;
                if (size == 0) {
                    return true;
                }
                if (it.c() != it2.c()) {
                    return false;
                }
                size = i7;
            }
        } else {
            ap it3 = iterator();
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

    @Override // com.google.android.libraries.navigation.internal.aex.a, com.google.android.libraries.navigation.internal.aex.v
    public boolean g(byte b7) {
        throw null;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i7) {
        return z(i7);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        ap it = iterator();
        int size = size();
        int iC = 1;
        while (size != 0) {
            size--;
            iC = (iC * 31) + it.c();
        }
        return iC;
    }

    @Override // java.util.List
    public final /* synthetic */ int indexOf(Object obj) {
        return v(((Byte) obj).byteValue());
    }

    @Override // com.google.android.libraries.navigation.internal.aex.a, com.google.android.libraries.navigation.internal.aex.v
    public final byte[] j() {
        int size = size();
        if (size == 0) {
            return q.f18955a;
        }
        byte[] bArr = new byte[size];
        q(0, bArr, 0, size);
        return bArr;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public an subList(int i7, int i8) {
        throw null;
    }

    @Override // java.util.List
    public final /* synthetic */ int lastIndexOf(Object obj) {
        return w(((Byte) obj).byteValue());
    }

    public byte m(int i7) {
        throw null;
    }

    public byte n(int i7, byte b7) {
        throw null;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public ap listIterator(int i7) {
        throw null;
    }

    public void p(int i7, byte b7) {
        throw null;
    }

    public void q(int i7, byte[] bArr, int i8, int i9) {
        throw null;
    }

    public void r(int i7, int i8) {
        throw null;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i7) {
        return A(i7);
    }

    public boolean s(int i7, v vVar) {
        throw null;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i7, Object obj) {
        return B(i7, (Byte) obj);
    }

    @Override // java.util.List
    public final /* synthetic */ void sort(Comparator comparator) {
        G((comparator == null || (comparator instanceof y)) ? (y) comparator : new z(comparator));
    }

    @Override // com.google.android.libraries.navigation.internal.aex.a, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return b();
    }

    public void t(int i7, byte[] bArr, int i8) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.a, java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        ap it = iterator();
        int size = size();
        sb.append("[");
        boolean z6 = true;
        while (size != 0) {
            if (!z6) {
                sb.append(SearchAddress.SEPARATOR);
            }
            sb.append(String.valueOf((int) it.c()));
            size--;
            z6 = false;
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public int compareTo(List list) {
        int iCompareTo;
        if (list == this) {
            return 0;
        }
        if (list instanceof an) {
            ap it = iterator();
            ap it2 = ((an) list).iterator();
            while (it.hasNext() && it2.hasNext()) {
                iCompareTo = Byte.compare(it.c(), it2.c());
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
        ap it3 = iterator();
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

    @Override // com.google.android.libraries.navigation.internal.aex.an
    public int v(byte b7) {
        ap it = iterator();
        while (it.hasNext()) {
            if (b7 == it.c()) {
                return it.previousIndex();
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.an
    public int w(byte b7) {
        ap apVarListIterator = listIterator(size());
        while (apVarListIterator.hasPrevious()) {
            if (b7 == apVarListIterator.d()) {
                return apVarListIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.an
    public final ap x() {
        return iterator();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final ap listIterator() {
        return listIterator(0);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.an
    public final /* synthetic */ Byte z(int i7) {
        return Byte.valueOf(l(i7));
    }

    @Override // com.google.android.libraries.navigation.internal.aex.a, java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
