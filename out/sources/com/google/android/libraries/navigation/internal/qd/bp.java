package com.google.android.libraries.navigation.internal.qd;

import java.io.IOException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public class bp implements com.google.android.libraries.navigation.internal.qe.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f33448a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.qd.bp");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bq f33449b;

    public bp(bq bqVar) {
        this.f33449b = bqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.f
    public final com.google.android.libraries.navigation.internal.ps.ce a(com.google.android.libraries.navigation.internal.dv.s sVar, com.google.android.libraries.navigation.internal.acg.an anVar, com.google.android.libraries.navigation.internal.ps.bx bxVar, byte[] bArr, com.google.android.libraries.geo.mapcore.api.model.az azVar) {
        com.google.android.libraries.navigation.internal.ps.ce qVar;
        try {
            try {
                qVar = com.google.android.libraries.navigation.internal.ps.ce.c(new com.google.android.libraries.navigation.internal.ps.ac(sVar, anVar, bxVar, bArr, azVar, bArr.length), com.google.android.libraries.navigation.internal.ps.cd.SUCCESS);
            } catch (IOException unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1137)).s("Error unpacking images tile at coords %s", bxVar);
                qVar = new com.google.android.libraries.navigation.internal.ps.q(com.google.android.libraries.navigation.internal.ps.cd.IO_ERROR, com.google.android.libraries.navigation.internal.ya.a.f39427a);
            }
            ((com.google.android.libraries.navigation.internal.ye.h) f33448a.d(((com.google.android.libraries.navigation.internal.ps.q) qVar).f32766a == com.google.android.libraries.navigation.internal.ps.cd.SUCCESS ? Level.FINE : Level.WARNING).F(1135)).y("Network image tile unpack result for tile type %s and coords %s - %s", anVar.name(), bxVar, qVar);
            return qVar;
        } catch (RuntimeException unused2) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1136)).s("Unexpected exception unpacking disk image tile at coords %s", bxVar);
            return new com.google.android.libraries.navigation.internal.ps.q(com.google.android.libraries.navigation.internal.ps.cd.UNEXPECTED_EXCEPTION, com.google.android.libraries.navigation.internal.ya.a.f39427a);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.qe.f
    public final boolean b(byte[] bArr) throws IOException {
        return true;
    }
}
