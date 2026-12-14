package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class fi extends nj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f39892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f39893b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Iterator f39894c = gs.f39951a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ fo f39895d;

    public fi(fo foVar) {
        this.f39895d = foVar;
        this.f39892a = foVar.map.entrySet().listIterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f39894c.hasNext() || this.f39892a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (!this.f39894c.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f39892a.next();
            this.f39893b = entry.getKey();
            this.f39894c = ((eg) entry.getValue()).listIterator();
        }
        Object obj = this.f39893b;
        Objects.requireNonNull(obj);
        return new eh(obj, this.f39894c.next());
    }
}
