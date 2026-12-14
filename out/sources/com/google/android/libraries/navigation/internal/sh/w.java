package com.google.android.libraries.navigation.internal.sh;

import android.location.Location;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.yu.cd;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends com.google.android.libraries.navigation.internal.ir.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f35625e;

    public w(int i7, Class cls, u uVar, ap apVar) {
        super(cls, uVar, apVar);
        this.f35625e = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        switch (this.f35625e) {
            case 0:
                u uVar = (u) this.f26733b;
                boolean z6 = ((com.google.android.libraries.navigation.internal.tm.a) aVar).f36652a;
                uVar.f35598k = false;
                break;
            case 1:
                ((u) this.f26733b).e();
                break;
            case 2:
                ((u) this.f26733b).f35603p = cd.f41133b;
                break;
            case 3:
                u uVar2 = (u) this.f26733b;
                int i7 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                Location location = ((com.google.android.libraries.navigation.internal.p002do.a) aVar).f23122a;
                d dVar = uVar2.f35591d;
                if (dVar != null) {
                    dVar.a(location);
                }
                break;
            case 4:
                u uVar3 = (u) this.f26733b;
                com.google.android.libraries.navigation.internal.di.o oVarD = ((com.google.android.libraries.navigation.internal.di.p) aVar).d();
                if (oVarD != null) {
                    ad adVar = uVar3.f35589b;
                    if (adVar != null) {
                        adVar.f35427f = oVarD;
                    }
                    aj ajVar = uVar3.f35590c;
                    if (ajVar != null) {
                        ajVar.f35448d = oVarD;
                    }
                    d dVar2 = uVar3.f35591d;
                    if (dVar2 != null && oVarD.C()) {
                        Location location2 = dVar2.f35459f;
                        if (location2 != null) {
                            com.google.android.libraries.navigation.internal.ju.p pVar = dVar2.f35455b;
                            com.google.android.libraries.geo.mapcore.api.model.r rVar = new com.google.android.libraries.geo.mapcore.api.model.r(location2.getLatitude(), dVar2.f35459f.getLongitude());
                            pVar.b(com.google.android.libraries.navigation.internal.di.ap.a(oVarD.f22704b, oVarD.f22705c, rVar.f3765a, rVar.f3766b));
                        }
                        com.google.android.libraries.navigation.internal.di.o oVar = dVar2.f35460g;
                        if (oVar != null) {
                            long jK = oVar.k();
                            if (!oVarD.y() || oVarD.k() <= jK || oVarD.o().f22608l) {
                                dVar2.f35458e += (double) oVar.d(oVarD);
                            } else {
                                dVar2.f35458e += ((double) (oVarD.f22708f * (oVarD.k() - jK))) / 1000.0d;
                            }
                        }
                        dVar2.f35460g = oVarD;
                    }
                    aa aaVar = uVar3.f35592e;
                    if (aaVar != null) {
                        if (oVarD.o().b()) {
                            aaVar.f35407d = oVarD.o().f22620x;
                        }
                        aaVar.f35405b.a(oVarD);
                        long j7 = oVarD.o().f22614r;
                        if (j7 != -1) {
                            z zVar = (z) aaVar.f35404a.aN(j7);
                            if (zVar == null) {
                                zVar = new z();
                                aaVar.f35404a.a(j7, zVar);
                            }
                            zVar.a(oVarD);
                            aaVar.f35406c = j7;
                        }
                    }
                }
                uVar3.f35599l = oVarD;
                break;
            case 5:
                u uVar4 = (u) this.f26733b;
                com.google.android.libraries.navigation.internal.sk.b bVar = (com.google.android.libraries.navigation.internal.sk.b) aVar;
                if (bVar.f35660c - uVar4.f35596i > u.f35588a) {
                    uVar4.f35594g = uVar4.c();
                    uVar4.f35595h = 0.0d;
                }
                uVar4.f35596i = bVar.f35660c;
                uVar4.f35595h += bVar.c();
                if (bVar.f35659b != com.google.android.libraries.navigation.internal.acv.ad.REROUTE_TYPE_AVOIDS_CLOSURE) {
                    uVar4.f35597j -= bVar.c();
                }
                break;
            case 6:
                u uVar5 = (u) this.f26733b;
                if (((com.google.android.libraries.navigation.internal.sk.a) aVar) == com.google.android.libraries.navigation.internal.sk.a.f35657a) {
                    uVar5.f35601n = true;
                }
                break;
            case 7:
                long j8 = ((com.google.android.libraries.navigation.internal.rw.g) aVar).f34821a;
                break;
            default:
                ((u) this.f26733b).f35602o = true;
                break;
        }
    }
}
