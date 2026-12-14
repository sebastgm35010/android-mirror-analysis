package com.google.android.libraries.navigation.internal.adh;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class cg implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator f15168a;

    public cg(Iterator it) {
        this.f15168a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15168a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f15168a.next();
        return entry.getValue() instanceof ch ? new cf(entry) : entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f15168a.remove();
    }
}
