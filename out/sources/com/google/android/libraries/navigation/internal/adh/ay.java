package com.google.android.libraries.navigation.internal.adh;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public final class ay extends f implements RandomAccess, bp, dh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ay f15111a = new ay(new float[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float[] f15113c;

    ay() {
        this(new float[10], 0, true);
    }

    private final String h(int i7) {
        return "Index:" + i7 + ", Size:" + this.f15112b;
    }

    private final void i(int i7) {
        if (i7 < 0 || i7 >= this.f15112b) {
            throw new IndexOutOfBoundsException(h(i7));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i7, Object obj) {
        int i8;
        float fFloatValue = ((Float) obj).floatValue();
        aJ();
        if (i7 < 0 || i7 > (i8 = this.f15112b)) {
            throw new IndexOutOfBoundsException(h(i7));
        }
        int i9 = i7 + 1;
        float[] fArr = this.f15113c;
        if (i8 < fArr.length) {
            System.arraycopy(fArr, i7, fArr, i9, i8 - i7);
        } else {
            float[] fArr2 = new float[((i8 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i7);
            System.arraycopy(this.f15113c, i7, fArr2, i9, this.f15112b - i7);
            this.f15113c = fArr2;
        }
        this.f15113c[i7] = fFloatValue;
        this.f15112b++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        aJ();
        ca.e(collection);
        if (!(collection instanceof ay)) {
            return super.addAll(collection);
        }
        ay ayVar = (ay) collection;
        int i7 = ayVar.f15112b;
        if (i7 == 0) {
            return false;
        }
        int i8 = this.f15112b;
        if (Integer.MAX_VALUE - i8 < i7) {
            throw new OutOfMemoryError();
        }
        int i9 = i8 + i7;
        float[] fArr = this.f15113c;
        if (i9 > fArr.length) {
            this.f15113c = Arrays.copyOf(fArr, i9);
        }
        System.arraycopy(ayVar.f15113c, 0, this.f15113c, this.f15112b, ayVar.f15112b);
        this.f15112b = i9;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bp
    public final float d(int i7) {
        i(i7);
        return this.f15113c[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ay)) {
            return super.equals(obj);
        }
        ay ayVar = (ay) obj;
        if (this.f15112b != ayVar.f15112b) {
            return false;
        }
        float[] fArr = ayVar.f15113c;
        for (int i7 = 0; i7 < this.f15112b; i7++) {
            if (Float.floatToIntBits(this.f15113c[i7]) != Float.floatToIntBits(fArr[i7])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bz
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final bp e(int i7) {
        if (i7 >= this.f15112b) {
            return new ay(Arrays.copyOf(this.f15113c, i7), this.f15112b, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bp
    public final void g(float f7) {
        aJ();
        int i7 = this.f15112b;
        float[] fArr = this.f15113c;
        if (i7 == fArr.length) {
            float[] fArr2 = new float[((i7 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i7);
            this.f15113c = fArr2;
        }
        float[] fArr3 = this.f15113c;
        int i8 = this.f15112b;
        this.f15112b = i8 + 1;
        fArr3[i8] = f7;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i7) {
        return Float.valueOf(d(i7));
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i7 = 0; i7 < this.f15112b; i7++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f15113c[i7]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i7 = this.f15112b;
        for (int i8 = 0; i8 < i7; i8++) {
            if (this.f15113c[i8] == fFloatValue) {
                return i8;
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i7) {
        aJ();
        i(i7);
        float[] fArr = this.f15113c;
        float f7 = fArr[i7];
        int i8 = this.f15112b;
        if (i7 < i8 - 1) {
            System.arraycopy(fArr, i7 + 1, fArr, i7, (i8 - i7) - 1);
        }
        this.f15112b--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f7);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i7, int i8) {
        aJ();
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f15113c;
        System.arraycopy(fArr, i8, fArr, i7, this.f15112b - i8);
        this.f15112b -= i8 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i7, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        aJ();
        i(i7);
        float[] fArr = this.f15113c;
        float f7 = fArr[i7];
        fArr[i7] = fFloatValue;
        return Float.valueOf(f7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15112b;
    }

    private ay(float[] fArr, int i7, boolean z6) {
        super(z6);
        this.f15113c = fArr;
        this.f15112b = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        g(((Float) obj).floatValue());
        return true;
    }
}
