package com.google.android.apps.gmm.location.navigation;

import com.google.android.libraries.navigation.UsedByNative;
import com.google.android.libraries.navigation.environment.cp;
import com.google.android.libraries.navigation.internal.afc.cu;
import com.google.android.libraries.navigation.internal.afc.hc;
import com.google.android.libraries.navigation.internal.yc.lc;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class by implements w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f2602c = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.apps.gmm.location.navigation.by");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final aa f2603a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f2605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rc.n f2606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f2607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.b f2608g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ze.bl f2609h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rh.d f2610i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.a f2611j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Random f2612k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f2613l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f2615n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f2617p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f2618q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final cp f2620s;

    @UsedByNative
    private final com.google.android.libraries.navigation.internal.fw.p snaptileProvider;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final cu f2614m = new cu();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.bs.be f2616o = com.google.android.libraries.navigation.internal.bs.be.f21000c;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f2619r = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.rc.l f2604b = new bx(this);

    public by(com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.fw.p pVar, com.google.android.libraries.navigation.internal.rc.n nVar, aa aaVar, float f7, cp cpVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.ir.b bVar2, com.google.android.libraries.navigation.internal.ze.bl blVar, com.google.android.libraries.navigation.internal.rh.d dVar, com.google.android.libraries.navigation.internal.kc.a aVar) {
        this.f2618q = 0L;
        this.f2605d = bVar;
        this.f2612k = new Random(bVar.g().toEpochMilli());
        this.snaptileProvider = pVar;
        this.f2606e = nVar;
        this.f2613l = f7;
        this.f2607f = eVar;
        this.f2608g = bVar2;
        this.f2609h = blVar;
        this.f2620s = cpVar;
        this.f2610i = dVar;
        this.f2603a = aaVar;
        this.f2611j = aVar;
        this.f2618q = bVar.c() - bVar.f().toMillis();
    }

    private final void h() {
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        aa aaVar = this.f2603a;
        if (aaVar == null || !aaVar.f()) {
            return;
        }
        com.google.android.libraries.navigation.internal.mb.b bVar = this.f2605d;
        long jC = bVar.c();
        long millis = jC - bVar.f().toMillis();
        long j7 = millis - this.f2618q;
        if (j7 > 1000) {
            aa aaVar2 = this.f2603a;
            if (aaVar2.f()) {
                aaVar2.nativeWokeFromSleep(aaVar2.f2432b, j7, jC);
            } else {
                ((com.google.android.libraries.navigation.internal.ye.h) LocationIntegratorJni.f2430a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 226)).p("wokeFromSleep on closed location integrator.");
            }
            com.google.android.libraries.navigation.internal.kb.j jVar = (com.google.android.libraries.navigation.internal.kb.j) this.f2611j.a(com.google.android.libraries.navigation.internal.kd.ag.f27342l);
            int i7 = com.google.android.libraries.navigation.internal.abt.ak.f10909r;
            int i8 = i7 - 1;
            if (i7 == 0) {
                throw null;
            }
            jVar.b(i8);
        }
        this.f2618q = millis;
        int iA = this.snaptileProvider.a();
        if (this.f2615n != iA) {
            this.f2615n = iA;
            aa aaVar3 = this.f2603a;
            if (aaVar3.f()) {
                aaVar3.nativeUpdateSnaptilePrefetchingVersion(aaVar3.f2432b, iA);
            }
        }
    }

    @Override // com.google.android.apps.gmm.location.navigation.w
    public final com.google.android.libraries.navigation.internal.di.n a(long j7) {
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        com.google.android.libraries.navigation.internal.ya.ar.k(true);
        com.google.android.libraries.navigation.internal.ya.ar.q(this.f2603a);
        h();
        aa aaVar = this.f2603a;
        int i7 = this.f2617p;
        com.google.android.libraries.navigation.internal.ya.ar.k(aaVar.f());
        byte[] bArrNativeGetSnaptileLocationAsProto = aaVar.nativeGetSnaptileLocationAsProto(aaVar.f2432b, j7, i7);
        final com.google.android.libraries.geo.mapcore.api.model.z zVarH = null;
        try {
            com.google.android.libraries.navigation.internal.adh.bi biVarV = com.google.android.libraries.navigation.internal.adh.bi.v(com.google.android.libraries.navigation.internal.abt.ah.f10853a, bArrNativeGetSnaptileLocationAsProto, 0, bArrNativeGetSnaptileLocationAsProto.length, com.google.android.libraries.navigation.internal.adh.ar.b());
            com.google.android.libraries.navigation.internal.adh.bi.I(biVarV);
            com.google.android.libraries.navigation.internal.abt.ah ahVar = (com.google.android.libraries.navigation.internal.abt.ah) biVarV;
            com.google.android.libraries.navigation.internal.di.n nVarA = v.a(this.f2605d, ahVar, this.f2616o, j7);
            if (ahVar.B.size() > 0) {
                List<com.google.android.libraries.navigation.internal.abt.aq> arrayList = ahVar.B;
                if (nVarA != null && nVarA.m()) {
                    zVarH = nVarA.h();
                }
                if (zVarH != null) {
                    arrayList = new ArrayList(ahVar.B);
                    Collections.sort(arrayList, new com.google.android.libraries.navigation.internal.yc.ba(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.apps.gmm.location.navigation.bw
                        @Override // com.google.android.libraries.navigation.internal.ya.aa
                        public final Object a(Object obj) {
                            com.google.android.libraries.navigation.internal.abt.aq aqVar = (com.google.android.libraries.navigation.internal.abt.aq) obj;
                            return Float.valueOf(new com.google.android.libraries.navigation.internal.ps.bx(aqVar.f10938d, aqVar.f10936b, aqVar.f10937c).b().h(zVarH));
                        }
                    }, lc.f40119a));
                }
                for (com.google.android.libraries.navigation.internal.abt.aq aqVar : arrayList) {
                    this.snaptileProvider.f(aqVar.f10939e).f(new com.google.android.libraries.navigation.internal.ps.bx(aqVar.f10938d, aqVar.f10936b, aqVar.f10937c));
                }
            }
            if ((ahVar.f10855c & 32) != 0) {
                this.f2617p = ahVar.M;
                int size = ahVar.N.size();
                hc hcVar = new hc(size);
                for (int i8 = 0; i8 < size; i8++) {
                    hcVar.add(new UUID(ahVar.N.a(i8), ahVar.O.a(i8)));
                }
                this.f2607f.a(new com.google.android.libraries.navigation.internal.p002do.az(hcVar));
            }
            for (com.google.android.libraries.navigation.internal.yu.bc bcVar : ahVar.f10861i) {
                if (this.f2612k.nextFloat() < this.f2613l) {
                    this.f2607f.a(new com.google.android.libraries.navigation.internal.dd.j(bcVar));
                }
            }
            com.google.android.libraries.navigation.internal.adh.bz bzVar = ahVar.J;
            v.c(this.f2611j, bzVar);
            if (this.f2608g.e() && !bzVar.isEmpty()) {
                as asVar = new as(ahVar.J);
                if (this.f2608g.e()) {
                    this.f2608g.c(asVar);
                }
            }
            if ((ahVar.f10854b & 2) != 0) {
                com.google.android.libraries.navigation.internal.di.y yVar = ahVar.f10857e;
                if ((yVar == null ? com.google.android.libraries.navigation.internal.di.y.f22740a : yVar).f22743c != this.f2619r) {
                    if (yVar == null) {
                        yVar = com.google.android.libraries.navigation.internal.di.y.f22740a;
                    }
                    this.f2619r = yVar.f22743c;
                    this.f2607f.a(new com.google.android.libraries.navigation.internal.df.e());
                }
            }
            v.d(this.f2607f, ahVar.R, this.f2614m, j7);
            if ((ahVar.f10855c & 256) != 0) {
                String str = ahVar.S;
                if (!str.isEmpty()) {
                    this.f2608g.c(new com.google.android.libraries.navigation.internal.p002do.ay(str));
                }
            }
            return nVarA;
        } catch (com.google.android.libraries.navigation.internal.adh.cc e7) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f2602c.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 302)).p("Failed to parse LocationIntegratorResultProto");
            return null;
        }
    }

    @Override // com.google.android.apps.gmm.location.navigation.w
    public final com.google.android.libraries.navigation.internal.abt.ba b(com.google.android.libraries.navigation.internal.abt.ay ayVar) {
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        aa aaVar = this.f2603a;
        if (aaVar == null || !aaVar.f()) {
            return com.google.android.libraries.navigation.internal.abt.ba.f10957a;
        }
        h();
        byte[] bArrG = this.f2603a.g(ayVar.m());
        if (bArrG == null) {
            return com.google.android.libraries.navigation.internal.abt.ba.f10957a;
        }
        try {
            com.google.android.libraries.navigation.internal.adh.bi biVarV = com.google.android.libraries.navigation.internal.adh.bi.v(com.google.android.libraries.navigation.internal.abt.ba.f10957a, bArrG, 0, bArrG.length, com.google.android.libraries.navigation.internal.adh.ar.b());
            com.google.android.libraries.navigation.internal.adh.bi.I(biVarV);
            return (com.google.android.libraries.navigation.internal.abt.ba) biVarV;
        } catch (com.google.android.libraries.navigation.internal.adh.cc e7) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f2602c.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 303)).p("Failed to parse ObservationsResponseBytes");
            return com.google.android.libraries.navigation.internal.abt.ba.f10957a;
        }
    }

    @Override // com.google.android.apps.gmm.location.navigation.w
    public final void c() {
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        this.f2608g.c(new com.google.android.libraries.navigation.internal.p002do.ay(""));
        this.f2606e.b(this.f2604b);
        aa aaVar = this.f2603a;
        if (aaVar != null) {
            if (aaVar.f()) {
                aaVar.nativeCancelAllBackgroundWork(aaVar.f2432b);
            } else {
                ((com.google.android.libraries.navigation.internal.ye.h) LocationIntegratorJni.f2430a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 222)).p("cancelAllBackgroundWork on closed location integrator.");
            }
        }
        this.f2615n = 0;
        this.f2616o = com.google.android.libraries.navigation.internal.bs.be.f21000c;
        this.f2607f.a(new com.google.android.libraries.navigation.internal.p002do.az(null));
        aa aaVar2 = this.f2603a;
        if (aaVar2 != null) {
            aaVar2.a(false);
            this.f2603a.b();
        }
    }

    @Override // com.google.android.apps.gmm.location.navigation.w
    public final void d(long j7) {
        com.google.android.libraries.navigation.internal.abt.t tVar;
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        aa aaVar = this.f2603a;
        if (aaVar == null || !aaVar.f()) {
            return;
        }
        h();
        byte[] bArrH = this.f2603a.h(j7);
        if (bArrH != null) {
            try {
                com.google.android.libraries.navigation.internal.adh.bi biVarV = com.google.android.libraries.navigation.internal.adh.bi.v(com.google.android.libraries.navigation.internal.abt.t.f11099a, bArrH, 0, bArrH.length, com.google.android.libraries.navigation.internal.adh.ar.b());
                com.google.android.libraries.navigation.internal.adh.bi.I(biVarV);
                tVar = (com.google.android.libraries.navigation.internal.abt.t) biVarV;
            } catch (com.google.android.libraries.navigation.internal.adh.cc e7) {
                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f2602c.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 304)).p("Failed to parse followUpWorkResult");
                tVar = com.google.android.libraries.navigation.internal.abt.t.f11099a;
            }
            if ((tVar.f11101b & 2) != 0) {
                com.google.android.libraries.navigation.internal.abt.au auVar = tVar.f11103d;
                if (auVar == null) {
                    auVar = com.google.android.libraries.navigation.internal.abt.au.f10943a;
                }
                if (auVar.f10945b.size() > 0) {
                    this.f2607f.a(new com.google.android.libraries.navigation.internal.p002do.z());
                }
            }
        }
    }

    @Override // com.google.android.apps.gmm.location.navigation.w
    public final void e() {
        this.f2606e.a(this.f2604b, this.f2609h);
        aa aaVar = this.f2603a;
        if (aaVar != null) {
            aaVar.a(true);
        }
    }

    @Override // com.google.android.apps.gmm.location.navigation.w
    public final void f() {
        aa aaVar = this.f2603a;
        if (aaVar != null) {
            aaVar.d();
        }
    }

    @Override // com.google.android.apps.gmm.location.navigation.w
    public final void g(long j7, com.google.android.libraries.navigation.internal.bs.be beVar) {
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        aa aaVar = this.f2603a;
        if (aaVar == null || !aaVar.f()) {
            return;
        }
        h();
        this.f2616o = beVar;
        this.f2603a.c(j7, v.b(beVar, true, false).m());
    }
}
