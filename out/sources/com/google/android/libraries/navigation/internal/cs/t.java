package com.google.android.libraries.navigation.internal.cs;

import android.content.Context;
import android.content.res.Resources;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.navigation.internal.abd.eo;
import com.google.android.libraries.navigation.internal.ace.Cdo;
import com.google.android.libraries.navigation.internal.ace.dp;
import com.google.android.libraries.navigation.internal.ace.dq;
import com.google.android.libraries.navigation.internal.ace.dt;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.aco.dm;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.ff;
import com.google.android.libraries.navigation.internal.yc.da;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.gh;
import j$.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Duration f22095a = Duration.ofSeconds(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f22096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f22097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gk.d f22098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f22099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.eg.h f22100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public eo f22101g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public gh f22102h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Context f22103i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.au f22104j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ny.h f22105k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f22106l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ah f22107m;

    public t(Context context, com.google.android.libraries.navigation.internal.nu.au auVar, com.google.android.libraries.navigation.internal.ny.h hVar, boolean z6, boolean z7, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.gk.d dVar2, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.eg.h hVar2) {
        this.f22103i = context;
        this.f22104j = auVar;
        this.f22105k = hVar;
        this.f22096b = z6;
        this.f22106l = z7;
        this.f22107m = new ah(context, auVar, z6);
        this.f22097c = dVar;
        this.f22098d = dVar2;
        if (dVar2 != null && (dVar2.u().c().f10268b & 2) != 0 && (dVar2.u().c().f10268b & 4) != 0) {
            eo eoVarC = dVar2.u().c();
            this.f22101g = eoVarC;
            this.f22102h = gh.w(da.c(eoVarC.f10270d).b(new com.google.android.libraries.navigation.internal.ya.as() { // from class: com.google.android.libraries.navigation.internal.cs.s
                @Override // com.google.android.libraries.navigation.internal.ya.as
                public final boolean a(Object obj) {
                    Duration duration = t.f22095a;
                    return ((Long) obj).longValue() > 0;
                }
            }).e());
        }
        this.f22099e = bVar;
        this.f22100f = hVar2;
    }

    public static int a(ej ejVar, boolean z6, boolean z7) {
        if (z7) {
            dm dmVarB = dm.b(ejVar.f13749u);
            if (dmVarB == null) {
                dmVarB = dm.INCIDENT_OTHER;
            }
            if (dmVarB == dm.INCIDENT_ROAD_CLOSED) {
                return Integer.MIN_VALUE;
            }
        }
        com.google.android.libraries.navigation.internal.zp.d dVar = (ejVar.f13731c == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13826d;
        if (dVar == null) {
            dVar = com.google.android.libraries.navigation.internal.zp.d.f42550a;
        }
        int i7 = -dVar.f42553c;
        int i8 = 1;
        if (z6 && z7) {
            i8 = 10000;
        }
        return i7 * i8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final synchronized void o(com.google.android.libraries.navigation.internal.nt.c cVar, Cdo cdo, Object obj, String str, com.google.android.libraries.geo.mapcore.api.model.z zVar, ej ejVar, boolean z6, Object obj2, Object obj3, Object obj4, Object obj5) {
        try {
            dq dqVarB = cVar.b(obj2);
            em emVar = new em();
            emVar.h(cdo);
            if (str != null) {
                Cdo cdoA = cVar.a(obj3);
                if (!cdoA.f15117b.G()) {
                    cdoA.x();
                }
                dp dpVar = (dp) cdoA.f15117b;
                dp dpVar2 = dp.f11800a;
                dpVar.f11802b |= 1;
                dpVar.f11803c = MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
                emVar.h(cdoA);
                if (obj != null) {
                    emVar.h(cVar.a(obj));
                    Cdo cdoA2 = cVar.a(obj4);
                    if (!cdoA2.f15117b.G()) {
                        cdoA2.x();
                    }
                    dp dpVar3 = (dp) cdoA2.f15117b;
                    dpVar3.f11802b |= 1;
                    dpVar3.f11803c = str;
                    emVar.h(cdoA2);
                } else if (z6) {
                    Cdo cdoA3 = cVar.a(obj5);
                    if (!cdoA3.f15117b.G()) {
                        cdoA3.x();
                    }
                    dp dpVar4 = (dp) cdoA3.f15117b;
                    dpVar4.f11802b |= 1;
                    dpVar4.f11803c = str;
                    emVar.h(cdoA3);
                } else {
                    Cdo cdoA4 = cVar.a(obj4);
                    if (!cdoA4.f15117b.G()) {
                        cdoA4.x();
                    }
                    dp dpVar5 = (dp) cdoA4.f15117b;
                    dpVar5.f11802b |= 1;
                    dpVar5.f11803c = str;
                    emVar.h(cdoA4);
                }
            }
            er erVarH = com.google.android.libraries.navigation.internal.hp.s.a(this.f22103i) ? emVar.g().h() : emVar.g();
            int size = erVarH.size();
            for (int i7 = 0; i7 < size; i7++) {
                dqVarB.d((Cdo) erVarH.get(i7));
            }
            com.google.android.libraries.navigation.internal.ace.c cVar2 = (com.google.android.libraries.navigation.internal.ace.c) com.google.android.libraries.navigation.internal.ace.d.f11756a.q();
            com.google.android.libraries.navigation.internal.ace.b bVar = (com.google.android.libraries.navigation.internal.ace.b) ah.f21897b.get(0);
            if (!cVar2.f15117b.G()) {
                cVar2.x();
            }
            com.google.android.libraries.navigation.internal.ace.d dVar = (com.google.android.libraries.navigation.internal.ace.d) cVar2.f15117b;
            dVar.f11760d = bVar.f11546j;
            dVar.f11758b |= 2;
            if (zVar != null) {
                com.google.android.libraries.navigation.internal.ace.f fVarA = com.google.android.libraries.navigation.internal.nw.k.a(zVar);
                if (!cVar2.f15117b.G()) {
                    cVar2.x();
                }
                com.google.android.libraries.navigation.internal.ace.d dVar2 = (com.google.android.libraries.navigation.internal.ace.d) cVar2.f15117b;
                fVarA.getClass();
                dVar2.f11759c = fVarA;
                dVar2.f11758b |= 1;
            }
            dw dwVarC = cVar.c();
            if (!dwVarC.f15117b.G()) {
                dwVarC.x();
            }
            ed edVar = (ed) dwVarC.f15117b;
            dt dtVar = (dt) dqVarB.v();
            ed edVar2 = ed.f11866a;
            dtVar.getClass();
            edVar.f11869c = dtVar;
            edVar.f11868b |= 1;
            if (!dwVarC.f15117b.G()) {
                dwVarC.x();
            }
            ed edVar3 = (ed) dwVarC.f15117b;
            com.google.android.libraries.navigation.internal.ace.d dVar3 = (com.google.android.libraries.navigation.internal.ace.d) cVar2.v();
            dVar3.getClass();
            edVar3.f11871e = dVar3;
            edVar3.f11868b |= 8;
            if (ejVar != null) {
                com.google.android.libraries.navigation.internal.bu.l.e(ejVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized com.google.android.libraries.navigation.internal.nt.c b() {
        com.google.android.libraries.navigation.internal.ny.h hVar;
        if (this.f22107m != null && (hVar = this.f22105k) != null) {
            com.google.android.libraries.navigation.internal.ya.ar.r(hVar, "Attempted to create a V3 callout builder when V3 APIs are disabled");
            ah ahVar = this.f22107m;
            com.google.android.libraries.navigation.internal.ya.ar.r(ahVar, "Attempted to create a callout after styles were destroyed");
            return com.google.android.libraries.navigation.internal.nt.c.f(hVar, ahVar.h(), new com.google.android.libraries.navigation.internal.ny.b());
        }
        return null;
    }

    public final synchronized com.google.android.libraries.navigation.internal.nt.c c() {
        ah ahVar = this.f22107m;
        if (ahVar == null) {
            return null;
        }
        com.google.android.libraries.navigation.internal.ya.ar.r(ahVar, "Attempted to create a callout after styles were destroyed");
        return com.google.android.libraries.navigation.internal.nt.c.g(ahVar.b());
    }

    public final String d(long j7) {
        gh ghVar = this.f22102h;
        com.google.android.libraries.navigation.internal.ya.ar.q(ghVar);
        Long lValueOf = Long.valueOf(j7);
        com.google.android.libraries.navigation.internal.ya.an anVarH = com.google.android.libraries.navigation.internal.ya.an.h((Long) ghVar.floor(lValueOf));
        Long l6 = (Long) anVarH.e(lValueOf);
        long jLongValue = l6.longValue();
        com.google.android.libraries.navigation.internal.hi.d dVar = this.f22097c;
        com.google.android.libraries.navigation.internal.ya.ar.q(dVar);
        com.google.android.libraries.navigation.internal.hi.v vVar = com.google.android.libraries.navigation.internal.hi.y.bT;
        List listK = dVar.k(vVar, new ArrayList());
        int size = listK.size();
        eo eoVar = this.f22101g;
        com.google.android.libraries.navigation.internal.ya.ar.q(eoVar);
        if (size >= eoVar.f10269c) {
            return anVarH.g() ? this.f22103i.getString(com.google.android.libraries.navigation.internal.qa.e.f33218f, l6) : Long.toString(jLongValue);
        }
        String string = this.f22103i.getString(anVarH.g() ? com.google.android.libraries.navigation.internal.qa.e.f33217e : com.google.android.libraries.navigation.internal.qa.e.f33219g, l6);
        com.google.android.libraries.navigation.internal.mb.b bVar = this.f22099e;
        com.google.android.libraries.navigation.internal.ya.ar.q(bVar);
        long epochMilli = bVar.g().toEpochMilli();
        final long millis = epochMilli - TimeUnit.DAYS.toMillis(1L);
        if (da.c(listK).h(new com.google.android.libraries.navigation.internal.ya.as() { // from class: com.google.android.libraries.navigation.internal.cs.r
            @Override // com.google.android.libraries.navigation.internal.ya.as
            public final boolean a(Object obj) {
                return Long.parseLong((String) obj) > millis;
            }
        })) {
            return string;
        }
        listK.add(Long.toString(epochMilli));
        com.google.android.libraries.navigation.internal.hi.d dVar2 = this.f22097c;
        com.google.android.libraries.navigation.internal.ya.ar.q(dVar2);
        dVar2.t(vVar, listK);
        return string;
    }

    public final synchronized void e() {
        ah ahVar = this.f22107m;
        if (ahVar != null) {
            ahVar.n();
            this.f22107m = null;
        }
    }

    public final synchronized void f() {
        if (this.f22107m == null) {
            this.f22107m = new ah(this.f22103i, this.f22104j, this.f22096b);
        }
    }

    public final synchronized boolean g(com.google.android.libraries.navigation.internal.nt.c cVar, Duration duration, String str, ej ejVar) {
        String string;
        try {
            string = null;
            if (duration.compareTo(f22095a) > 0) {
                Context context = this.f22103i;
                int i7 = com.google.android.libraries.navigation.internal.qa.e.f33220h;
                Resources resources = context.getResources();
                com.google.android.libraries.navigation.internal.ye.j jVar = com.google.android.libraries.navigation.internal.hw.t.f26119a;
                string = context.getString(i7, com.google.android.libraries.navigation.internal.hw.t.d(resources, (int) duration.getSeconds(), 2, null).toString());
            }
        } catch (Throwable th) {
            throw th;
        }
        return n(cVar, str, null, string, ejVar, Boolean.FALSE);
    }

    public final boolean h(com.google.android.libraries.navigation.internal.nt.c cVar, String str, ej ejVar) {
        return n(cVar, str, null, null, ejVar, Boolean.FALSE);
    }

    public final synchronized boolean i(com.google.android.libraries.navigation.internal.nt.c cVar, String str, String str2, String str3, com.google.android.libraries.geo.mapcore.api.model.z zVar, ej ejVar) {
        return j(cVar, str, str2, str3, zVar, ejVar, Boolean.TRUE);
    }

    public final synchronized boolean j(com.google.android.libraries.navigation.internal.nt.c cVar, String str, String str2, String str3, com.google.android.libraries.geo.mapcore.api.model.z zVar, ej ejVar, Boolean bool) {
        if (cVar != null) {
            try {
                ah ahVar = this.f22107m;
                if (ahVar != null) {
                    com.google.android.libraries.navigation.internal.ya.ar.q(ahVar);
                    ag agVar = this.f22106l ? ag.CAR : ag.PHONE;
                    o(cVar, cVar.a(ahVar.c(str, agVar)), str2 != null ? ahVar.e(str2, agVar) : null, str3, zVar, ejVar, bool.booleanValue(), ahVar.b(), ahVar.d(), ahVar.g(agVar), ahVar.f(agVar));
                    return true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return false;
    }

    public final boolean k(com.google.android.libraries.navigation.internal.nt.c cVar, int i7, String str, ej ejVar) {
        String string;
        if (cVar == null) {
            return false;
        }
        if (i7 > 0) {
            Context context = this.f22103i;
            string = context.getString(com.google.android.libraries.navigation.internal.qa.e.f33220h, com.google.android.libraries.navigation.internal.hw.t.c(context.getResources(), i7, 2).toString());
        } else {
            string = null;
        }
        return i(cVar, str, null, string, null, ejVar);
    }

    public final boolean l(com.google.android.libraries.navigation.internal.nt.c cVar, String str, ej ejVar) {
        return i(cVar, str, null, null, null, ejVar);
    }

    public final boolean m(com.google.android.libraries.navigation.internal.nt.c cVar, long j7, String str, com.google.android.libraries.geo.mapcore.api.model.z zVar, ej ejVar) {
        com.google.android.libraries.navigation.internal.gk.d dVar;
        String str2;
        if (j7 < 1 || (dVar = this.f22098d) == null || this.f22100f.e(dVar.u().f()).isEmpty() || !this.f22098d.u().g() || !this.f22098d.H().f16710h || this.f22101g == null || this.f22102h == null || this.f22097c == null || this.f22099e == null) {
            return i(cVar, str, null, null, zVar, ejVar);
        }
        String strD = d(j7);
        if (this.f22096b) {
            eo eoVar = this.f22101g;
            com.google.android.libraries.navigation.internal.ya.ar.q(eoVar);
            str2 = eoVar.f10272f;
        } else {
            eo eoVar2 = this.f22101g;
            com.google.android.libraries.navigation.internal.ya.ar.q(eoVar2);
            str2 = eoVar2.f10271e;
        }
        return i(cVar, str, str2, strD, zVar, ejVar);
    }

    public final synchronized boolean n(com.google.android.libraries.navigation.internal.nt.c cVar, String str, String str2, String str3, ej ejVar, Boolean bool) {
        if (cVar != null) {
            try {
                ah ahVar = this.f22107m;
                if (ahVar != null) {
                    com.google.android.libraries.navigation.internal.ya.ar.q(ahVar);
                    ag agVar = this.f22106l ? ag.CAR : ag.PHONE;
                    Cdo cdoA = cVar.a(ahVar.i(str, agVar));
                    com.google.android.libraries.navigation.internal.nx.d dVarK = str2 != null ? ahVar.k(str2, agVar) : null;
                    bool.booleanValue();
                    o(cVar, cdoA, dVarK, str3, null, ejVar, false, ahVar.h(), ahVar.j(), ahVar.m(agVar), ahVar.l(agVar));
                    return true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return false;
    }
}
