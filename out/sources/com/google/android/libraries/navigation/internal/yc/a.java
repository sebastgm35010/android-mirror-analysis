package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class a implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Map.Entry f39715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Iterator f39716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ g f39717c;

    public a(g gVar, Iterator it) {
        this.f39716b = it;
        this.f39717c = gVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f39716b.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f39716b.next();
        this.f39715a = entry;
        return new b(this.f39717c, entry);
    }

    @Override // java.util.Iterator
    public final void remove() {
        Map.Entry entry = this.f39715a;
        if (entry == null) {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
        Iterator it = this.f39716b;
        Object value = entry.getValue();
        it.remove();
        this.f39717c.h(value);
        this.f39715a = null;
    }
}
