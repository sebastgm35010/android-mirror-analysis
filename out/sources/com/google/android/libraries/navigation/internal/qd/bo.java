package com.google.android.libraries.navigation.internal.qd;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
class bo implements com.google.android.libraries.navigation.internal.qe.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f33446a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.qd.bo");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bq f33447b;

    public bo(bq bqVar) {
        this.f33447b = bqVar;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00f1  */
    @Override // com.google.android.libraries.navigation.internal.qe.e
    public final com.google.android.libraries.navigation.internal.ps.ce a(com.google.android.libraries.navigation.internal.dv.s sVar, com.google.android.libraries.navigation.internal.acg.an anVar, com.google.android.libraries.navigation.internal.ps.bx bxVar, byte[] bArr, boolean z6, com.google.android.libraries.geo.mapcore.api.model.az azVar) {
        com.google.android.libraries.navigation.internal.ps.ce qVar;
        byte[] bArr2;
        com.google.android.libraries.navigation.internal.ps.ac acVar;
        try {
            if (!z6) {
                ((com.google.android.libraries.navigation.internal.ye.h) f33446a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1134)).s("unpacking uncompressed tiles not supported for %s tile type", anVar.name());
                anVar.name();
                return new com.google.android.libraries.navigation.internal.ps.q(com.google.android.libraries.navigation.internal.ps.cd.UNSUPPORTED_FORMAT, com.google.android.libraries.navigation.internal.ya.a.f39427a);
            }
            try {
                int length = bArr.length;
                if (length == 0) {
                    acVar = new com.google.android.libraries.navigation.internal.ps.ac(sVar, anVar, bxVar, bArr, azVar, 0);
                } else {
                    if (bArr[0] == com.google.android.libraries.geo.mapcore.api.model.w.f3773a[0]) {
                        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
                        if (dataInputStream.readInt() == 1146241364) {
                            int iA = com.google.android.libraries.navigation.internal.hp.t.a(dataInputStream);
                            if (iA != 7 && iA != 8) {
                                throw new IOException(com.google.android.libraries.navigation.internal.b.b.j(iA, "Version mismatch: 7 or 8 expected, ", " found"));
                            }
                            com.google.android.libraries.navigation.internal.ps.bx bxVar2 = new com.google.android.libraries.navigation.internal.ps.bx(com.google.android.libraries.navigation.internal.hp.t.a(dataInputStream), com.google.android.libraries.navigation.internal.hp.t.a(dataInputStream), com.google.android.libraries.navigation.internal.hp.t.a(dataInputStream));
                            if (bxVar2.f32586b != bxVar.f32586b || bxVar2.f32587c != bxVar.f32587c || bxVar2.f32585a != bxVar.f32585a) {
                                throw new IOException("Expected tile coords: " + String.valueOf(bxVar) + " but received " + bxVar2.toString());
                            }
                            com.google.android.libraries.navigation.internal.hp.t.a(dataInputStream);
                            int iA2 = com.google.android.libraries.navigation.internal.hp.t.a(dataInputStream);
                            int iA3 = com.google.android.libraries.navigation.internal.hp.t.a(dataInputStream);
                            int iA4 = com.google.android.libraries.navigation.internal.hp.t.a(dataInputStream);
                            if (iA2 < 0 || iA3 < 0) {
                                throw new IOException(com.google.android.libraries.navigation.internal.b.b.l(iA3, iA2, "The tile image dimensions were invalid (width=", ", height="));
                            }
                            if (iA4 < 0) {
                                throw new IOException(com.google.android.libraries.navigation.internal.b.b.j(iA4, "The tile image size of ", " is not valid"));
                            }
                            byte[] bArr3 = new byte[iA4];
                            dataInputStream.readFully(bArr3);
                            bArr2 = bArr3;
                        } else {
                            bArr2 = bArr;
                        }
                    } else {
                        bArr2 = bArr;
                    }
                    acVar = new com.google.android.libraries.navigation.internal.ps.ac(sVar, anVar, bxVar, bArr2, azVar, length);
                }
                qVar = com.google.android.libraries.navigation.internal.ps.ce.c(acVar, com.google.android.libraries.navigation.internal.ps.cd.SUCCESS);
            } catch (IOException unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1130)).p("Error unpacking image tile");
                qVar = new com.google.android.libraries.navigation.internal.ps.q(com.google.android.libraries.navigation.internal.ps.cd.IO_ERROR, com.google.android.libraries.navigation.internal.ya.a.f39427a);
            }
            ((com.google.android.libraries.navigation.internal.ye.h) f33446a.d(((com.google.android.libraries.navigation.internal.ps.q) qVar).f32766a == com.google.android.libraries.navigation.internal.ps.cd.SUCCESS ? Level.FINE : Level.WARNING).F(1131)).y("Disk vector tile unpack result for tile type %s and coords %s - %s", anVar.name(), bxVar, ((com.google.android.libraries.navigation.internal.ps.q) qVar).f32766a);
            return qVar;
        } catch (RuntimeException unused2) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1132)).s("Unexpected exception unpacking disk image tile at coords %s", bxVar);
            return new com.google.android.libraries.navigation.internal.ps.q(com.google.android.libraries.navigation.internal.ps.cd.UNEXPECTED_EXCEPTION, com.google.android.libraries.navigation.internal.ya.a.f39427a);
        }
    }
}
