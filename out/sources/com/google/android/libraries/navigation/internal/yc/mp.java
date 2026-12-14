package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class mp implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f40185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Map.Entry f40186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Iterator f40187c = gu.INSTANCE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ mx f40188d;

    public mp(mx mxVar) {
        this.f40188d = mxVar;
        this.f40185a = mxVar.f40199a.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f40185a.hasNext() || this.f40187c.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (!this.f40187c.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f40185a.next();
            this.f40186b = entry;
            this.f40187c = ((Map) entry.getValue()).entrySet().iterator();
        }
        Objects.requireNonNull(this.f40186b);
        Map.Entry entry2 = (Map.Entry) this.f40187c.next();
        return new nb(this.f40186b.getKey(), entry2.getKey(), entry2.getValue());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f40187c.remove();
        Map.Entry entry = this.f40186b;
        Objects.requireNonNull(entry);
        if (((Map) entry.getValue()).isEmpty()) {
            this.f40185a.remove();
            this.f40186b = null;
        }
    }
}
