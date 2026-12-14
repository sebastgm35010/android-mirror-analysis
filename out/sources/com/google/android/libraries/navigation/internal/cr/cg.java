package com.google.android.libraries.navigation.internal.cr;

import com.google.android.libraries.navigation.internal.ace.ev;
import com.google.android.libraries.navigation.internal.aco.ik;

/* JADX INFO: loaded from: classes4.dex */
public final class cg implements bh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cd f21776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.au f21777b;

    public cg(com.google.android.libraries.navigation.internal.nu.au auVar, cd cdVar) {
        this.f21777b = auVar;
        this.f21776a = cdVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bh
    public final com.google.android.libraries.navigation.internal.nu.an a(bg bgVar) {
        f fVar = (f) bgVar;
        ik ikVar = (ik) fVar.f21810a.f();
        com.google.android.libraries.navigation.internal.ya.ar.q(ikVar);
        ev evVar = fVar.f21811b;
        com.google.android.libraries.navigation.internal.ya.ar.q(evVar);
        return evVar != ev.LEGEND_STYLE_UNDEFINED ? this.f21777b.f(ev.LEGEND_STYLE_PRIMARY_ROUTE_CONSUMED_JAMCIDENT) : this.f21776a.c(ikVar);
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bh
    public final com.google.android.libraries.navigation.internal.nu.an b(bg bgVar, boolean z6, boolean z7) {
        f fVar = (f) bgVar;
        ik ikVar = (ik) fVar.f21810a.f();
        com.google.android.libraries.navigation.internal.ya.ar.q(ikVar);
        ev evVar = fVar.f21811b;
        com.google.android.libraries.navigation.internal.ya.ar.q(evVar);
        if (evVar != ev.LEGEND_STYLE_UNDEFINED) {
            return this.f21777b.f(evVar);
        }
        if (z7) {
            return z6 ? this.f21776a.d(ikVar) : this.f21776a.e(ikVar);
        }
        return this.f21776a.f(ikVar);
    }
}
