package com.google.android.libraries.navigation.internal.adh;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends f implements RandomAccess, bk, dh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f15327a = new m(new boolean[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean[] f15329c;

    m() {
        this(new boolean[10], 0, true);
    }

    private final String h(int i7) {
        return "Index:" + i7 + ", Size:" + this.f15328b;
    }

    private final void i(int i7) {
        if (i7 < 0 || i7 >= this.f15328b) {
            throw new IndexOutOfBoundsException(h(i7));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i7, Object obj) {
        int i8;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        aJ();
        if (i7 < 0 || i7 > (i8 = this.f15328b)) {
            throw new IndexOutOfBoundsException(h(i7));
        }
        int i9 = i7 + 1;
        boolean[] zArr = this.f15329c;
        if (i8 < zArr.length) {
            System.arraycopy(zArr, i7, zArr, i9, i8 - i7);
        } else {
            boolean[] zArr2 = new boolean[((i8 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i7);
            System.arraycopy(this.f15329c, i7, zArr2, i9, this.f15328b - i7);
            this.f15329c = zArr2;
        }
        this.f15329c[i7] = zBooleanValue;
        this.f15328b++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        aJ();
        ca.e(collection);
        if (!(collection instanceof m)) {
            return super.addAll(collection);
        }
        m mVar = (m) collection;
        int i7 = mVar.f15328b;
        if (i7 == 0) {
            return false;
        }
        int i8 = this.f15328b;
        if (Integer.MAX_VALUE - i8 < i7) {
            throw new OutOfMemoryError();
        }
        int i9 = i8 + i7;
        boolean[] zArr = this.f15329c;
        if (i9 > zArr.length) {
            this.f15329c = Arrays.copyOf(zArr, i9);
        }
        System.arraycopy(mVar.f15329c, 0, this.f15329c, this.f15328b, mVar.f15328b);
        this.f15328b = i9;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bz
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final bk e(int i7) {
        if (i7 >= this.f15328b) {
            return new m(Arrays.copyOf(this.f15329c, i7), this.f15328b, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return super.equals(obj);
        }
        m mVar = (m) obj;
        if (this.f15328b != mVar.f15328b) {
            return false;
        }
        boolean[] zArr = mVar.f15329c;
        for (int i7 = 0; i7 < this.f15328b; i7++) {
            if (this.f15329c[i7] != zArr[i7]) {
                return false;
            }
        }
        return true;
    }

    public final void f(boolean z6) {
        aJ();
        int i7 = this.f15328b;
        boolean[] zArr = this.f15329c;
        if (i7 == zArr.length) {
            boolean[] zArr2 = new boolean[((i7 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i7);
            this.f15329c = zArr2;
        }
        boolean[] zArr3 = this.f15329c;
        int i8 = this.f15328b;
        this.f15328b = i8 + 1;
        zArr3[i8] = z6;
    }

    public final boolean g(int i7) {
        i(i7);
        return this.f15329c[i7];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i7) {
        return Boolean.valueOf(g(i7));
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iA = 1;
        for (int i7 = 0; i7 < this.f15328b; i7++) {
            iA = (iA * 31) + ca.a(this.f15329c[i7]);
        }
        return iA;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i7 = this.f15328b;
        for (int i8 = 0; i8 < i7; i8++) {
            if (this.f15329c[i8] == zBooleanValue) {
                return i8;
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i7) {
        aJ();
        i(i7);
        boolean[] zArr = this.f15329c;
        boolean z6 = zArr[i7];
        int i8 = this.f15328b;
        if (i7 < i8 - 1) {
            System.arraycopy(zArr, i7 + 1, zArr, i7, (i8 - i7) - 1);
        }
        this.f15328b--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z6);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i7, int i8) {
        aJ();
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f15329c;
        System.arraycopy(zArr, i8, zArr, i7, this.f15328b - i8);
        this.f15328b -= i8 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i7, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        aJ();
        i(i7);
        boolean[] zArr = this.f15329c;
        boolean z6 = zArr[i7];
        zArr[i7] = zBooleanValue;
        return Boolean.valueOf(z6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15328b;
    }

    private m(boolean[] zArr, int i7, boolean z6) {
        super(z6);
        this.f15329c = zArr;
        this.f15328b = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        f(((Boolean) obj).booleanValue());
        return true;
    }
}
