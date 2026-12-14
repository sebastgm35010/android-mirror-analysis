package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public final class hl extends AbstractList implements Serializable, RandomAccess {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f40003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f40004b;

    public hl(Object obj, Object[] objArr) {
        this.f40003a = obj;
        this.f40004b = objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.p(i7, size());
        return i7 == 0 ? this.f40003a : this.f40004b[i7 - 1];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int length = this.f40004b.length;
        return com.google.android.libraries.navigation.internal.yy.e.b(3, 1);
    }
}
