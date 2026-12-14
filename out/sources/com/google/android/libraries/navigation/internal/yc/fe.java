package com.google.android.libraries.navigation.internal.yc;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class fe extends nj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final nj f39887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ fh f39888b;

    public fe(fh fhVar) {
        this.f39888b = fhVar;
        this.f39887a = fhVar.f39891a.entrySet().listIterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f39887a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return ((Map.Entry) this.f39887a.next()).getValue();
    }
}
