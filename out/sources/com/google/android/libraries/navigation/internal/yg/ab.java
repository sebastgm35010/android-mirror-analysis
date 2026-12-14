package com.google.android.libraries.navigation.internal.yg;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class ab implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ac f40309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ye.ac f40310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f40312d;

    public ab(ac acVar, com.google.android.libraries.navigation.internal.ye.ac acVar2, int i7) {
        this.f40309a = acVar;
        this.f40310b = acVar2;
        int i8 = i7 & 31;
        this.f40311c = i8;
        this.f40312d = i7 >>> (i8 + 5);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f40311c >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i7;
        Object objC = this.f40310b.c(this.f40309a.f(this.f40311c));
        int i8 = this.f40312d;
        if (i8 != 0) {
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i8) + 1;
            this.f40312d = i8 >>> iNumberOfTrailingZeros;
            i7 = this.f40311c + iNumberOfTrailingZeros;
        } else {
            i7 = -1;
        }
        this.f40311c = i7;
        return objC;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
