package com.google.android.libraries.navigation.internal.pt;

import com.google.android.libraries.geo.mapcore.api.model.bg;
import com.google.android.libraries.navigation.internal.yc.ez;

/* JADX INFO: loaded from: classes4.dex */
public final class ay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ez f32854a;

    public ay(ez ezVar) {
        this.f32854a = ezVar;
    }

    public final com.google.android.libraries.navigation.internal.ny.j a(com.google.android.libraries.navigation.internal.qo.c cVar, com.google.android.libraries.navigation.internal.ny.f fVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.navigation.internal.ace.b bVar) {
        com.google.android.libraries.navigation.internal.ny.j jVar;
        bg bgVarF;
        com.google.android.libraries.navigation.internal.ny.i iVar = (com.google.android.libraries.navigation.internal.ny.i) this.f32854a.get(fVar);
        if (iVar == null || (jVar = (com.google.android.libraries.navigation.internal.ny.j) iVar.b().get(bVar)) == null || (bgVarF = cVar.f(zVar)) == null) {
            return null;
        }
        float f7 = bgVarF.f3713b;
        float f8 = bgVarF.f3714c;
        return new com.google.android.libraries.navigation.internal.ny.d(jVar.b() + f7, jVar.d() + f8, jVar.c() + f7, jVar.a() + f8);
    }
}
