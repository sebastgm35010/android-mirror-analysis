package com.google.android.libraries.navigation.internal.adh;

import java.util.AbstractList;

/* JADX INFO: loaded from: classes4.dex */
public final class bs extends AbstractList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bq f15130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final br f15131b;

    public bs(bq bqVar, br brVar) {
        this.f15130a = bqVar;
        this.f15131b = brVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i7) {
        return this.f15131b.a(this.f15130a.d(i7));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15130a.size();
    }
}
