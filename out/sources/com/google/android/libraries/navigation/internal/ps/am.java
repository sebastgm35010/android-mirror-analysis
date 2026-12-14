package com.google.android.libraries.navigation.internal.ps;

import java.util.AbstractList;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class am extends AbstractList implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.acf.b f32400a;

    public am(com.google.android.libraries.navigation.internal.acf.b bVar) {
        this.f32400a = bVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i7) {
        try {
            return Integer.valueOf(this.f32400a.f(i7).f11953b);
        } catch (com.google.android.libraries.navigation.internal.adh.cc unused) {
            return -1;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32400a.d();
    }
}
