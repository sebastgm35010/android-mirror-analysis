package com.google.android.libraries.navigation.internal.afa;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public final class ee extends eu implements RandomAccess, Cloneable, Serializable, er {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ee f19213a = new ee(di.f19189a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f19214c = 0;
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f19215b;

    public ee(int[] iArr) {
        this.f19215b = iArr;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    /* JADX INFO: renamed from: b */
    public final fg spliterator() {
        return new ed(this);
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return this;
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
        if (!(obj instanceof ee)) {
            return obj instanceof ec ? ((ec) obj).equals(this) : super.equals(obj);
        }
        ee eeVar = (ee) obj;
        if (eeVar == this || this.f19215b == eeVar.f19215b) {
            return true;
        }
        if (size() != eeVar.size()) {
            return false;
        }
        return Arrays.equals(this.f19215b, eeVar.f19215b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f19215b.length == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    public final int[] l() {
        int[] iArr = this.f19215b;
        return iArr.length == 0 ? di.f19189a : (int[]) iArr.clone();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i7) {
        return listIterator(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    /* JADX INFO: renamed from: m */
    public final er subList(int i7, int i8) {
        if (i7 == 0) {
            if (i8 == size()) {
                return this;
            }
            i7 = 0;
        }
        F(i7);
        F(i8);
        if (i7 == i8) {
            return f19213a;
        }
        if (i7 <= i8) {
            return new ec(this, i7, i8);
        }
        throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Start index (", ") is greater than end index (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.afa.er
    public final int n(int i7) {
        int[] iArr = this.f19215b;
        int length = iArr.length;
        if (i7 < length) {
            return iArr[i7];
        }
        throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(length, i7, "Index (", ") is greater than or equal to list size (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    /* JADX INFO: renamed from: q */
    public final et listIterator(int i7) {
        F(i7);
        return new dz(this, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    public final void s(int i7, int[] iArr, int i8, int i9) {
        di.a(iArr, i8, i9);
        System.arraycopy(this.f19215b, i7, iArr, i8, i9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19215b.length;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.h, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return new ed(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i7, int i8) {
        return subList(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o
    /* JADX INFO: renamed from: w */
    public final int compareTo(List list) {
        if (!(list instanceof ee)) {
            return list instanceof ec ? -((ec) list).compareTo(this) : super.compareTo(list);
        }
        ee eeVar = (ee) list;
        if (this.f19215b == eeVar.f19215b) {
            return 0;
        }
        int size = size();
        int size2 = eeVar.size();
        int[] iArr = this.f19215b;
        int[] iArr2 = eeVar.f19215b;
        int i7 = 0;
        while (i7 < size && i7 < size2) {
            int iCompare = Integer.compare(iArr[i7], iArr2[i7]);
            if (iCompare != 0) {
                return iCompare;
            }
            i7++;
        }
        if (i7 < size2) {
            return -1;
        }
        return i7 < size ? 1 : 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    public final int x(int i7) {
        int length = this.f19215b.length;
        for (int i8 = 0; i8 < length; i8++) {
            if (i7 == this.f19215b[i8]) {
                return i8;
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    public final int y(int i7) {
        int length = this.f19215b.length;
        while (length != 0) {
            length--;
            if (i7 == this.f19215b[length]) {
                return length;
            }
        }
        return -1;
    }
}
