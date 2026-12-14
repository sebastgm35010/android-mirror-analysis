package com.google.android.libraries.navigation.internal.adh;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public final class dj extends f implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dj f15216a = new dj(new Object[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f15217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15218c;

    dj() {
        this(new Object[10], 0, true);
    }

    private final String d(int i7) {
        return "Index:" + i7 + ", Size:" + this.f15218c;
    }

    private final void f(int i7) {
        if (i7 < 0 || i7 >= this.f15218c) {
            throw new IndexOutOfBoundsException(d(i7));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.List
    public final void add(int i7, Object obj) {
        int i8;
        aJ();
        if (i7 < 0 || i7 > (i8 = this.f15218c)) {
            throw new IndexOutOfBoundsException(d(i7));
        }
        int i9 = i7 + 1;
        Object[] objArr = this.f15217b;
        if (i8 < objArr.length) {
            System.arraycopy(objArr, i7, objArr, i9, i8 - i7);
        } else {
            Object[] objArr2 = new Object[((i8 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i7);
            System.arraycopy(this.f15217b, i7, objArr2, i9, this.f15218c - i7);
            this.f15217b = objArr2;
        }
        this.f15217b[i7] = obj;
        this.f15218c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bz
    public final /* bridge */ /* synthetic */ bz e(int i7) {
        if (i7 >= this.f15218c) {
            return new dj(Arrays.copyOf(this.f15217b, i7), this.f15218c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i7) {
        f(i7);
        return this.f15217b[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.List
    public final Object remove(int i7) {
        aJ();
        f(i7);
        Object[] objArr = this.f15217b;
        Object obj = objArr[i7];
        int i8 = this.f15218c;
        if (i7 < i8 - 1) {
            System.arraycopy(objArr, i7 + 1, objArr, i7, (i8 - i7) - 1);
        }
        this.f15218c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.List
    public final Object set(int i7, Object obj) {
        aJ();
        f(i7);
        Object[] objArr = this.f15217b;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15218c;
    }

    private dj(Object[] objArr, int i7, boolean z6) {
        super(z6);
        this.f15217b = objArr;
        this.f15218c = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.f, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        aJ();
        int i7 = this.f15218c;
        Object[] objArr = this.f15217b;
        if (i7 == objArr.length) {
            this.f15217b = Arrays.copyOf(objArr, ((i7 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f15217b;
        int i8 = this.f15218c;
        this.f15218c = i8 + 1;
        objArr2[i8] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
