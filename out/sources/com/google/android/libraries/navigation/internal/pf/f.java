package com.google.android.libraries.navigation.internal.pf;

import com.google.android.libraries.navigation.internal.ace.hc;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.yc.eg f31799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ g f31800b;

    public f(g gVar, com.google.android.libraries.navigation.internal.yc.eg egVar) {
        this.f31800b = gVar;
        this.f31799a = egVar;
    }

    final int a(hc hcVar) {
        return this.f31800b.f31801a.o(hcVar);
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new e(this);
    }
}
