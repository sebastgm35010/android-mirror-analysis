package com.google.android.libraries.navigation.internal.aeu;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
final class cj extends com.google.android.libraries.navigation.internal.aer.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f18639a = new AtomicReference(co.f18660e);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ co f18641c;

    public cj(co coVar, String str) {
        this.f18641c = coVar;
        com.google.android.libraries.navigation.internal.ya.ar.r(str, "authority");
        this.f18640b = str;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.e
    public final String a() {
        return this.f18640b;
    }

    final void b(com.google.android.libraries.navigation.internal.aer.ah ahVar) {
        this.f18639a.set(ahVar);
        cz czVar = co.f18659d;
    }
}
