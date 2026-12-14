package com.google.android.libraries.navigation.internal.yc;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class lv extends er {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient Object[] f40152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f40153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient int f40154c;

    public lv(Object[] objArr, int i7, int i8) {
        this.f40152a = objArr;
        this.f40153b = i7;
        this.f40154c = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.p(i7, this.f40154c);
        Object obj = this.f40152a[i7 + i7 + this.f40153b];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f40154c;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.er, com.google.android.libraries.navigation.internal.yc.eg
    public Object writeReplace() {
        return super.writeReplace();
    }
}
