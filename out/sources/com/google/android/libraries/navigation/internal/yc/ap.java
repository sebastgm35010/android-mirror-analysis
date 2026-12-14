package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
class ap extends kt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ aq f39739a;

    public ap(aq aqVar) {
        this.f39739a = aqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.kt
    public kq a() {
        return this.f39739a;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return this.f39739a.f();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f39739a.c();
    }
}
