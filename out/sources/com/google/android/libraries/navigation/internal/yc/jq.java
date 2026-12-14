package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class jq extends jp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ jr f40088a;

    public jq(jr jrVar) {
        this.f40088a = jrVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jp
    public final Map a() {
        return this.f40088a;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return this.f40088a.a();
    }
}
