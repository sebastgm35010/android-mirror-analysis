package com.google.android.libraries.navigation.internal.za;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.mapbox.search.result.SearchAddress;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends AbstractList implements RandomAccess, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int[] f42219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f42220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f42221c;

    public h(int[] iArr, int i7, int i8) {
        this.f42219a = iArr;
        this.f42220b = i7;
        this.f42221c = i8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return (obj instanceof Integer) && i.c(this.f42219a, ((Integer) obj).intValue(), this.f42220b, this.f42221c) != -1;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return super.equals(obj);
        }
        h hVar = (h) obj;
        int size = size();
        if (hVar.size() != size) {
            return false;
        }
        for (int i7 = 0; i7 < size; i7++) {
            if (this.f42219a[this.f42220b + i7] != hVar.f42219a[hVar.f42220b + i7]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i7) {
        ar.p(i7, size());
        return Integer.valueOf(this.f42219a[this.f42220b + i7]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i7 = 1;
        for (int i8 = this.f42220b; i8 < this.f42221c; i8++) {
            i7 = (i7 * 31) + this.f42219a[i8];
        }
        return i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int iC;
        if (!(obj instanceof Integer) || (iC = i.c(this.f42219a, ((Integer) obj).intValue(), this.f42220b, this.f42221c)) < 0) {
            return -1;
        }
        return iC - this.f42220b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj instanceof Integer) {
            int[] iArr = this.f42219a;
            int iIntValue = ((Integer) obj).intValue();
            int i7 = this.f42220b;
            int i8 = this.f42221c - 1;
            while (i8 >= i7) {
                if (iArr[i8] != iIntValue) {
                    i8--;
                } else if (i8 >= 0) {
                    return i8 - this.f42220b;
                }
            }
            i8 = -1;
            if (i8 >= 0) {
                return i8 - this.f42220b;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i7, Object obj) {
        Integer num = (Integer) obj;
        ar.p(i7, size());
        int i8 = this.f42219a[this.f42220b + i7];
        ar.q(num);
        this.f42219a[this.f42220b + i7] = num.intValue();
        return Integer.valueOf(i8);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f42221c - this.f42220b;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i7, int i8) {
        ar.j(i7, i8, size());
        if (i7 == i8) {
            return Collections.emptyList();
        }
        int[] iArr = this.f42219a;
        int i9 = this.f42220b;
        return new h(iArr, i9 + i7, i8 + i9);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder(size() * 5);
        sb.append('[');
        sb.append(this.f42219a[this.f42220b]);
        int i7 = this.f42220b;
        while (true) {
            i7++;
            if (i7 >= this.f42221c) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(SearchAddress.SEPARATOR);
            sb.append(this.f42219a[i7]);
        }
    }
}
