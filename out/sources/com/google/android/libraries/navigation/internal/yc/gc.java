package com.google.android.libraries.navigation.internal.yc;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class gc extends ev {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient Object[] f39924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient Object[] f39925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Comparator f39926f;

    public gc(Comparator comparator) {
        com.google.android.libraries.navigation.internal.ya.ar.q(comparator);
        this.f39926f = comparator;
        this.f39924d = new Object[4];
        this.f39925e = new Object[4];
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ev
    public final /* synthetic */ ev a(Iterable iterable) {
        super.a(iterable);
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ev
    public final /* bridge */ /* synthetic */ ez d() {
        int i7 = this.f39873b;
        if (i7 == 0) {
            return ge.a(this.f39926f);
        }
        if (i7 == 1) {
            Comparator comparator = this.f39926f;
            Object obj = this.f39924d[0];
            Objects.requireNonNull(obj);
            Object obj2 = this.f39925e[0];
            Objects.requireNonNull(obj2);
            return ge.r(comparator, obj, obj2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f39924d, i7);
        Arrays.sort(objArrCopyOf, this.f39926f);
        Object[] objArr = new Object[this.f39873b];
        for (int i8 = 0; i8 < this.f39873b; i8++) {
            if (i8 > 0) {
                int i9 = i8 - 1;
                if (this.f39926f.compare(objArrCopyOf[i9], objArrCopyOf[i8]) == 0) {
                    throw new IllegalArgumentException("keys required to be distinct but compared as equal: " + String.valueOf(objArrCopyOf[i9]) + " and " + String.valueOf(objArrCopyOf[i8]));
                }
            }
            Object obj3 = this.f39924d[i8];
            Objects.requireNonNull(obj3);
            int iBinarySearch = Arrays.binarySearch(objArrCopyOf, obj3, this.f39926f);
            Object obj4 = this.f39925e[i8];
            Objects.requireNonNull(obj4);
            objArr[iBinarySearch] = obj4;
        }
        return new ge(new ly(er.k(objArrCopyOf), this.f39926f), er.k(objArr));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ev
    public final /* bridge */ /* synthetic */ void e(Object obj, Object obj2) {
        int i7 = this.f39873b + 1;
        int length = this.f39924d.length;
        if (i7 > length) {
            int iF = ef.f(length, i7);
            this.f39924d = Arrays.copyOf(this.f39924d, iF);
            this.f39925e = Arrays.copyOf(this.f39925e, iF);
        }
        bo.a(obj, obj2);
        Object[] objArr = this.f39924d;
        int i8 = this.f39873b;
        objArr[i8] = obj;
        this.f39925e[i8] = obj2;
        this.f39873b = i8 + 1;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ev
    public final /* synthetic */ void f(Map.Entry entry) {
        super.f(entry);
    }
}
