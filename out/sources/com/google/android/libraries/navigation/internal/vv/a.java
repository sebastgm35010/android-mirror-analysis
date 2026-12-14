package com.google.android.libraries.navigation.internal.vv;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
final class a implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f38081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f38082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f38083c;

    public a(c cVar) {
        this.f38082b = cVar;
        this.f38081a = cVar.f38088b;
        this.f38083c = cVar.f38089c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f38083c != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        b bVar = this.f38083c;
        if (bVar == null) {
            throw new NoSuchElementException();
        }
        c cVar = this.f38082b;
        if (cVar.f38088b != this.f38081a) {
            throw new ConcurrentModificationException();
        }
        Object obj = bVar.f38084a;
        this.f38083c = bVar.f38085b;
        return obj;
    }
}
