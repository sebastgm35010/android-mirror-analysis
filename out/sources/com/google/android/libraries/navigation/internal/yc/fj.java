package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class fj extends nj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f39896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Iterator f39897b = gs.f39951a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ fo f39898c;

    public fj(fo foVar) {
        this.f39898c = foVar;
        this.f39896a = foVar.map.values().listIterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f39897b.hasNext() || this.f39896a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f39897b.hasNext()) {
            this.f39897b = ((eg) this.f39896a.next()).listIterator();
        }
        return this.f39897b.next();
    }
}
