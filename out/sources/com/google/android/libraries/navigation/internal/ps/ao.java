package com.google.android.libraries.navigation.internal.ps;

import java.util.AbstractList;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class ao extends AbstractList implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.acf.c f32414a;

    public ao(com.google.android.libraries.navigation.internal.acf.c cVar) {
        this.f32414a = cVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i7) {
        return Long.valueOf(this.f32414a.e(i7));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32414a.a();
    }
}
