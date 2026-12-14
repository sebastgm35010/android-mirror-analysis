package com.google.android.libraries.navigation.internal.qd;

import com.google.android.libraries.navigation.internal.ps.cj;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
class ch implements com.google.android.libraries.navigation.internal.qe.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f33524a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.qd.ch");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.b f33525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.qe.j f33526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f33527d = false;

    public ch(com.google.android.libraries.navigation.internal.kc.b bVar, com.google.android.libraries.navigation.internal.qe.j jVar, boolean z6) {
        this.f33525b = bVar;
        this.f33526c = jVar;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.e
    public final com.google.android.libraries.navigation.internal.ps.ce a(com.google.android.libraries.navigation.internal.dv.s sVar, com.google.android.libraries.navigation.internal.acg.an anVar, com.google.android.libraries.navigation.internal.ps.bx bxVar, byte[] bArr, boolean z6, com.google.android.libraries.geo.mapcore.api.model.az azVar) throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.ps.ce ceVarK = cj.k(sVar, anVar, bxVar, bArr, z6, this.f33525b, azVar, this.f33526c.d());
            ((com.google.android.libraries.navigation.internal.ye.h) f33524a.d(((com.google.android.libraries.navigation.internal.ps.q) ceVarK).f32766a == com.google.android.libraries.navigation.internal.ps.cd.SUCCESS ? Level.FINE : Level.WARNING).F(1144)).y("Disk vector tile unpack result for tile type %s and coords %s - %s", anVar.name(), bxVar, ((com.google.android.libraries.navigation.internal.ps.q) ceVarK).f32766a);
            return ceVarK;
        } catch (RuntimeException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1145)).s("Unexpected exception unpacking disk vector tile at coords %s", bxVar);
            return new com.google.android.libraries.navigation.internal.ps.q(com.google.android.libraries.navigation.internal.ps.cd.UNEXPECTED_EXCEPTION, com.google.android.libraries.navigation.internal.ya.a.f39427a);
        }
    }
}
