package com.google.android.libraries.navigation.internal.pt;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class t implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final af f32918a;

    public t(af afVar) {
        this.f32918a = afVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.o
    public final float a(com.google.android.libraries.navigation.internal.ny.f fVar, q qVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.navigation.internal.ace.b bVar) {
        n nVar = qVar.f32911f;
        Map map = nVar.f32901d;
        af afVar = this.f32918a;
        return (!map.containsKey(afVar) || ((Integer) nVar.f32901d.get(afVar)).intValue() <= 0) ? 0.0f : 1.0f;
    }
}
