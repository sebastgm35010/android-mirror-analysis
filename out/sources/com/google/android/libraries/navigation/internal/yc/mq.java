package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class mq implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Iterator f40189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ms f40190b;

    public mq(ms msVar, Iterator it) {
        this.f40189a = it;
        this.f40190b = msVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f40189a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return new mr((Map.Entry) this.f40189a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f40189a.remove();
        this.f40190b.b();
    }
}
