package com.google.android.libraries.navigation.internal.yc;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class lr extends er {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final er f40142a = new lr(new Object[0], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient Object[] f40143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f40144c;

    public lr(Object[] objArr, int i7) {
        this.f40143b = objArr;
        this.f40144c = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.er, com.google.android.libraries.navigation.internal.yc.eg
    public final int a(Object[] objArr, int i7) {
        System.arraycopy(this.f40143b, 0, objArr, i7, this.f40144c);
        return i7 + this.f40144c;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final int b() {
        return this.f40144c;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final int c() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final boolean f() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final Object[] g() {
        return this.f40143b;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.p(i7, this.f40144c);
        Object obj = this.f40143b[i7];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f40144c;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.er, com.google.android.libraries.navigation.internal.yc.eg
    public Object writeReplace() {
        return super.writeReplace();
    }
}
