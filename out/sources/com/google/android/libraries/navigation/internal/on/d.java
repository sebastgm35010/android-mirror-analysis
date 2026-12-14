package com.google.android.libraries.navigation.internal.on;

import com.google.android.libraries.geo.mapcore.api.model.ak;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.aco.ah;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.jp.e;
import com.google.android.libraries.navigation.internal.ya.an;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.sx.d f30112a;

    public d(z zVar, com.google.android.libraries.navigation.internal.sx.d dVar, e eVar) {
        super(((com.google.android.libraries.navigation.internal.sx.b) dVar).f36217b, zVar);
        this.f30112a = dVar;
    }

    public static d c(ej ejVar, ak akVar, an anVar) {
        ah ahVar = ejVar.f13751w;
        if (ahVar == null) {
            ahVar = ah.f13348a;
        }
        if (ahVar.f13353e.size() == 0) {
            return null;
        }
        z zVar = new z();
        akVar.g(0.5f, zVar);
        return new d(zVar, com.google.android.libraries.navigation.internal.sx.d.G(ejVar), (e) anVar.f());
    }
}
