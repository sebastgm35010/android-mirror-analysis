package com.google.android.libraries.navigation.internal.yc;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class ls extends er {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ lt f40145a;

    public ls(lt ltVar) {
        this.f40145a = ltVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.p(i7, this.f40145a.f40148c);
        int i8 = i7 + i7;
        Object obj = this.f40145a.f40146a[i8];
        Objects.requireNonNull(obj);
        Object obj2 = this.f40145a.f40146a[i8 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f40145a.f40148c;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.er, com.google.android.libraries.navigation.internal.yc.eg
    public Object writeReplace() {
        return super.writeReplace();
    }
}
