package com.google.android.libraries.geo.navcore.service.base;

import android.net.Uri;
import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.api.model.aj;
import com.google.android.libraries.geo.mapcore.api.model.r;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.abd.cq;
import com.google.android.libraries.navigation.internal.acb.ad;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.x;
import com.google.android.libraries.navigation.internal.aef.hd;
import com.google.android.libraries.navigation.internal.aef.he;
import com.google.android.libraries.navigation.internal.aef.hl;
import com.google.android.libraries.navigation.internal.aef.hp;
import com.google.android.libraries.navigation.internal.bs.ar;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.kd.ag;
import com.google.android.libraries.navigation.internal.yc.er;
import com.umeng.analytics.pro.bc;
import java.util.Locale;
import java.util.concurrent.Executor;
import net.easyconn.carman.view.cover.H5PersonalNormalWebCover;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements com.google.android.libraries.navigation.internal.rt.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f5349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f5350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f5351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5352d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.geo.navcore.guidance.impl.e f5353e;

    public c(com.google.android.libraries.geo.navcore.guidance.impl.e eVar, com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, Executor executor) {
        this.f5353e = eVar;
        this.f5349a = aVar;
        this.f5350b = aVar2;
        this.f5351c = executor;
    }

    static /* synthetic */ void c(g gVar, boolean z6) {
        ap.NAVIGATION_INTERNAL.f();
        gVar.f(!z6);
    }

    @Override // com.google.android.libraries.navigation.internal.rt.b
    public final synchronized void a(final com.google.android.libraries.navigation.internal.rt.d dVar) {
        try {
            if (!this.f5352d) {
                com.google.android.libraries.navigation.internal.sf.o oVar = (com.google.android.libraries.navigation.internal.sf.o) this.f5349a.a();
                if (oVar.f35388d) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.sf.o.f35385a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1612)).p("Out of order start call");
                } else {
                    oVar.f35388d = true;
                    er erVar = oVar.f35386b;
                    int size = erVar.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        ((com.google.android.libraries.navigation.internal.ru.a) erVar.get(i7)).a();
                    }
                    oVar.f35387c.a();
                    oVar.f35389e = true;
                }
                this.f5352d = true;
            }
            final g gVar = (g) this.f5350b.a();
            this.f5351c.execute(new Runnable() { // from class: com.google.android.libraries.geo.navcore.service.base.a
                /* JADX WARN: Code duplicated, block: B:161:0x0344 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:177:? A[SYNTHETIC] */
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    com.google.android.libraries.navigation.internal.nk.d dVar2;
                    Throwable th;
                    com.google.android.libraries.navigation.internal.nk.d dVar3;
                    Uri uriBuild;
                    String str;
                    String str2;
                    String strI;
                    ap.NAVIGATION_INTERNAL.f();
                    com.google.android.libraries.navigation.internal.rt.d dVar4 = dVar;
                    com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("NavigationModeController.startNavigation");
                    try {
                        com.google.android.libraries.navigation.internal.rl.f fVar = com.google.android.libraries.navigation.internal.rl.f.FREE_NAV;
                        int iOrdinal = dVar4.f34805a.ordinal();
                        final g gVar2 = gVar;
                        try {
                            if (iOrdinal == 0) {
                                dVar3 = dVarB;
                                gVar2.d(dVar4.b().a());
                            } else if (iOrdinal != 1) {
                                dVar3 = dVarB;
                            } else {
                                be beVarA = dVar4.a(gVar2.f5361a);
                                if (((cq) gVar2.f5368h.b()).f10115i) {
                                    try {
                                        int i8 = ((com.google.android.libraries.navigation.internal.bs.l) beVarA).f21122a;
                                        int i9 = 0;
                                        while (i9 < beVarA.d()) {
                                            final bd bdVarE = beVarA.e(i9);
                                            if (bdVarE.f20980h == al.DRIVE) {
                                                final boolean z6 = i9 == i8;
                                                gVar2.f5369i.execute(new Runnable() { // from class: com.google.android.libraries.geo.navcore.service.base.e
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        bd bdVar = bdVarE;
                                                        long j7 = bdVar.W;
                                                        final hd hdVar = (hd) he.f17076a.q();
                                                        bdVar.f20983k.r(new aj() { // from class: com.google.android.libraries.geo.mapcore.api.model.ag
                                                            @Override // com.google.android.libraries.geo.mapcore.api.model.aj
                                                            public final void a(int i10, int i11) {
                                                                ak akVar = ak.f3635a;
                                                                hd hdVar2 = hdVar;
                                                                hdVar2.c(i10);
                                                                hdVar2.d(i11);
                                                            }
                                                        });
                                                        hp hpVar = bdVar.f20975c.f17219c;
                                                        if (hpVar == null) {
                                                            hpVar = hp.f17126a;
                                                        }
                                                        hl hlVar = hpVar.f17129c;
                                                        if (hlVar == null) {
                                                            hlVar = hl.f17090a;
                                                        }
                                                        bz bzVar = hlVar.f17093c;
                                                    }
                                                });
                                            }
                                            i9++;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        dVar2 = dVarB;
                                        if (dVar2 != null) {
                                            throw th;
                                        }
                                        try {
                                            Trace.endSection();
                                            throw th;
                                        } catch (Throwable th3) {
                                            th.addSuppressed(th3);
                                            throw th;
                                        }
                                    }
                                }
                                if (gVar2.f5370j == com.google.android.libraries.navigation.internal.rl.f.FREE_NAV && beVarA.k()) {
                                    bd bdVarF = beVarA.f();
                                    if (bdVarF.n() <= 2) {
                                        com.google.android.libraries.navigation.internal.ry.a aVar = (com.google.android.libraries.navigation.internal.ry.a) gVar2.f5365e.a();
                                        bdVarF.z(1);
                                        ar arVarE = aVar.e();
                                        if (arVarE.isEmpty()) {
                                            ((com.google.android.libraries.navigation.internal.kb.j) gVar2.f5367g.a(ag.f27340j)).b(f.a(1));
                                        } else {
                                            com.google.android.libraries.navigation.internal.re.e eVar = (com.google.android.libraries.navigation.internal.re.e) arVarE.a();
                                            if (eVar == null) {
                                                eVar = (com.google.android.libraries.navigation.internal.re.e) arVarE.get(0);
                                            }
                                            bd bdVarF2 = beVarA.f();
                                            x xVar = bdVarF2.S;
                                            x xVar2 = eVar.f34025d.S;
                                            if (xVar == null || xVar2 == null || !xVar.equals(xVar2)) {
                                                ((com.google.android.libraries.navigation.internal.kb.j) gVar2.f5367g.a(ag.f27340j)).b(f.a(2));
                                            } else {
                                                r rVar = eVar.f34022a;
                                                if (rVar == null) {
                                                    ((com.google.android.libraries.navigation.internal.kb.j) gVar2.f5367g.a(ag.f27340j)).b(f.a(3));
                                                } else if (com.google.android.libraries.navigation.internal.bz.a.b(bdVarF2, eVar.f34025d, z.z(rVar))) {
                                                    gVar2.e(eVar, arVarE, null, dVar4);
                                                    dVar3 = dVarB;
                                                } else {
                                                    ((com.google.android.libraries.navigation.internal.kb.j) gVar2.f5367g.a(ag.f27340j)).b(f.a(4));
                                                }
                                            }
                                        }
                                    }
                                }
                                al alVar = beVarA.f().f20980h;
                                boolean z7 = ((com.google.android.libraries.navigation.internal.bs.l) beVarA).f21122a != 0;
                                if (gVar2.f5362b.e()) {
                                    bd bdVarF3 = beVarA.f();
                                    al alVar2 = bdVarF3.f20980h;
                                    cg cgVarX = bdVarF3.x();
                                    er erVarE = bdVarF3.E();
                                    int i10 = com.google.android.libraries.navigation.internal.cp.a.f21602c;
                                    cg[] cgVarArr = (cg[]) erVarE.toArray(new cg[0]);
                                    com.google.android.libraries.navigation.internal.ya.ar.q(cgVarArr);
                                    int length = cgVarArr.length;
                                    com.google.android.libraries.navigation.internal.ya.ar.a(length > 0);
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= length) {
                                            Uri.Builder builderPath = new Uri.Builder().scheme("google.navigation").path("/");
                                            if (i10 == com.google.android.libraries.navigation.internal.cp.a.f21601b) {
                                                builderPath.appendQueryParameter("target", "d");
                                            } else if (i10 == com.google.android.libraries.navigation.internal.cp.a.f21602c) {
                                                builderPath.appendQueryParameter("target", "n");
                                            } else if (i10 == com.google.android.libraries.navigation.internal.cp.a.f21600a) {
                                                builderPath.appendQueryParameter("target", bc.aL);
                                            }
                                            String strA = com.google.android.libraries.navigation.internal.co.a.a(alVar2);
                                            if (strA == null) {
                                                strA = com.google.android.libraries.navigation.internal.co.a.a(al.DRIVE);
                                            }
                                            builderPath.appendQueryParameter("mode", strA);
                                            if (cgVarX != null) {
                                                if (cgVarX.W()) {
                                                    builderPath.appendQueryParameter("sll", cgVarX.n().f3765a + "," + cgVarX.n().f3766b);
                                                }
                                                if (cgVarX.x() != null) {
                                                    builderPath.appendQueryParameter(bc.aH, cgVarX.x());
                                                }
                                                if (cgVarX.y() != null) {
                                                    builderPath.appendQueryParameter("stitle", cgVarX.y());
                                                }
                                                if (cgVarX.V()) {
                                                    builderPath.appendQueryParameter("sftid", cgVarX.m().f());
                                                }
                                            } else {
                                                alVar = alVar;
                                            }
                                            int length2 = cgVarArr.length;
                                            String str3 = length2 <= 1 ? null : "";
                                            int i12 = 0;
                                            while (i12 < length2) {
                                                cg cgVar = cgVarArr[i12];
                                                r rVarN = cgVar.n();
                                                if (rVarN != null) {
                                                    str = str3;
                                                    str2 = String.format(Locale.US, "%.6f,%.6f", Double.valueOf(rVarN.f3765a), Double.valueOf(rVarN.f3766b));
                                                } else {
                                                    str = str3;
                                                    str2 = str;
                                                }
                                                if (str2 != null) {
                                                    builderPath.appendQueryParameter("ll", str2);
                                                }
                                                String strX = cgVar.x() != null ? cgVar.x() : str;
                                                if (strX != null) {
                                                    builderPath.appendQueryParameter("q", strX);
                                                }
                                                String strY = cgVar.y() != null ? cgVar.y() : str;
                                                if (strY != null) {
                                                    builderPath.appendQueryParameter(H5PersonalNormalWebCover.KEY_TITLE, strY);
                                                }
                                                if (cgVar.m() != null) {
                                                    com.google.android.libraries.geo.mapcore.api.model.j jVarM = cgVar.m();
                                                    com.google.android.libraries.navigation.internal.adt.a aVar2 = (com.google.android.libraries.navigation.internal.adt.a) com.google.android.libraries.navigation.internal.adt.b.f15557a.q();
                                                    long j7 = jVarM.f3755b;
                                                    if (!aVar2.f15117b.G()) {
                                                        aVar2.x();
                                                    }
                                                    bi biVar = aVar2.f15117b;
                                                    com.google.android.libraries.navigation.internal.adt.b bVar = (com.google.android.libraries.navigation.internal.adt.b) biVar;
                                                    bVar.f15559b |= 16;
                                                    bVar.f15560c = j7;
                                                    long j8 = jVarM.f3756c;
                                                    if (!biVar.G()) {
                                                        aVar2.x();
                                                    }
                                                    com.google.android.libraries.navigation.internal.adt.b bVar2 = (com.google.android.libraries.navigation.internal.adt.b) aVar2.f15117b;
                                                    bVar2.f15559b |= 32;
                                                    bVar2.f15561d = j8;
                                                    strI = com.google.android.libraries.navigation.internal.yq.g.f40602e.i(((com.google.android.libraries.navigation.internal.adt.b) aVar2.v()).m());
                                                } else {
                                                    strI = str;
                                                }
                                                if (strI != null) {
                                                    builderPath.appendQueryParameter("token", strI);
                                                }
                                                i12++;
                                                dVarB = dVarB;
                                                length2 = length2;
                                                str3 = str;
                                                cgVarArr = cgVarArr;
                                            }
                                            dVar3 = dVarB;
                                            uriBuild = builderPath.build();
                                            break;
                                        }
                                        cg cgVar2 = cgVarArr[i11];
                                        if (cgVar2.x() == null && !cgVar2.W()) {
                                            dVar3 = dVarB;
                                            alVar = alVar;
                                            uriBuild = null;
                                            break;
                                        }
                                        i11++;
                                    }
                                    com.google.android.libraries.navigation.internal.ya.ar.q(uriBuild);
                                    gVar2.f5362b.c(new com.google.android.libraries.navigation.internal.pe.a(uriBuild.toString()));
                                } else {
                                    dVar3 = dVarB;
                                    alVar = alVar;
                                }
                                gVar2.c(new com.google.android.libraries.navigation.internal.ru.c(com.google.android.libraries.navigation.internal.rl.f.GUIDED_NAV, alVar, dVar4));
                                gVar2.f5364d.v(beVarA, null, z7);
                            }
                            if (dVar3 != null) {
                                Trace.endSection();
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            th = th;
                            if (dVar2 != null) {
                                throw th;
                            }
                            Trace.endSection();
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        dVar2 = dVarB;
                    }
                }
            });
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.rt.b
    public final synchronized void b(final boolean z6) {
        try {
            final g gVar = (g) this.f5350b.a();
            this.f5351c.execute(new Runnable() { // from class: com.google.android.libraries.geo.navcore.service.base.b
                @Override // java.lang.Runnable
                public final void run() {
                    c.c(gVar, z6);
                }
            });
            if (this.f5352d) {
                com.google.android.libraries.geo.navcore.guidance.impl.e eVar = this.f5353e;
                com.google.android.libraries.navigation.internal.rc.a aVarA = com.google.android.libraries.navigation.internal.rc.b.a();
                aVarA.c(ad.f11229a);
                ((com.google.android.libraries.navigation.internal.rc.g) aVarA).f33970a = new com.google.android.libraries.navigation.internal.rc.i(null, null);
                eVar.f(aVarA.a());
                com.google.android.libraries.navigation.internal.sf.o oVar = (com.google.android.libraries.navigation.internal.sf.o) this.f5349a.a();
                if (oVar.f35388d) {
                    oVar.f35388d = false;
                    er erVar = oVar.f35386b;
                    int size = erVar.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        ((com.google.android.libraries.navigation.internal.ru.a) erVar.get(i7)).b();
                    }
                    if (oVar.f35389e) {
                        oVar.f35387c.b();
                        oVar.f35389e = false;
                    }
                } else {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.sf.o.f35385a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1614)).p("Out of order stop call");
                }
                this.f5352d = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
