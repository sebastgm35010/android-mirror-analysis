package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class n implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f40202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Collection f40203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ o f40204c;

    public n(o oVar) {
        this.f40204c = oVar;
        this.f40202a = oVar.f40217a.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f40202a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f40202a.next();
        this.f40203b = (Collection) entry.getValue();
        return this.f40204c.a(entry);
    }

    @Override // java.util.Iterator
    public final void remove() {
        com.google.android.libraries.navigation.internal.ya.ar.l(this.f40203b != null, "no calls to next() since the last call to remove()");
        this.f40202a.remove();
        this.f40204c.f40218b.f39723b -= this.f40203b.size();
        this.f40203b.clear();
        this.f40203b = null;
    }
}
