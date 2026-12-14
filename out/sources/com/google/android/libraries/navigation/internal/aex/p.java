package com.google.android.libraries.navigation.internal.aex;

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
public final class p extends h implements RandomAccess, Cloneable, Serializable {
    private static final long serialVersionUID = -7046029254386353130L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient byte[] f18953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f18954b;

    public p() {
        this.f18953a = q.f18956b;
    }

    private final void K(int i7) {
        byte[] bArr = this.f18953a;
        int length = bArr.length;
        if (i7 <= length) {
            return;
        }
        if (bArr != q.f18956b) {
            i7 = (int) Math.max(Math.min(((long) length) + ((long) (length >> 1)), 2147483639L), i7);
        } else if (i7 < 10) {
            i7 = 10;
        }
        byte[] bArr2 = new byte[i7];
        System.arraycopy(bArr, 0, bArr2, 0, this.f18954b);
        this.f18953a = bArr2;
    }

    private static final byte[] L(byte[] bArr, int i7) {
        return i7 == 0 ? q.f18955a : Arrays.copyOf(bArr, i7);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f18953a = new byte[this.f18954b];
        for (int i7 = 0; i7 < this.f18954b; i7++) {
            this.f18953a[i7] = objectInputStream.readByte();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        for (int i7 = 0; i7 < this.f18954b; i7++) {
            objectOutputStream.writeByte(this.f18953a[i7]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.an
    public final void G(y yVar) {
        if (yVar == null) {
            q.d(this.f18953a, this.f18954b);
        } else {
            q.c(this.f18953a, this.f18954b, yVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.an
    public final void I() {
        q.d(this.f18953a, this.f18954b);
    }

    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final p clone() {
        p pVar = new p(L(this.f18953a, this.f18954b), null);
        pVar.f18954b = this.f18954b;
        return pVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.a, com.google.android.libraries.navigation.internal.aex.v
    public final bd b() {
        return new l(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.a, com.google.android.libraries.navigation.internal.aex.v
    public final boolean c(byte b7) {
        K(this.f18954b + 1);
        byte[] bArr = this.f18953a;
        int i7 = this.f18954b;
        this.f18954b = i7 + 1;
        bArr[i7] = b7;
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f18954b = 0;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((List) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof p)) {
            return obj instanceof o ? ((o) obj).equals(this) : super.equals(obj);
        }
        p pVar = (p) obj;
        if (pVar == this) {
            return true;
        }
        int i7 = this.f18954b;
        int i8 = pVar.f18954b;
        if (i7 == i8) {
            byte[] bArr = this.f18953a;
            byte[] bArr2 = pVar.f18953a;
            if (bArr == bArr2 && i7 == i8) {
                return true;
            }
            while (i7 != 0) {
                i7--;
                if (bArr[i7] != bArr2[i7]) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.a, com.google.android.libraries.navigation.internal.aex.v
    public final boolean g(byte b7) {
        int iV = v(b7);
        if (iV == -1) {
            return false;
        }
        m(iV);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.a
    public final boolean h(v vVar) {
        int i7;
        byte[] bArr = this.f18953a;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i7 = this.f18954b;
            if (i8 >= i7) {
                break;
            }
            if (!vVar.e(bArr[i8])) {
                bArr[i9] = bArr[i8];
                i9++;
            }
            i8++;
        }
        boolean z6 = i7 != i9;
        this.f18954b = i9;
        return z6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f18954b == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h
    /* JADX INFO: renamed from: k */
    public final an subList(int i7, int i8) {
        if (i7 == 0) {
            if (i8 == this.f18954b) {
                return this;
            }
            i7 = 0;
        }
        D(i7);
        D(i8);
        if (i7 <= i8) {
            return new o(this, i7, i8);
        }
        throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Start index (", ") is greater than end index (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.aex.an
    public final byte l(int i7) {
        int i8 = this.f18954b;
        if (i7 < i8) {
            return this.f18953a[i7];
        }
        throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Index (", ") is greater than or equal to list size (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i7) {
        return listIterator(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.an
    public final byte m(int i7) {
        int i8 = this.f18954b;
        if (i7 >= i8) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Index (", ") is greater than or equal to list size (", ")"));
        }
        byte[] bArr = this.f18953a;
        byte b7 = bArr[i7];
        int i9 = i8 - 1;
        this.f18954b = i9;
        if (i7 != i9) {
            System.arraycopy(bArr, i7 + 1, bArr, i7, i9 - i7);
        }
        return b7;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.an
    public final byte n(int i7, byte b7) {
        int i8 = this.f18954b;
        if (i7 >= i8) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Index (", ") is greater than or equal to list size (", ")"));
        }
        byte[] bArr = this.f18953a;
        byte b8 = bArr[i7];
        bArr[i7] = b7;
        return b8;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.an
    /* JADX INFO: renamed from: o */
    public final ap listIterator(int i7) {
        D(i7);
        return new k(this, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.an
    public final void p(int i7, byte b7) {
        D(i7);
        K(this.f18954b + 1);
        int i8 = this.f18954b;
        if (i7 != i8) {
            byte[] bArr = this.f18953a;
            System.arraycopy(bArr, i7, bArr, i7 + 1, i8 - i7);
        }
        this.f18953a[i7] = b7;
        this.f18954b++;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.an
    public final void q(int i7, byte[] bArr, int i8, int i9) {
        q.a(bArr, i8, i9);
        System.arraycopy(this.f18953a, i7, bArr, i8, i9);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.an
    public final void r(int i7, int i8) {
        com.google.android.libraries.navigation.internal.aew.a.a(this.f18954b, i7, i8);
        byte[] bArr = this.f18953a;
        System.arraycopy(bArr, i8, bArr, i7, this.f18954b - i8);
        this.f18954b -= i8 - i7;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h
    public final boolean s(int i7, v vVar) {
        if (vVar instanceof an) {
            an anVar = (an) vVar;
            D(i7);
            int size = anVar.size();
            if (size == 0) {
                return false;
            }
            K(this.f18954b + size);
            byte[] bArr = this.f18953a;
            System.arraycopy(bArr, i7, bArr, i7 + size, this.f18954b - i7);
            anVar.q(0, this.f18953a, i7, size);
            this.f18954b += size;
            return true;
        }
        D(i7);
        int size2 = vVar.size();
        if (size2 == 0) {
            return false;
        }
        K(this.f18954b + size2);
        byte[] bArr2 = this.f18953a;
        System.arraycopy(bArr2, i7, bArr2, i7 + size2, this.f18954b - i7);
        ak it = vVar.iterator();
        this.f18954b += size2;
        while (size2 != 0) {
            size2--;
            this.f18953a[i7] = it.c();
            i7++;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18954b;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.a, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return new l(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i7, int i8) {
        return subList(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.an
    public final void t(int i7, byte[] bArr, int i8) {
        D(i7);
        q.a(bArr, 0, i8);
        int i9 = i7 + i8;
        int i10 = this.f18954b;
        if (i9 > i10) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i10, i9, "End index (", ") is greater than list size (", ")"));
        }
        System.arraycopy(bArr, 0, this.f18953a, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h
    /* JADX INFO: renamed from: u */
    public final int compareTo(List list) {
        if (!(list instanceof p)) {
            return list instanceof o ? -((o) list).compareTo(this) : super.compareTo(list);
        }
        p pVar = (p) list;
        int i7 = this.f18954b;
        int i8 = pVar.f18954b;
        byte[] bArr = this.f18953a;
        byte[] bArr2 = pVar.f18953a;
        if (bArr == bArr2 && i7 == i8) {
            return 0;
        }
        int i9 = 0;
        while (i9 < i7 && i9 < i8) {
            int iCompare = Byte.compare(bArr[i9], bArr2[i9]);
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

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.an
    public final int v(byte b7) {
        for (int i7 = 0; i7 < this.f18954b; i7++) {
            if (b7 == this.f18953a[i7]) {
                return i7;
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.an
    public final int w(byte b7) {
        int i7 = this.f18954b;
        while (i7 != 0) {
            i7--;
            if (b7 == this.f18953a[i7]) {
                return i7;
            }
        }
        return -1;
    }

    public p(byte[] bArr) {
        this.f18953a = new byte[2];
    }

    protected p(byte[] bArr, byte[] bArr2) {
        this.f18953a = bArr;
    }
}
