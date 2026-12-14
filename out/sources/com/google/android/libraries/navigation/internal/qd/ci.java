package com.google.android.libraries.navigation.internal.qd;

import com.google.android.libraries.navigation.internal.ps.cj;
import java.io.IOException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
class ci implements com.google.android.libraries.navigation.internal.qe.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f33528a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.qd.ci");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.b f33529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f33530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.qe.j f33531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f33532e = false;

    public ci(com.google.android.libraries.navigation.internal.kc.b bVar, com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.qe.j jVar, boolean z6) {
        this.f33529b = bVar;
        this.f33530c = aVar;
        this.f33531d = jVar;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.f
    public final com.google.android.libraries.navigation.internal.ps.ce a(com.google.android.libraries.navigation.internal.dv.s sVar, com.google.android.libraries.navigation.internal.acg.an anVar, com.google.android.libraries.navigation.internal.ps.bx bxVar, byte[] bArr, com.google.android.libraries.geo.mapcore.api.model.az azVar) throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.ps.ce ceVarK = cj.k(sVar, anVar, bxVar, bArr, true, this.f33529b, azVar, this.f33531d.d());
            ((com.google.android.libraries.navigation.internal.ye.h) f33528a.d(((com.google.android.libraries.navigation.internal.ps.q) ceVarK).f32766a == com.google.android.libraries.navigation.internal.ps.cd.SUCCESS ? Level.FINE : Level.WARNING).F(1146)).y("Network vector tile unpack result for tile type %s and coords %s - %s", anVar.name(), bxVar, ceVarK);
            return ceVarK;
        } catch (RuntimeException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1147)).s("Unexpected exception unpacking network vector tile at coords %s", bxVar);
            return new com.google.android.libraries.navigation.internal.ps.q(com.google.android.libraries.navigation.internal.ps.cd.UNEXPECTED_EXCEPTION, com.google.android.libraries.navigation.internal.ya.a.f39427a);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.qe.f
    public final boolean b(byte[] bArr) throws IOException {
        return com.google.android.libraries.navigation.internal.ps.cb.e(cj.g(bArr), ((com.google.android.libraries.navigation.internal.nv.h) ((com.google.android.libraries.navigation.internal.nv.p) this.f33530c.a()).e()).f29639a);
    }
}
