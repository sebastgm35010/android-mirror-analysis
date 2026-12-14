package com.google.android.libraries.navigation.internal.afb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public final class fv extends u implements RandomAccess, Cloneable, Serializable {
    private static final long serialVersionUID = -7046029254386353130L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient long[] f19540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f19541b;

    public fv() {
        this.f19540a = fz.f19551b;
    }

    private final void L(int i7) {
        long[] jArr = this.f19540a;
        int length = jArr.length;
        if (i7 <= length) {
            return;
        }
        if (jArr != fz.f19551b) {
            i7 = (int) Math.max(Math.min(((long) length) + ((long) (length >> 1)), 2147483639L), i7);
        } else if (i7 < 10) {
            i7 = 10;
        }
        long[] jArr2 = new long[i7];
        System.arraycopy(jArr, 0, jArr2, 0, this.f19541b);
        this.f19540a = jArr2;
    }

    private static final long[] M(long[] jArr, int i7) {
        return i7 == 0 ? fz.f19550a : Arrays.copyOf(jArr, i7);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f19540a = new long[this.f19541b];
        for (int i7 = 0; i7 < this.f19541b; i7++) {
            this.f19540a[i7] = objectInputStream.readLong();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        for (int i7 = 0; i7 < this.f19541b; i7++) {
            objectOutputStream.writeLong(this.f19540a[i7]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.gy
    public final void H(gk gkVar) {
        if (gkVar == null) {
            fz.g(this.f19540a, this.f19541b);
        } else {
            fz.f(this.f19540a, this.f19541b, gkVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.gy
    public final void J() {
        fz.g(this.f19540a, this.f19541b);
    }

    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final fv clone() {
        fv fvVar = new fv(M(this.f19540a, this.f19541b));
        fvVar.f19541b = this.f19541b;
        return fvVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf, com.google.android.libraries.navigation.internal.afb.he
    /* JADX INFO: renamed from: b */
    public final hl spliterator() {
        return new fr(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf
    public final boolean c(long j7) {
        L(this.f19541b + 1);
        long[] jArr = this.f19540a;
        int i7 = this.f19541b;
        this.f19541b = i7 + 1;
        jArr[i7] = j7;
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f19541b = 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((List) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof fv)) {
            return obj instanceof fu ? ((fu) obj).equals(this) : super.equals(obj);
        }
        fv fvVar = (fv) obj;
        if (fvVar == this) {
            return true;
        }
        int i7 = this.f19541b;
        int i8 = fvVar.f19541b;
        if (i7 == i8) {
            long[] jArr = this.f19540a;
            long[] jArr2 = fvVar.f19540a;
            if (jArr == jArr2 && i7 == i8) {
                return true;
            }
            while (i7 != 0) {
                i7--;
                if (jArr[i7] != jArr2[i7]) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf
    public final boolean g(long j7) {
        int iW = w(j7);
        if (iW == -1) {
            return false;
        }
        n(iW);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n
    public final boolean h(gf gfVar) {
        int i7;
        long[] jArr = this.f19540a;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i7 = this.f19541b;
            if (i8 >= i7) {
                break;
            }
            if (!gfVar.e(jArr[i8])) {
                jArr[i9] = jArr[i8];
                i9++;
            }
            i8++;
        }
        boolean z6 = i7 != i9;
        this.f19541b = i9;
        return z6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f19541b == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u
    /* JADX INFO: renamed from: l */
    public final gy subList(int i7, int i8) {
        if (i7 == 0) {
            if (i8 == this.f19541b) {
                return this;
            }
            i7 = 0;
        }
        E(i7);
        E(i8);
        if (i7 <= i8) {
            return new fu(this, i7, i8);
        }
        throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Start index (", ") is greater than end index (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i7) {
        return listIterator(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gy
    public final long m(int i7) {
        int i8 = this.f19541b;
        if (i7 < i8) {
            return this.f19540a[i7];
        }
        throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Index (", ") is greater than or equal to list size (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.gy
    public final long n(int i7) {
        int i8 = this.f19541b;
        if (i7 >= i8) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Index (", ") is greater than or equal to list size (", ")"));
        }
        long[] jArr = this.f19540a;
        long j7 = jArr[i7];
        int i9 = i8 - 1;
        this.f19541b = i9;
        if (i7 != i9) {
            System.arraycopy(jArr, i7 + 1, jArr, i7, i9 - i7);
        }
        return j7;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.gy
    public final long o(int i7, long j7) {
        int i8 = this.f19541b;
        if (i7 >= i8) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Index (", ") is greater than or equal to list size (", ")"));
        }
        long[] jArr = this.f19540a;
        long j8 = jArr[i7];
        jArr[i7] = j7;
        return j8;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.gy
    /* JADX INFO: renamed from: p */
    public final ha listIterator(int i7) {
        E(i7);
        return new fq(this, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.gy
    public final void q(int i7, long j7) {
        E(i7);
        L(this.f19541b + 1);
        int i8 = this.f19541b;
        if (i7 != i8) {
            long[] jArr = this.f19540a;
            System.arraycopy(jArr, i7, jArr, i7 + 1, i8 - i7);
        }
        this.f19540a[i7] = j7;
        this.f19541b++;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.gy
    public final void r(int i7, long[] jArr, int i8, int i9) {
        fz.a(jArr, i8, i9);
        System.arraycopy(this.f19540a, i7, jArr, i8, i9);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.gy
    public final void s(int i7, int i8) {
        com.google.android.libraries.navigation.internal.aew.a.a(this.f19541b, i7, i8);
        long[] jArr = this.f19540a;
        System.arraycopy(jArr, i8, jArr, i7, this.f19541b - i8);
        this.f19541b -= i8 - i7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19541b;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.n, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Spliterator spliterator() {
        return new fr(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i7, int i8) {
        return subList(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u
    public final boolean t(int i7, gf gfVar) {
        if (gfVar instanceof gy) {
            gy gyVar = (gy) gfVar;
            E(i7);
            int size = gyVar.size();
            if (size == 0) {
                return false;
            }
            L(this.f19541b + size);
            long[] jArr = this.f19540a;
            System.arraycopy(jArr, i7, jArr, i7 + size, this.f19541b - i7);
            gyVar.r(0, this.f19540a, i7, size);
            this.f19541b += size;
            return true;
        }
        E(i7);
        int size2 = gfVar.size();
        if (size2 == 0) {
            return false;
        }
        L(this.f19541b + size2);
        long[] jArr2 = this.f19540a;
        System.arraycopy(jArr2, i7, jArr2, i7 + size2, this.f19541b - i7);
        gs it = gfVar.iterator();
        this.f19541b += size2;
        while (size2 != 0) {
            size2--;
            this.f19540a[i7] = it.nextLong();
            i7++;
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.gy
    public final void u(int i7, long[] jArr, int i8) {
        E(i7);
        fz.a(jArr, 0, i8);
        int i9 = i7 + i8;
        int i10 = this.f19541b;
        if (i9 > i10) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i10, i9, "End index (", ") is greater than list size (", ")"));
        }
        System.arraycopy(jArr, 0, this.f19540a, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u
    /* JADX INFO: renamed from: v */
    public final int compareTo(List list) {
        if (!(list instanceof fv)) {
            return list instanceof fu ? -((fu) list).compareTo(this) : super.compareTo(list);
        }
        fv fvVar = (fv) list;
        int i7 = this.f19541b;
        int i8 = fvVar.f19541b;
        long[] jArr = this.f19540a;
        long[] jArr2 = fvVar.f19540a;
        if (jArr == jArr2 && i7 == i8) {
            return 0;
        }
        int i9 = 0;
        while (i9 < i7 && i9 < i8) {
            int iCompare = Long.compare(jArr[i9], jArr2[i9]);
            if (iCompare != 0) {
                return iCompare;
            }
            i9++;
        }
        if (i9 < i8) {
            return -1;
        }
        return i9 < i7 ? 1 : 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.gy
    public final int w(long j7) {
        for (int i7 = 0; i7 < this.f19541b; i7++) {
            if (j7 == this.f19540a[i7]) {
                return i7;
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.gy
    public final int x(long j7) {
        int i7 = this.f19541b;
        while (i7 != 0) {
            i7--;
            if (j7 == this.f19540a[i7]) {
                return i7;
            }
        }
        return -1;
    }

    public fv(int i7) {
        this.f19540a = new long[i7];
    }

    protected fv(long[] jArr) {
        this.f19540a = jArr;
    }
}
