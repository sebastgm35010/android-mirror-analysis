package com.google.android.libraries.navigation.internal.adh;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public final class cm extends f implements RandomAccess, bt, dh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cm f15173a = new cm(new long[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f15175c;

    cm() {
        this(new long[10], 0, true);
    }

    private final String h(int i7) {
        return "Index:" + i7 + ", Size:" + this.f15174b;
    }

    private final void i(int i7) {
        if (i7 < 0 || i7 >= this.f15174b) {
            throw new IndexOutOfBoundsException(h(i7));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bt
    public final long a(int i7) {
        i(i7);
        return this.f15175c[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i7, Object obj) {
        int i8;
        long jLongValue = ((Long) obj).longValue();
        aJ();
        if (i7 < 0 || i7 > (i8 = this.f15174b)) {
            throw new IndexOutOfBoundsException(h(i7));
        }
        int i9 = i7 + 1;
        long[] jArr = this.f15175c;
        if (i8 < jArr.length) {
            System.arraycopy(jArr, i7, jArr, i9, i8 - i7);
        } else {
            long[] jArr2 = new long[((i8 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i7);
            System.arraycopy(this.f15175c, i7, jArr2, i9, this.f15174b - i7);
            this.f15175c = jArr2;
        }
        this.f15175c[i7] = jLongValue;
        this.f15174b++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        aJ();
        ca.e(collection);
        if (!(collection instanceof cm)) {
            return super.addAll(collection);
        }
        cm cmVar = (cm) collection;
        int i7 = cmVar.f15174b;
        if (i7 == 0) {
            return false;
        }
        int i8 = this.f15174b;
        if (Integer.MAX_VALUE - i8 < i7) {
            throw new OutOfMemoryError();
        }
        int i9 = i8 + i7;
        long[] jArr = this.f15175c;
        if (i9 > jArr.length) {
            this.f15175c = Arrays.copyOf(jArr, i9);
        }
        System.arraycopy(cmVar.f15175c, 0, this.f15175c, this.f15174b, cmVar.f15174b);
        this.f15174b = i9;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bz
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final bt e(int i7) {
        if (i7 >= this.f15174b) {
            return new cm(Arrays.copyOf(this.f15175c, i7), this.f15174b, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cm)) {
            return super.equals(obj);
        }
        cm cmVar = (cm) obj;
        if (this.f15174b != cmVar.f15174b) {
            return false;
        }
        long[] jArr = cmVar.f15175c;
        for (int i7 = 0; i7 < this.f15174b; i7++) {
            if (this.f15175c[i7] != jArr[i7]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bt
    public final void f(long j7) {
        aJ();
        int i7 = this.f15174b;
        long[] jArr = this.f15175c;
        if (i7 == jArr.length) {
            long[] jArr2 = new long[((i7 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i7);
            this.f15175c = jArr2;
        }
        long[] jArr3 = this.f15175c;
        int i8 = this.f15174b;
        this.f15174b = i8 + 1;
        jArr3[i8] = j7;
    }

    public final long g(int i7, long j7) {
        aJ();
        i(i7);
        long[] jArr = this.f15175c;
        long j8 = jArr[i7];
        jArr[i7] = j7;
        return j8;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i7) {
        return Long.valueOf(a(i7));
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iB = 1;
        for (int i7 = 0; i7 < this.f15174b; i7++) {
            iB = (iB * 31) + ca.b(this.f15175c[i7]);
        }
        return iB;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i7 = this.f15174b;
        for (int i8 = 0; i8 < i7; i8++) {
            if (this.f15175c[i8] == jLongValue) {
                return i8;
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i7) {
        aJ();
        i(i7);
        long[] jArr = this.f15175c;
        long j7 = jArr[i7];
        int i8 = this.f15174b;
        if (i7 < i8 - 1) {
            System.arraycopy(jArr, i7 + 1, jArr, i7, (i8 - i7) - 1);
        }
        this.f15174b--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j7);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i7, int i8) {
        aJ();
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f15175c;
        System.arraycopy(jArr, i8, jArr, i7, this.f15174b - i8);
        this.f15174b -= i8 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i7, Object obj) {
        return Long.valueOf(g(i7, ((Long) obj).longValue()));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15174b;
    }

    private cm(long[] jArr, int i7, boolean z6) {
        super(z6);
        this.f15175c = jArr;
        this.f15174b = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        f(((Long) obj).longValue());
        return true;
    }
}
