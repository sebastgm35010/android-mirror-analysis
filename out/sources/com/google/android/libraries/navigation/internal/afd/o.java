package com.google.android.libraries.navigation.internal.afd;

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
public final class o extends h implements RandomAccess, Cloneable, Serializable {
    private static final long serialVersionUID = -7046029254386353130L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient short[] f20153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20154b;

    public o() {
        this.f20153a = p.f20156b;
    }

    private final void J(int i7) {
        short[] sArr = this.f20153a;
        int length = sArr.length;
        if (i7 <= length) {
            return;
        }
        if (sArr != p.f20156b) {
            i7 = (int) Math.max(Math.min(((long) length) + ((long) (length >> 1)), 2147483639L), i7);
        } else if (i7 < 10) {
            i7 = 10;
        }
        short[] sArr2 = new short[i7];
        System.arraycopy(sArr, 0, sArr2, 0, this.f20154b);
        this.f20153a = sArr2;
    }

    private static final short[] K(short[] sArr, int i7) {
        return i7 == 0 ? p.f20155a : Arrays.copyOf(sArr, i7);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f20153a = new short[this.f20154b];
        for (int i7 = 0; i7 < this.f20154b; i7++) {
            this.f20153a[i7] = objectInputStream.readShort();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        for (int i7 = 0; i7 < this.f20154b; i7++) {
            objectOutputStream.writeShort(this.f20153a[i7]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.am
    public final void F(x xVar) {
        if (xVar == null) {
            p.g(this.f20153a, this.f20154b);
        } else {
            p.f(this.f20153a, this.f20154b, xVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.am
    public final void H() {
        p.g(this.f20153a, this.f20154b);
    }

    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public final o clone() {
        o oVar = new o(K(this.f20153a, this.f20154b));
        oVar.f20154b = this.f20154b;
        return oVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.a, com.google.android.libraries.navigation.internal.afd.u
    public final ay b() {
        return new k(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f20154b = 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((List) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.a, com.google.android.libraries.navigation.internal.afd.u
    public final boolean e(short s6) {
        int iU = u(s6);
        if (iU == -1) {
            return false;
        }
        m(iU);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof o)) {
            return obj instanceof n ? ((n) obj).equals(this) : super.equals(obj);
        }
        o oVar = (o) obj;
        if (oVar == this) {
            return true;
        }
        int i7 = this.f20154b;
        int i8 = oVar.f20154b;
        if (i7 == i8) {
            short[] sArr = this.f20153a;
            short[] sArr2 = oVar.f20153a;
            if (sArr == sArr2 && i7 == i8) {
                return true;
            }
            while (i7 != 0) {
                i7--;
                if (sArr[i7] != sArr2[i7]) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.a
    public final boolean f(u uVar) {
        int i7;
        short[] sArr = this.f20153a;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i7 = this.f20154b;
            if (i8 >= i7) {
                break;
            }
            if (!uVar.d(sArr[i8])) {
                sArr[i9] = sArr[i8];
                i9++;
            }
            i8++;
        }
        boolean z6 = i7 != i9;
        this.f20154b = i9;
        return z6;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.a, com.google.android.libraries.navigation.internal.afd.u
    public final void i(short s6) {
        J(this.f20154b + 1);
        short[] sArr = this.f20153a;
        int i7 = this.f20154b;
        this.f20154b = i7 + 1;
        sArr[i7] = s6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f20154b == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h
    /* JADX INFO: renamed from: j */
    public final am subList(int i7, int i8) {
        if (i7 == 0) {
            if (i8 == this.f20154b) {
                return this;
            }
            i7 = 0;
        }
        C(i7);
        C(i8);
        if (i7 <= i8) {
            return new n(this, i7, i8);
        }
        throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Start index (", ") is greater than end index (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.am
    /* JADX INFO: renamed from: k */
    public final ao listIterator(int i7) {
        C(i7);
        return new j(this, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.am
    public final short l(int i7) {
        int i8 = this.f20154b;
        if (i7 < i8) {
            return this.f20153a[i7];
        }
        throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Index (", ") is greater than or equal to list size (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i7) {
        return listIterator(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.am
    public final short m(int i7) {
        int i8 = this.f20154b;
        if (i7 >= i8) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Index (", ") is greater than or equal to list size (", ")"));
        }
        short[] sArr = this.f20153a;
        short s6 = sArr[i7];
        int i9 = i8 - 1;
        this.f20154b = i9;
        if (i7 != i9) {
            System.arraycopy(sArr, i7 + 1, sArr, i7, i9 - i7);
        }
        return s6;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.am
    public final short n(int i7, short s6) {
        int i8 = this.f20154b;
        if (i7 >= i8) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Index (", ") is greater than or equal to list size (", ")"));
        }
        short[] sArr = this.f20153a;
        short s7 = sArr[i7];
        sArr[i7] = s6;
        return s7;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.am
    public final void o(int i7, short s6) {
        C(i7);
        J(this.f20154b + 1);
        int i8 = this.f20154b;
        if (i7 != i8) {
            short[] sArr = this.f20153a;
            System.arraycopy(sArr, i7, sArr, i7 + 1, i8 - i7);
        }
        this.f20153a[i7] = s6;
        this.f20154b++;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.am
    public final void p(int i7, short[] sArr, int i8, int i9) {
        p.a(sArr, i8, i9);
        System.arraycopy(this.f20153a, i7, sArr, i8, i9);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.am
    public final void q(int i7, int i8) {
        com.google.android.libraries.navigation.internal.aew.a.a(this.f20154b, i7, i8);
        short[] sArr = this.f20153a;
        System.arraycopy(sArr, i8, sArr, i7, this.f20154b - i8);
        this.f20154b -= i8 - i7;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h
    public final boolean r(int i7, u uVar) {
        if (uVar instanceof am) {
            am amVar = (am) uVar;
            C(i7);
            int size = amVar.size();
            if (size == 0) {
                return false;
            }
            J(this.f20154b + size);
            short[] sArr = this.f20153a;
            System.arraycopy(sArr, i7, sArr, i7 + size, this.f20154b - i7);
            amVar.p(0, this.f20153a, i7, size);
            this.f20154b += size;
            return true;
        }
        C(i7);
        int size2 = uVar.size();
        if (size2 == 0) {
            return false;
        }
        J(this.f20154b + size2);
        short[] sArr2 = this.f20153a;
        System.arraycopy(sArr2, i7, sArr2, i7 + size2, this.f20154b - i7);
        aj it = uVar.iterator();
        this.f20154b += size2;
        while (size2 != 0) {
            size2--;
            this.f20153a[i7] = it.d();
            i7++;
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.am
    public final void s(int i7, short[] sArr, int i8) {
        C(i7);
        p.a(sArr, 0, i8);
        int i9 = i7 + i8;
        int i10 = this.f20154b;
        if (i9 > i10) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i10, i9, "End index (", ") is greater than list size (", ")"));
        }
        System.arraycopy(sArr, 0, this.f20153a, i7, i8);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20154b;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.a, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return new k(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i7, int i8) {
        return subList(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h
    /* JADX INFO: renamed from: t */
    public final int compareTo(List list) {
        if (!(list instanceof o)) {
            return list instanceof n ? -((n) list).compareTo(this) : super.compareTo(list);
        }
        o oVar = (o) list;
        int i7 = this.f20154b;
        int i8 = oVar.f20154b;
        short[] sArr = this.f20153a;
        short[] sArr2 = oVar.f20153a;
        if (sArr == sArr2 && i7 == i8) {
            return 0;
        }
        int i9 = 0;
        while (i9 < i7 && i9 < i8) {
            int iCompare = Short.compare(sArr[i9], sArr2[i9]);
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

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.am
    public final int u(short s6) {
        for (int i7 = 0; i7 < this.f20154b; i7++) {
            if (s6 == this.f20153a[i7]) {
                return i7;
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.am
    public final int v(short s6) {
        int i7 = this.f20154b;
        while (i7 != 0) {
            i7--;
            if (s6 == this.f20153a[i7]) {
                return i7;
            }
        }
        return -1;
    }

    public o(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.j(i7, "Initial capacity (", ") is negative"));
        }
        if (i7 == 0) {
            this.f20153a = p.f20155a;
        } else {
            this.f20153a = new short[i7];
        }
    }

    protected o(short[] sArr) {
        this.f20153a = sArr;
    }
}
