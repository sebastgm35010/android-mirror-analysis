package com.google.android.libraries.geo.navcore.decoration.impl;

import com.google.android.libraries.navigation.internal.abf.r;
import com.google.android.libraries.navigation.internal.abf.t;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f5209a;

    public b(h hVar) {
        this.f5209a = hVar;
    }

    public final void a(r rVar) {
        c cVar = (c) d.f5210a.q();
        if (!cVar.f15117b.G()) {
            cVar.x();
        }
        h hVar = this.f5209a;
        d dVar = (d) cVar.f15117b;
        rVar.getClass();
        dVar.f5213c = rVar;
        dVar.f5212b = 2;
        hVar.c((d) cVar.v());
    }

    public final void b(t tVar) {
        c cVar = (c) d.f5210a.q();
        if (!cVar.f15117b.G()) {
            cVar.x();
        }
        h hVar = this.f5209a;
        d dVar = (d) cVar.f15117b;
        tVar.getClass();
        dVar.f5213c = tVar;
        dVar.f5212b = 1;
        hVar.c((d) cVar.v());
    }
}
