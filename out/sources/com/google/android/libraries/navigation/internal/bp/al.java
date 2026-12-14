package com.google.android.libraries.navigation.internal.bp;

import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.fe;
import com.google.android.libraries.navigation.internal.aco.ff;

/* JADX INFO: loaded from: classes4.dex */
public final class al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ap f20606a;

    public al(ap apVar) {
        this.f20606a = apVar;
    }

    public final void a(ej ejVar, com.google.android.libraries.navigation.internal.ya.an anVar) {
        fe feVar = (ejVar.f13731c == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13833k;
        if (feVar == null) {
            feVar = fe.f13816a;
        }
        com.google.android.libraries.navigation.internal.on.d dVarC = com.google.android.libraries.navigation.internal.on.d.c(ejVar, com.google.android.libraries.geo.mapcore.api.model.ak.k(feVar.f13819c == 1 ? (com.google.android.libraries.navigation.internal.aco.ab) feVar.f13820d : com.google.android.libraries.navigation.internal.aco.ab.f13331a), anVar);
        if (dVarC != null) {
            this.f20606a.f20613c.g(new com.google.android.libraries.navigation.internal.oq.x(dVarC));
        }
    }
}
