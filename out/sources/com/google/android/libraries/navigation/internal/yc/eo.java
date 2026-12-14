package com.google.android.libraries.navigation.internal.yc;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class eo extends er {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient er f39862a;

    public eo(er erVar) {
        this.f39862a = erVar;
    }

    private final int y(int i7) {
        return (size() - 1) - i7;
    }

    private final int z(int i7) {
        return size() - i7;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.er, com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f39862a.contains(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final boolean f() {
        return this.f39862a.f();
    }

    @Override // java.util.List
    public final Object get(int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.p(i7, size());
        return this.f39862a.get(y(i7));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.er
    public final er h() {
        return this.f39862a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.er
    /* JADX INFO: renamed from: i */
    public final er subList(int i7, int i8) {
        com.google.android.libraries.navigation.internal.ya.ar.j(i7, i8, size());
        return this.f39862a.subList(z(i8), z(i7)).h();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.er, java.util.List
    public final int indexOf(Object obj) {
        int iLastIndexOf = this.f39862a.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return y(iLastIndexOf);
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.er, java.util.List
    public final int lastIndexOf(Object obj) {
        int iIndexOf = this.f39862a.indexOf(obj);
        if (iIndexOf >= 0) {
            return y(iIndexOf);
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f39862a.size();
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
