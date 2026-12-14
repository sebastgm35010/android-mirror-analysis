package com.google.android.libraries.navigation.internal.adh;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public final class bj extends f implements RandomAccess, bq, dh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bj f15127a = new bj(new int[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f15129c;

    bj() {
        this(new int[10], 0, true);
    }

    private final String i(int i7) {
        return "Index:" + i7 + ", Size:" + this.f15128b;
    }

    private final void j(int i7) {
        if (i7 < 0 || i7 >= this.f15128b) {
            throw new IndexOutOfBoundsException(i(i7));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i7, Object obj) {
        int i8;
        int iIntValue = ((Integer) obj).intValue();
        aJ();
        if (i7 < 0 || i7 > (i8 = this.f15128b)) {
            throw new IndexOutOfBoundsException(i(i7));
        }
        int i9 = i7 + 1;
        int[] iArr = this.f15129c;
        if (i8 < iArr.length) {
            System.arraycopy(iArr, i7, iArr, i9, i8 - i7);
        } else {
            int[] iArr2 = new int[((i8 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i7);
            System.arraycopy(this.f15129c, i7, iArr2, i9, this.f15128b - i7);
            this.f15129c = iArr2;
        }
        this.f15129c[i7] = iIntValue;
        this.f15128b++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        aJ();
        ca.e(collection);
        if (!(collection instanceof bj)) {
            return super.addAll(collection);
        }
        bj bjVar = (bj) collection;
        int i7 = bjVar.f15128b;
        if (i7 == 0) {
            return false;
        }
        int i8 = this.f15128b;
        if (Integer.MAX_VALUE - i8 < i7) {
            throw new OutOfMemoryError();
        }
        int i9 = i8 + i7;
        int[] iArr = this.f15129c;
        if (i9 > iArr.length) {
            this.f15129c = Arrays.copyOf(iArr, i9);
        }
        System.arraycopy(bjVar.f15129c, 0, this.f15129c, this.f15128b, bjVar.f15128b);
        this.f15128b = i9;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bq
    public final int d(int i7) {
        j(i7);
        return this.f15129c[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bj)) {
            return super.equals(obj);
        }
        bj bjVar = (bj) obj;
        if (this.f15128b != bjVar.f15128b) {
            return false;
        }
        int[] iArr = bjVar.f15129c;
        for (int i7 = 0; i7 < this.f15128b; i7++) {
            if (this.f15129c[i7] != iArr[i7]) {
                return false;
            }
        }
        return true;
    }

    public final int f(int i7, int i8) {
        aJ();
        j(i7);
        int[] iArr = this.f15129c;
        int i9 = iArr[i7];
        iArr[i7] = i8;
        return i9;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bz
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final bq e(int i7) {
        if (i7 >= this.f15128b) {
            return new bj(Arrays.copyOf(this.f15129c, i7), this.f15128b, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i7) {
        return Integer.valueOf(d(i7));
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bq
    public final void h(int i7) {
        aJ();
        int i8 = this.f15128b;
        int[] iArr = this.f15129c;
        if (i8 == iArr.length) {
            int[] iArr2 = new int[((i8 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i8);
            this.f15129c = iArr2;
        }
        int[] iArr3 = this.f15129c;
        int i9 = this.f15128b;
        this.f15128b = i9 + 1;
        iArr3[i9] = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i7 = 1;
        for (int i8 = 0; i8 < this.f15128b; i8++) {
            i7 = (i7 * 31) + this.f15129c[i8];
        }
        return i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i7 = this.f15128b;
        for (int i8 = 0; i8 < i7; i8++) {
            if (this.f15129c[i8] == iIntValue) {
                return i8;
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i7) {
        aJ();
        j(i7);
        int[] iArr = this.f15129c;
        int i8 = iArr[i7];
        int i9 = this.f15128b;
        if (i7 < i9 - 1) {
            System.arraycopy(iArr, i7 + 1, iArr, i7, (i9 - i7) - 1);
        }
        this.f15128b--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i8);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i7, int i8) {
        aJ();
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f15129c;
        System.arraycopy(iArr, i8, iArr, i7, this.f15128b - i8);
        this.f15128b -= i8 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i7, Object obj) {
        return Integer.valueOf(f(i7, ((Integer) obj).intValue()));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15128b;
    }

    private bj(int[] iArr, int i7, boolean z6) {
        super(z6);
        this.f15129c = iArr;
        this.f15128b = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        h(((Integer) obj).intValue());
        return true;
    }
}
