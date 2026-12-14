package com.google.android.libraries.navigation.internal.afa;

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
public final class de extends o implements RandomAccess, Cloneable, Serializable {
    private static final long serialVersionUID = -7046029254386353130L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient int[] f19179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19180b;

    public de() {
        this.f19179a = di.f19190b;
    }

    private final void N(int i7) {
        int[] iArr = this.f19179a;
        int length = iArr.length;
        if (i7 <= length) {
            return;
        }
        if (iArr != di.f19190b) {
            i7 = (int) Math.max(Math.min(((long) length) + ((long) (length >> 1)), 2147483639L), i7);
        } else if (i7 < 10) {
            i7 = 10;
        }
        int[] iArr2 = new int[i7];
        System.arraycopy(iArr, 0, iArr2, 0, this.f19180b);
        this.f19179a = iArr2;
    }

    private static final int[] O(int[] iArr, int i7) {
        return i7 == 0 ? di.f19189a : Arrays.copyOf(iArr, i7);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f19179a = new int[this.f19180b];
        for (int i7 = 0; i7 < this.f19180b; i7++) {
            this.f19179a[i7] = objectInputStream.readInt();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        for (int i7 = 0; i7 < this.f19180b; i7++) {
            objectOutputStream.writeInt(this.f19179a[i7]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    public final void I(dt dtVar) {
        if (dtVar == null) {
            di.g(this.f19179a, this.f19180b);
        } else {
            di.f(this.f19179a, this.f19180b, dtVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    public final void K() {
        di.g(this.f19179a, this.f19180b);
    }

    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public final de clone() {
        de deVar = new de(O(this.f19179a, this.f19180b));
        deVar.f19180b = this.f19180b;
        return deVar;
    }

    public final int[] M(int[] iArr) {
        int length = iArr.length;
        int i7 = this.f19180b;
        if (length < i7) {
            iArr = Arrays.copyOf(iArr, i7);
        }
        System.arraycopy(this.f19179a, 0, iArr, 0, this.f19180b);
        return iArr;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    /* JADX INFO: renamed from: b */
    public final fg spliterator() {
        return new da(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo, com.google.android.libraries.navigation.internal.afa.er
    public final boolean c(int i7) {
        N(this.f19180b + 1);
        int[] iArr = this.f19179a;
        int i8 = this.f19180b;
        this.f19180b = i8 + 1;
        iArr[i8] = i7;
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f19180b = 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((List) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof de)) {
            return obj instanceof dd ? ((dd) obj).equals(this) : super.equals(obj);
        }
        de deVar = (de) obj;
        if (deVar == this) {
            return true;
        }
        int i7 = this.f19180b;
        int i8 = deVar.f19180b;
        if (i7 == i8) {
            int[] iArr = this.f19179a;
            int[] iArr2 = deVar.f19179a;
            if (iArr == iArr2 && i7 == i8) {
                return true;
            }
            while (i7 != 0) {
                i7--;
                if (iArr[i7] != iArr2[i7]) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    public final boolean h(int i7) {
        int iX = x(i7);
        if (iX == -1) {
            return false;
        }
        o(iX);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h
    public final boolean i(Cdo cdo) {
        int i7;
        int[] iArr = this.f19179a;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i7 = this.f19180b;
            if (i8 >= i7) {
                break;
            }
            if (!cdo.f(iArr[i8])) {
                iArr[i9] = iArr[i8];
                i9++;
            }
            i8++;
        }
        boolean z6 = i7 != i9;
        this.f19180b = i9;
        return z6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f19180b == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i7) {
        return listIterator(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    /* JADX INFO: renamed from: m */
    public final er subList(int i7, int i8) {
        if (i7 == 0) {
            if (i8 == this.f19180b) {
                return this;
            }
            i7 = 0;
        }
        F(i7);
        F(i8);
        if (i7 <= i8) {
            return new dd(this, i7, i8);
        }
        throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Start index (", ") is greater than end index (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.afa.er
    public final int n(int i7) {
        int i8 = this.f19180b;
        if (i7 < i8) {
            return this.f19179a[i7];
        }
        throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Index (", ") is greater than or equal to list size (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    public final int o(int i7) {
        int i8 = this.f19180b;
        if (i7 >= i8) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Index (", ") is greater than or equal to list size (", ")"));
        }
        int[] iArr = this.f19179a;
        int i9 = iArr[i7];
        int i10 = i8 - 1;
        this.f19180b = i10;
        if (i7 != i10) {
            System.arraycopy(iArr, i7 + 1, iArr, i7, i10 - i7);
        }
        return i9;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    public final int p(int i7, int i8) {
        int i9 = this.f19180b;
        if (i7 >= i9) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i9, i7, "Index (", ") is greater than or equal to list size (", ")"));
        }
        int[] iArr = this.f19179a;
        int i10 = iArr[i7];
        iArr[i7] = i8;
        return i10;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    /* JADX INFO: renamed from: q */
    public final et listIterator(int i7) {
        F(i7);
        return new cz(this, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    public final void r(int i7, int i8) {
        F(i7);
        N(this.f19180b + 1);
        int i9 = this.f19180b;
        if (i7 != i9) {
            int[] iArr = this.f19179a;
            System.arraycopy(iArr, i7, iArr, i7 + 1, i9 - i7);
        }
        this.f19179a[i7] = i8;
        this.f19180b++;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    public final void s(int i7, int[] iArr, int i8, int i9) {
        di.a(iArr, i8, i9);
        System.arraycopy(this.f19179a, i7, iArr, i8, i9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19180b;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.h, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return new da(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i7, int i8) {
        return subList(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    public final void t(int i7, int i8) {
        com.google.android.libraries.navigation.internal.aew.a.a(this.f19180b, i7, i8);
        int[] iArr = this.f19179a;
        System.arraycopy(iArr, i8, iArr, i7, this.f19180b - i8);
        this.f19180b -= i8 - i7;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o
    public final boolean u(int i7, Cdo cdo) {
        if (cdo instanceof er) {
            er erVar = (er) cdo;
            F(i7);
            int size = erVar.size();
            if (size == 0) {
                return false;
            }
            N(this.f19180b + size);
            int[] iArr = this.f19179a;
            System.arraycopy(iArr, i7, iArr, i7 + size, this.f19180b - i7);
            erVar.s(0, this.f19179a, i7, size);
            this.f19180b += size;
            return true;
        }
        F(i7);
        int size2 = cdo.size();
        if (size2 == 0) {
            return false;
        }
        N(this.f19180b + size2);
        int[] iArr2 = this.f19179a;
        System.arraycopy(iArr2, i7, iArr2, i7 + size2, this.f19180b - i7);
        eh ehVarA = cdo.listIterator();
        this.f19180b += size2;
        while (size2 != 0) {
            size2--;
            this.f19179a[i7] = ehVarA.nextInt();
            i7++;
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    public final void v(int i7, int[] iArr, int i8) {
        F(i7);
        di.a(iArr, 0, i8);
        int i9 = i7 + i8;
        int i10 = this.f19180b;
        if (i9 > i10) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i10, i9, "End index (", ") is greater than list size (", ")"));
        }
        System.arraycopy(iArr, 0, this.f19179a, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o
    /* JADX INFO: renamed from: w */
    public final int compareTo(List list) {
        if (!(list instanceof de)) {
            return list instanceof dd ? -((dd) list).compareTo(this) : super.compareTo(list);
        }
        de deVar = (de) list;
        int i7 = this.f19180b;
        int i8 = deVar.f19180b;
        int[] iArr = this.f19179a;
        int[] iArr2 = deVar.f19179a;
        if (iArr == iArr2 && i7 == i8) {
            return 0;
        }
        int i9 = 0;
        while (i9 < i7 && i9 < i8) {
            int iCompare = Integer.compare(iArr[i9], iArr2[i9]);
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

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    public final int x(int i7) {
        for (int i8 = 0; i8 < this.f19180b; i8++) {
            if (i7 == this.f19179a[i8]) {
                return i8;
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    public final int y(int i7) {
        int i8 = this.f19180b;
        while (i8 != 0) {
            i8--;
            if (i7 == this.f19179a[i8]) {
                return i8;
            }
        }
        return -1;
    }

    public de(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.j(i7, "Initial capacity (", ") is negative"));
        }
        if (i7 == 0) {
            this.f19179a = di.f19189a;
        } else {
            this.f19179a = new int[i7];
        }
    }

    protected de(int[] iArr) {
        this.f19179a = iArr;
    }
}
