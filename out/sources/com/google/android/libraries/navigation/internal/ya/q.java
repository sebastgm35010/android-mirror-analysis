package com.google.android.libraries.navigation.internal.ya;

import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
final class q extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final s f39540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final s f39541b;

    public q(s sVar, s sVar2) {
        this.f39540a = sVar;
        this.f39541b = sVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.s
    public final boolean b(char c7) {
        return this.f39540a.b(c7) || this.f39541b.b(c7);
    }

    public final String toString() {
        s sVar = this.f39541b;
        return "CharMatcher.or(" + String.valueOf(this.f39540a) + SearchAddress.SEPARATOR + String.valueOf(sVar) + ")";
    }
}
