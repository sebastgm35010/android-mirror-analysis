package com.google.android.libraries.navigation.internal.yj;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f40437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ j f40438b;

    public i(j jVar, int i7) {
        this.f40438b = jVar;
        this.f40437a = i7;
    }

    final int a() {
        return this.f40438b.f40441c[this.f40437a + 1];
    }

    final int b() {
        int i7 = this.f40437a;
        if (i7 == -1) {
            return 0;
        }
        return this.f40438b.f40441c[i7];
    }

    final Object c(int i7) {
        return this.f40438b.f40440b[b() + i7];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return Arrays.binarySearch(this.f40438b.f40440b, b(), a(), obj, this.f40437a == -1 ? j.f40439a : l.f40450a) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new h(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return a() - b();
    }
}
