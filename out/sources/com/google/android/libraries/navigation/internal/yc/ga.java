package com.google.android.libraries.navigation.internal.yc;

import java.util.AbstractMap;

/* JADX INFO: loaded from: classes4.dex */
final class ga extends er {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ gb f39922a;

    public ga(gb gbVar) {
        this.f39922a = gbVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i7) {
        return new AbstractMap.SimpleImmutableEntry(this.f39922a.f39923a.f39930c.f40167d.get(i7), this.f39922a.f39923a.f39931d.get(i7));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f39922a.f39923a.size();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.er, com.google.android.libraries.navigation.internal.yc.eg
    public Object writeReplace() {
        return super.writeReplace();
    }
}
