package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class jn extends nj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Iterator f40086a;

    public jn(Iterator it) {
        this.f40086a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f40086a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return jy.j((Map.Entry) this.f40086a.next());
    }
}
