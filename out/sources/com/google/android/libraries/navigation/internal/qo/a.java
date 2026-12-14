package com.google.android.libraries.navigation.internal.qo;

import com.google.android.libraries.geo.mapcore.api.model.r;
import com.google.android.libraries.navigation.internal.nz.e;
import com.google.android.libraries.navigation.internal.nz.f;
import com.google.android.libraries.navigation.internal.oj.t;
import com.google.android.libraries.navigation.internal.ol.d;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f33798a;

    public a(t tVar) {
        this.f33798a = tVar;
    }

    public final e a() {
        d dVarU = this.f33798a.u();
        r rVar = dVarU.f30060i;
        com.google.android.libraries.navigation.internal.nz.d dVarF = e.f();
        dVarF.g(rVar);
        dVarF.h(dVarU.f30063l);
        dVarF.i(dVarU.f30062k);
        dVarF.e(dVarU.f30064m);
        com.google.android.libraries.navigation.internal.ol.e eVar = dVarU.f30065n;
        dVarF.f(f.c(eVar.f30069b, eVar.f30070c));
        return dVarF.j();
    }

    public final c b() {
        return new c(this.f33798a);
    }
}
