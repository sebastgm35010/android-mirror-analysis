package com.google.android.libraries.geo.mapcore.internal.store.diskcache;

import androidx.exifinterface.media.ExifInterface;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.aef.ls;
import com.google.android.libraries.navigation.internal.ps.an;
import com.google.android.libraries.navigation.internal.ps.bb;
import com.google.android.libraries.navigation.internal.ps.bp;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class n implements com.google.android.libraries.navigation.internal.qe.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f4265a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.geo.mapcore.internal.store.diskcache.n");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f4266b = TimeUnit.DAYS.toMillis(45);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f4267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f4268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m f4269e = new m();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ls f4270f;

    public n(g gVar, com.google.android.libraries.navigation.internal.mb.b bVar, ls lsVar) {
        this.f4267c = gVar;
        this.f4268d = bVar;
        this.f4270f = lsVar;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.c
    public final bb a(String str) throws IOException {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("SqliteDiskStyleTableCache.getCommonStyleData");
        try {
            com.google.android.libraries.navigation.internal.dv.h hVar = (com.google.android.libraries.navigation.internal.dv.h) com.google.android.libraries.navigation.internal.dv.i.f23183a.q();
            if (!hVar.f15117b.G()) {
                hVar.x();
            }
            bi biVar = hVar.f15117b;
            com.google.android.libraries.navigation.internal.dv.i iVar = (com.google.android.libraries.navigation.internal.dv.i) biVar;
            iVar.f23185b |= 2;
            iVar.f23187d = str;
            int i7 = com.google.android.libraries.navigation.internal.dv.m.f23199d;
            if (!biVar.G()) {
                hVar.x();
            }
            com.google.android.libraries.navigation.internal.dv.i iVar2 = (com.google.android.libraries.navigation.internal.dv.i) hVar.f15117b;
            bb bbVarA = null;
            if (i7 == 0) {
                throw null;
            }
            iVar2.f23186c = i7;
            iVar2.f23185b |= 1;
            com.google.android.libraries.navigation.internal.dv.i iVar3 = (com.google.android.libraries.navigation.internal.dv.i) hVar.v();
            try {
                com.google.android.libraries.navigation.internal.dv.g gVarB = this.f4267c.b(iVar3);
                if (gVarB != null) {
                    try {
                        byte[] bArrB = gVarB.f23181c.B();
                        com.google.android.libraries.navigation.internal.dv.k kVar = gVarB.f23180b;
                        if (kVar == null) {
                            kVar = com.google.android.libraries.navigation.internal.dv.k.f23188a;
                        }
                        long j7 = kVar.f23194f;
                        if (j7 != 0) {
                            bbVarA = bb.a(com.google.android.libraries.navigation.internal.qw.k.b(bArrB, bArrB.length, (int) j7));
                        } else {
                            try {
                                this.f4267c.e(iVar3);
                            } catch (d unused) {
                                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1188)).s("Failed to delete resource %s :", str);
                            }
                        }
                    } catch (IOException unused2) {
                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1189)).s("Failed to unpack common style data %s", str);
                    }
                }
            } catch (IOException unused3) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1190)).s("Failed to get common style data %s", str);
            }
            if (dVarB != null) {
                Trace.endSection();
            }
            return bbVarA;
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.qe.c
    public final bp b(String str) throws IOException {
        com.google.android.libraries.navigation.internal.acg.c cVar;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("SqliteDiskStyleTableCache.getStyleTable");
        try {
            com.google.android.libraries.navigation.internal.dv.h hVar = (com.google.android.libraries.navigation.internal.dv.h) com.google.android.libraries.navigation.internal.dv.i.f23183a.q();
            if (!hVar.f15117b.G()) {
                hVar.x();
            }
            bi biVar = hVar.f15117b;
            com.google.android.libraries.navigation.internal.dv.i iVar = (com.google.android.libraries.navigation.internal.dv.i) biVar;
            iVar.f23185b |= 2;
            iVar.f23187d = str;
            int i7 = com.google.android.libraries.navigation.internal.dv.m.f23197b;
            if (!biVar.G()) {
                hVar.x();
            }
            com.google.android.libraries.navigation.internal.dv.i iVar2 = (com.google.android.libraries.navigation.internal.dv.i) hVar.f15117b;
            an anVarI = null;
            if (i7 == 0) {
                throw null;
            }
            iVar2.f23186c = i7;
            iVar2.f23185b |= 1;
            com.google.android.libraries.navigation.internal.dv.i iVar3 = (com.google.android.libraries.navigation.internal.dv.i) hVar.v();
            try {
                com.google.android.libraries.navigation.internal.dv.g gVarB = this.f4267c.b(iVar3);
                if (gVarB != null) {
                    com.google.android.libraries.navigation.internal.dv.k kVar = gVarB.f23180b;
                    if (kVar == null) {
                        kVar = com.google.android.libraries.navigation.internal.dv.k.f23188a;
                    }
                    if (kVar.f23192d.equals("1")) {
                        cVar = com.google.android.libraries.navigation.internal.acg.c.MULTIZOOM_STYLE_TABLE;
                    } else {
                        com.google.android.libraries.navigation.internal.dv.k kVar2 = gVarB.f23180b;
                        if (kVar2 == null) {
                            kVar2 = com.google.android.libraries.navigation.internal.dv.k.f23188a;
                        }
                        if (kVar2.f23192d.equals("2")) {
                            cVar = com.google.android.libraries.navigation.internal.acg.c.COMPACT_MULTIZOOM_STYLE_TABLE;
                        } else {
                            com.google.android.libraries.navigation.internal.dv.k kVar3 = gVarB.f23180b;
                            if (kVar3 == null) {
                                kVar3 = com.google.android.libraries.navigation.internal.dv.k.f23188a;
                            }
                            if (kVar3.f23192d.equals(ExifInterface.GPS_MEASUREMENT_3D)) {
                                cVar = com.google.android.libraries.navigation.internal.acg.c.COMPACT_MULTIZOOM_STYLE_TABLE_WITH_INLINING;
                            } else {
                                com.google.android.libraries.navigation.internal.dv.k kVar4 = gVarB.f23180b;
                                if (kVar4 == null) {
                                    kVar4 = com.google.android.libraries.navigation.internal.dv.k.f23188a;
                                }
                                String str2 = kVar4.f23192d;
                                try {
                                    this.f4267c.e(iVar3);
                                } catch (d unused) {
                                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1192)).s("Failed to delete resource %s :", str);
                                }
                            }
                        }
                    }
                    try {
                        byte[] bArrB = gVarB.f23181c.B();
                        com.google.android.libraries.navigation.internal.dv.k kVar5 = gVarB.f23180b;
                        if (kVar5 == null) {
                            kVar5 = com.google.android.libraries.navigation.internal.dv.k.f23188a;
                        }
                        long j7 = kVar5.f23194f;
                        if (j7 != 0) {
                            anVarI = bp.i(com.google.android.libraries.navigation.internal.qw.k.b(bArrB, bArrB.length, (int) j7), cVar, this.f4270f);
                        } else {
                            try {
                                this.f4267c.e(iVar3);
                            } catch (d unused2) {
                                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1194)).s("Failed to delete resource %s :", str);
                            }
                        }
                    } catch (IOException unused3) {
                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1195)).s("Failed to unpack style table table %s", str);
                    }
                }
            } catch (IOException unused4) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1196)).s("Failed to get style table %s", str);
            }
            if (dVarB != null) {
                Trace.endSection();
            }
            return anVarI;
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
