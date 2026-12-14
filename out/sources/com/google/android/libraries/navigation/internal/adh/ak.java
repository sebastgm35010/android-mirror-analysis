package com.google.android.libraries.navigation.internal.adh;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public final class ak extends f implements RandomAccess, bl, dh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ak f15058a = new ak(new double[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double[] f15060c;

    ak() {
        this(new double[10], 0, true);
    }

    private final String h(int i7) {
        return "Index:" + i7 + ", Size:" + this.f15059b;
    }

    private final void i(int i7) {
        if (i7 < 0 || i7 >= this.f15059b) {
            throw new IndexOutOfBoundsException(h(i7));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i7, Object obj) {
        int i8;
        double dDoubleValue = ((Double) obj).doubleValue();
        aJ();
        if (i7 < 0 || i7 > (i8 = this.f15059b)) {
            throw new IndexOutOfBoundsException(h(i7));
        }
        int i9 = i7 + 1;
        double[] dArr = this.f15060c;
        if (i8 < dArr.length) {
            System.arraycopy(dArr, i7, dArr, i9, i8 - i7);
        } else {
            double[] dArr2 = new double[((i8 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i7);
            System.arraycopy(this.f15060c, i7, dArr2, i9, this.f15059b - i7);
            this.f15060c = dArr2;
        }
        this.f15060c[i7] = dDoubleValue;
        this.f15059b++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        aJ();
        ca.e(collection);
        if (!(collection instanceof ak)) {
            return super.addAll(collection);
        }
        ak akVar = (ak) collection;
        int i7 = akVar.f15059b;
        if (i7 == 0) {
            return false;
        }
        int i8 = this.f15059b;
        if (Integer.MAX_VALUE - i8 < i7) {
            throw new OutOfMemoryError();
        }
        int i9 = i8 + i7;
        double[] dArr = this.f15060c;
        if (i9 > dArr.length) {
            this.f15060c = Arrays.copyOf(dArr, i9);
        }
        System.arraycopy(akVar.f15060c, 0, this.f15060c, this.f15059b, akVar.f15059b);
        this.f15059b = i9;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final double d(int i7) {
        i(i7);
        return this.f15060c[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ak)) {
            return super.equals(obj);
        }
        ak akVar = (ak) obj;
        if (this.f15059b != akVar.f15059b) {
            return false;
        }
        double[] dArr = akVar.f15060c;
        for (int i7 = 0; i7 < this.f15059b; i7++) {
            if (Double.doubleToLongBits(this.f15060c[i7]) != Double.doubleToLongBits(dArr[i7])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bz
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final bl e(int i7) {
        if (i7 >= this.f15059b) {
            return new ak(Arrays.copyOf(this.f15060c, i7), this.f15059b, true);
        }
        throw new IllegalArgumentException();
    }

    public final void g(double d7) {
        aJ();
        int i7 = this.f15059b;
        double[] dArr = this.f15060c;
        if (i7 == dArr.length) {
            double[] dArr2 = new double[((i7 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i7);
            this.f15060c = dArr2;
        }
        double[] dArr3 = this.f15060c;
        int i8 = this.f15059b;
        this.f15059b = i8 + 1;
        dArr3[i8] = d7;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i7) {
        return Double.valueOf(d(i7));
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iB = 1;
        for (int i7 = 0; i7 < this.f15059b; i7++) {
            iB = (iB * 31) + ca.b(Double.doubleToLongBits(this.f15060c[i7]));
        }
        return iB;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i7 = this.f15059b;
        for (int i8 = 0; i8 < i7; i8++) {
            if (this.f15060c[i8] == dDoubleValue) {
                return i8;
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i7) {
        aJ();
        i(i7);
        double[] dArr = this.f15060c;
        double d7 = dArr[i7];
        int i8 = this.f15059b;
        if (i7 < i8 - 1) {
            System.arraycopy(dArr, i7 + 1, dArr, i7, (i8 - i7) - 1);
        }
        this.f15059b--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d7);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i7, int i8) {
        aJ();
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f15060c;
        System.arraycopy(dArr, i8, dArr, i7, this.f15059b - i8);
        this.f15059b -= i8 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i7, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        aJ();
        i(i7);
        double[] dArr = this.f15060c;
        double d7 = dArr[i7];
        dArr[i7] = dDoubleValue;
        return Double.valueOf(d7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15059b;
    }

    private ak(double[] dArr, int i7, boolean z6) {
        super(z6);
        this.f15060c = dArr;
        this.f15059b = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        g(((Double) obj).doubleValue());
        return true;
    }
}
