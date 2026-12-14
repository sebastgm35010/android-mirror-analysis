package com.google.android.libraries.navigation.internal.yz;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class d implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Iterator f42156a;

    public d(Iterator it) {
        this.f42156a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f42156a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (Collection) ((Map.Entry) this.f42156a.next()).getValue();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f42156a.remove();
    }
}
