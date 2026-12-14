package com.google.android.libraries.navigation.internal.yc;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class eq extends er {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final transient int f39864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient int f39865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ er f39866c;

    public eq(er erVar, int i7, int i8) {
        this.f39866c = erVar;
        this.f39864a = i7;
        this.f39865b = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final int b() {
        return this.f39866c.c() + this.f39864a + this.f39865b;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final int c() {
        return this.f39866c.c() + this.f39864a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final boolean f() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final Object[] g() {
        return this.f39866c.g();
    }

    @Override // java.util.List
    public final Object get(int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.p(i7, this.f39865b);
        return this.f39866c.get(i7 + this.f39864a);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.er
    /* JADX INFO: renamed from: i */
    public final er subList(int i7, int i8) {
        com.google.android.libraries.navigation.internal.ya.ar.j(i7, i8, this.f39865b);
        int i9 = this.f39864a;
        return this.f39866c.subList(i7 + i9, i8 + i9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f39865b;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.er, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i7, int i8) {
        return subList(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.er, com.google.android.libraries.navigation.internal.yc.eg
    public Object writeReplace() {
        return super.writeReplace();
    }
}
