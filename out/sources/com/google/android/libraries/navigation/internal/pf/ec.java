package com.google.android.libraries.navigation.internal.pf;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.renderer.LayeredLabelRenderer;
import com.google.android.libraries.navigation.internal.ace.gk;
import com.google.android.libraries.navigation.internal.ace.gm;
import com.google.android.libraries.navigation.internal.ace.hc;
import com.google.android.libraries.navigation.internal.afa.ex;
import com.google.android.libraries.navigation.internal.afc.ey;
import com.google.android.libraries.navigation.internal.afc.ge;
import com.google.android.libraries.navigation.internal.afc.gi;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.common.primitives.UnsignedBytes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
final class ec implements ct {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f31746g = 0;
    private long A;
    private final cu B;
    private boolean C;
    private final boolean D;
    private com.google.android.libraries.navigation.internal.ps.aq E;
    private int F;
    private final AtomicReference G;
    private final com.google.android.libraries.navigation.internal.ow.dh I;
    private final cv J;
    private final dk K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final eg f31750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bj f31751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ds f31752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final cz f31753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ce f31754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f31755f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final bz f31756k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final bh f31757l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ed f31758m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List f31759n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ArrayList f31760o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ep f31761p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final cb f31762q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final float[] f31763r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Set f31764s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final ArrayList f31765t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31766u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final cg f31767v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.oy.b f31768w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final co f31769x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nh.p f31770y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final aa f31771z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final da f31747h = di.f31717a;
    private static final dq H = new dq();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.pj.f f31748i = new com.google.android.libraries.navigation.internal.pj.f() { // from class: com.google.android.libraries.navigation.internal.pf.dm
        /* JADX WARN: Type inference failed for: r2v2, types: [com.google.android.libraries.navigation.internal.pf.ej, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v2, types: [com.google.android.libraries.navigation.internal.pf.ej, java.lang.Object] */
        @Override // com.google.android.libraries.navigation.internal.pj.f
        public final com.google.android.libraries.navigation.internal.pj.e a(Object obj, Object obj2) {
            int i7 = ec.f31746g;
            ?? r6 = ((com.google.android.libraries.navigation.internal.pj.d) obj).f31925a;
            ?? r7 = ((com.google.android.libraries.navigation.internal.pj.d) obj2).f31925a;
            if (!eh.b(r7, r6)) {
                return com.google.android.libraries.navigation.internal.pj.e.IGNORE;
            }
            ei eiVarH = r7.h();
            com.google.android.libraries.navigation.internal.ya.ar.q(eiVarH);
            ei eiVarH2 = r6.h();
            com.google.android.libraries.navigation.internal.ya.ar.q(eiVarH2);
            return ((z) eiVarH).f31871b > ((z) eiVarH2).f31871b ? com.google.android.libraries.navigation.internal.pj.e.IGNORE : com.google.android.libraries.navigation.internal.pj.e.ENFORCE;
        }
    };

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.pj.f f31749j = new com.google.android.libraries.navigation.internal.pj.f() { // from class: com.google.android.libraries.navigation.internal.pf.dn
        @Override // com.google.android.libraries.navigation.internal.pj.f
        public final com.google.android.libraries.navigation.internal.pj.e a(Object obj, Object obj2) {
            return ec.d((com.google.android.libraries.navigation.internal.pj.d) obj, (com.google.android.libraries.navigation.internal.pj.d) obj2);
        }
    };

    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.libraries.navigation.internal.pf.dk] */
    public ec(cz czVar, ce ceVar, cb cbVar, com.google.android.libraries.navigation.internal.oy.b bVar, bj bjVar, ep epVar, com.google.android.libraries.navigation.internal.ow.dh dhVar, co coVar, com.google.android.libraries.navigation.internal.aff.a aVar, bh bhVar, cv cvVar, com.google.android.libraries.navigation.internal.nh.p pVar, com.google.android.libraries.navigation.internal.ps.aq aqVar) {
        ?? r6 = new Object() { // from class: com.google.android.libraries.navigation.internal.pf.dk
        };
        this.f31756k = new bz();
        this.f31750a = new eg();
        this.f31758m = new ed();
        this.f31759n = new ArrayList();
        this.f31760o = new ArrayList();
        this.f31763r = new float[8];
        this.f31764s = new HashSet();
        this.f31765t = new ArrayList();
        this.f31752c = new ds();
        this.f31767v = new cg();
        this.A = -1L;
        boolean z6 = false;
        this.F = 0;
        this.G = new AtomicReference();
        this.f31755f = false;
        this.f31753d = czVar;
        this.f31762q = cbVar;
        this.f31768w = bVar;
        this.f31766u = aVar;
        this.f31769x = coVar;
        this.f31754e = ceVar;
        this.E = aqVar;
        this.K = r6;
        this.B = new cu();
        this.C = ((com.google.android.libraries.navigation.internal.nv.n) aVar.a()).r();
        if (((com.google.android.libraries.navigation.internal.nv.n) aVar.a()).f() && LayeredLabelRenderer.b()) {
            z6 = true;
        }
        this.D = z6;
        this.f31751b = bjVar;
        this.f31761p = epVar;
        this.I = dhVar;
        this.f31757l = bhVar;
        this.J = cvVar;
        this.f31771z = new es();
        this.f31770y = pVar;
    }

    static int c(com.google.android.libraries.navigation.internal.ace.ed edVar, int i7, com.google.android.libraries.navigation.internal.ps.aq aqVar, com.google.android.libraries.navigation.internal.ph.d dVar, boolean z6) {
        int iN;
        if (edVar.G()) {
            iN = edVar.n();
        } else {
            int iN2 = edVar.ak;
            if (iN2 == 0) {
                iN2 = edVar.n();
                edVar.ak = iN2;
            }
            iN = iN2;
        }
        if (true == z6) {
            i7 = 0;
        }
        return ((((((iN + 31) * 31) + i7) * 31) + aqVar.ordinal()) * 31) + System.identityHashCode(dVar);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.libraries.navigation.internal.pf.ej, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.libraries.navigation.internal.pf.ej, java.lang.Object] */
    static /* synthetic */ com.google.android.libraries.navigation.internal.pj.e d(com.google.android.libraries.navigation.internal.pj.d dVar, com.google.android.libraries.navigation.internal.pj.d dVar2) {
        ?? r6 = dVar2.f31925a;
        ?? r7 = dVar.f31925a;
        if (!eh.b(r6, r7)) {
            return com.google.android.libraries.navigation.internal.pj.e.ENFORCE;
        }
        ei eiVarH = r6.h();
        com.google.android.libraries.navigation.internal.ya.ar.q(eiVarH);
        ei eiVarH2 = r7.h();
        com.google.android.libraries.navigation.internal.ya.ar.q(eiVarH2);
        return ((z) eiVarH).f31871b > ((z) eiVarH2).f31871b ? com.google.android.libraries.navigation.internal.pj.e.IGNORE : com.google.android.libraries.navigation.internal.pj.e.ENFORCE;
    }

    /* JADX WARN: Type inference failed for: r9v5, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    private final ai e(int i7) {
        eg egVar = this.f31750a;
        com.google.android.libraries.navigation.internal.ya.an anVarA = eg.a(i7, 0L, "", egVar.f31773a, egVar.f31774b, egVar.f31775c);
        if (!anVarA.g()) {
            return this.f31751b.m(i7);
        }
        ?? C = ((ea) anVarA.c()).c().c();
        C.C(1);
        return C;
    }

    private static dt f(boolean z6, boolean z7, boolean z8) throws IllegalArgumentException {
        if (z7 && !z6) {
            throw new IllegalArgumentException("Secondary label cannot be placed without primary.");
        }
        if (z8 && !z6) {
            throw new IllegalArgumentException("Tertiary label cannot be placed without primary.");
        }
        if (!z6) {
            return dt.NOTHING_PLACED;
        }
        if (z7) {
            return z8 ? dt.PRIMARY_SECONDARY_AND_TERTIARY_PLACED : dt.PRIMARY_AND_SECONDARY_PLACED;
        }
        return z8 ? dt.PRIMARY_AND_TERTIARY_PLACED : dt.ONLY_PRIMARY_PLACED;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    private final du g(dy dyVar, ej ejVar) {
        int iC = c(ejVar.n(), dyVar.h(), ejVar.j() != null ? ejVar.j().f32777b : ((s) dyVar).f31843c, ((s) dyVar).f31844d, ejVar.H());
        com.google.android.libraries.navigation.internal.ya.an anVarB = this.f31750a.b(iC, ejVar.e(), ejVar.s());
        if (anVarB.g()) {
            ea eaVar = (ea) anVarB.c();
            if (eaVar.c().c().z() == iC) {
                ejVar.n();
                t tVar = new t();
                tVar.f(6);
                tVar.c(ejVar);
                return du.a(iC, tVar.a());
            }
            if (ejVar.e() != 0 && ejVar.e() == eaVar.b().e() && !eh.b(ejVar, eaVar.b()) && !ejVar.L() && !com.google.android.libraries.navigation.internal.qk.a.h(ejVar.V(), 32) && !eaVar.b().L()) {
                t tVar2 = new t();
                tVar2.f(7);
                tVar2.c(ejVar);
                return du.a(iC, tVar2.a());
            }
        }
        return new du(iC, com.google.android.libraries.navigation.internal.ya.a.f39427a);
    }

    private final ea h(dy dyVar, ai aiVar) {
        ea eaVarI = i(dyVar, aiVar);
        u uVar = (u) eaVarI;
        if (uVar.f31853b.f31738e) {
            aiVar.k();
            aiVar.F(((s) dyVar).f31842b - 1.0f);
        }
        if (!uVar.f31853b.f31738e || !((s) dyVar).f31845e) {
            this.f31751b.k(aiVar);
        }
        return eaVarI;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:113:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:33:0x0081  */
    private final ea i(dy dyVar, ai aiVar) {
        dt dtVarF;
        dv dvVar;
        s sVar = (s) dyVar;
        if (!aiVar.u(this.B, sVar.f31841a)) {
            t tVar = new t();
            tVar.f(9);
            tVar.c(aiVar.A());
            return tVar.a();
        }
        if (!(aiVar instanceof ah)) {
            int i7 = ((b) aiVar.A()).f31457j ? 2 : 1;
            ej ejVarA = aiVar.A();
            com.google.android.libraries.navigation.internal.pj.d dVar = new com.google.android.libraries.navigation.internal.pj.d(aiVar.A(), aiVar.f());
            com.google.android.libraries.navigation.internal.ya.an anVarH = n(aiVar) ? com.google.android.libraries.navigation.internal.ya.an.h(aiVar.g()) : com.google.android.libraries.navigation.internal.ya.a.f39427a;
            boolean zO = o(aiVar);
            if (anVarH.g()) {
                boolean zV = false;
                if (!ejVarA.al()) {
                    boolean z6 = ejVarA.am() && !ejVarA.ao();
                    if (!zO && u(dyVar, aiVar, z6, i7)) {
                        zV = true;
                    }
                    boolean zT = t(dyVar, aiVar, i7);
                    if (zV || zT) {
                        dtVarF = f(true, zV, zT);
                    } else {
                        dtVarF = ejVarA.ao() ? dt.ONLY_PRIMARY_PLACED : dt.NOTHING_PLACED;
                    }
                } else if (ejVarA.am()) {
                    v(sVar.f31847g, dVar, f31748i, i7);
                    if (!zO && u(dyVar, aiVar, !ejVarA.ao(), i7)) {
                        zV = true;
                    }
                    dtVarF = f(true, zV, t(dyVar, aiVar, i7));
                } else {
                    com.google.android.libraries.navigation.internal.pj.d dVar2 = new com.google.android.libraries.navigation.internal.pj.d(aiVar.A(), (com.google.android.libraries.navigation.internal.pi.b) anVarH.c());
                    boolean z7 = aiVar instanceof ax;
                    boolean zR = z7 ? r(dyVar, (ax) aiVar, false, i7) : sVar.f31847g.b(dVar2, f31749j, i7);
                    boolean zS = z7 ? s(dyVar, (ax) aiVar, i7) : false;
                    com.google.android.libraries.navigation.internal.ya.an anVarH2 = com.google.android.libraries.navigation.internal.ya.an.h(aiVar.h());
                    boolean zV2 = (zR || ejVarA.ao()) ? v(sVar.f31847g, dVar, f31749j, i7) : false;
                    boolean zV3 = (zV2 && zR) ? v(sVar.f31847g, dVar2, f31748i, i7) : false;
                    if (zV2 && zS && anVarH2.g()) {
                        zV = v(sVar.f31847g, new com.google.android.libraries.navigation.internal.pj.d(aiVar.A(), (com.google.android.libraries.navigation.internal.pi.b) anVarH2.c()), f31748i, i7);
                    }
                    dtVarF = f(zV2, zV3, zV);
                }
            } else if (ejVarA.al()) {
                if (v(sVar.f31847g, dVar, ejVarA.am() ? f31748i : f31749j, i7)) {
                    dtVarF = dt.ONLY_PRIMARY_PLACED;
                } else {
                    dtVarF = dt.NOTHING_PLACED;
                }
            } else {
                dtVarF = dt.ONLY_PRIMARY_PLACED;
            }
        } else if (aiVar.h() != null) {
            dtVarF = dt.PRIMARY_SECONDARY_AND_TERTIARY_PLACED;
        } else {
            dtVarF = aiVar.g() != null ? dt.PRIMARY_AND_SECONDARY_PLACED : dt.ONLY_PRIMARY_PLACED;
        }
        if (aiVar.g() != null && !o(aiVar)) {
            aiVar.m(dtVarF.f31729g);
        }
        if (aiVar.h() != null) {
            aiVar.n(dtVarF.f31730h);
        }
        if (dtVarF.f31728f) {
            com.google.android.libraries.navigation.internal.pj.c cVar = sVar.f31847g;
            boolean z8 = dtVarF.f31729g;
            boolean z9 = dtVarF.f31730h;
            com.google.android.libraries.navigation.internal.pi.b bVarF = aiVar.f();
            com.google.android.libraries.navigation.internal.pi.b bVarG = aiVar.g();
            com.google.android.libraries.navigation.internal.pi.b bVarH = aiVar instanceof ax ? ((ax) aiVar).h() : null;
            if (bVarF.e(cVar.f31920b)) {
                dvVar = dv.PLACED_IN_IMPRESSED_AREA;
            } else if (z8) {
                com.google.android.libraries.navigation.internal.ya.ar.q(bVarG);
                if (bVarG.e(cVar.f31920b)) {
                    dvVar = dv.PLACED_IN_IMPRESSED_AREA;
                } else if (z9 || bVarH == null || !bVarH.e(cVar.f31920b)) {
                    dvVar = dv.PLACED_OUTSIDE_IMPRESSED_AREA;
                } else {
                    dvVar = dv.PLACED_IN_IMPRESSED_AREA;
                }
            } else {
                if (z9) {
                }
                dvVar = dv.PLACED_OUTSIDE_IMPRESSED_AREA;
            }
        } else {
            dvVar = dv.TRUMPED;
        }
        com.google.android.libraries.navigation.internal.ya.an anVarI = dvVar.f31738e ? com.google.android.libraries.navigation.internal.ya.an.i(aiVar) : com.google.android.libraries.navigation.internal.ya.a.f39427a;
        t tVar2 = new t();
        tVar2.c(aiVar.A());
        tVar2.e(dvVar);
        tVar2.d(1);
        tVar2.f31848a = anVarI;
        ea eaVarA = tVar2.a();
        if (((u) eaVarA).f31853b.f31738e) {
            return eaVarA;
        }
        t tVar3 = new t(eaVarA);
        tVar3.e(dv.TRUMPED);
        return tVar3.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r0.f31795b >= r0.f31794a.c()) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.google.android.libraries.navigation.internal.pf.ea j(com.google.android.libraries.navigation.internal.pf.dy r4, com.google.android.libraries.navigation.internal.pf.ej r5, com.google.android.libraries.navigation.internal.pf.aa r6) throws java.lang.Throwable {
        /*
            r3 = this;
            com.google.android.libraries.navigation.internal.ace.ed r0 = r5.n()
            int r0 = com.google.android.libraries.navigation.internal.pf.es.b(r0)
            if (r0 == 0) goto L47
            r1 = r6
            com.google.android.libraries.navigation.internal.pf.es r1 = (com.google.android.libraries.navigation.internal.pf.es) r1
            com.google.android.libraries.navigation.internal.afa.bj r2 = r1.f31789a
            boolean r2 = r2.c(r0)
            if (r2 != 0) goto L16
            goto L47
        L16:
            com.google.android.libraries.navigation.internal.pf.er r2 = r1.c(r5)
            if (r2 == 0) goto L36
            com.google.android.libraries.navigation.internal.afa.bj r1 = r1.f31789a
            java.lang.Object r0 = r1.p(r0)
            com.google.android.libraries.navigation.internal.pf.et r0 = (com.google.android.libraries.navigation.internal.pf.et) r0
            com.google.android.libraries.navigation.internal.yc.fu r1 = r0.f31796c
            boolean r1 = r1.contains(r2)
            if (r1 != 0) goto L47
            int r1 = r0.f31795b
            com.google.android.libraries.navigation.internal.nu.aa r0 = r0.f31794a
            int r0 = r0.c()
            if (r1 < r0) goto L47
        L36:
            com.google.android.libraries.navigation.internal.pf.t r4 = new com.google.android.libraries.navigation.internal.pf.t
            r4.<init>()
            r6 = 2
            r4.f(r6)
            r4.c(r5)
            com.google.android.libraries.navigation.internal.pf.ea r4 = r4.a()
            return r4
        L47:
            com.google.android.libraries.navigation.internal.pf.ea r4 = r3.k(r4, r5)
            com.google.android.libraries.navigation.internal.pf.dv r0 = r4.a()
            boolean r0 = r0.f31738e
            if (r0 == 0) goto L58
            int r0 = com.google.android.libraries.navigation.internal.op.a.f30135a
            r6.a(r5)
        L58:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.pf.ec.j(com.google.android.libraries.navigation.internal.pf.dy, com.google.android.libraries.navigation.internal.pf.ej, com.google.android.libraries.navigation.internal.pf.aa):com.google.android.libraries.navigation.internal.pf.ea");
    }

    /* JADX WARN: Code duplicated, block: B:113:0x02af  */
    /* JADX WARN: Code duplicated, block: B:115:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:116:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:118:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:121:0x02e5 A[Catch: all -> 0x02e8, TryCatch #2 {all -> 0x02e8, blocks: (B:119:0x02db, B:121:0x02e5, B:125:0x02ed, B:128:0x0306, B:132:0x031c, B:142:0x0343, B:147:0x0352, B:150:0x0362), top: B:226:0x02db }] */
    /* JADX WARN: Code duplicated, block: B:127:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:128:0x0306 A[Catch: all -> 0x02e8, TRY_LEAVE, TryCatch #2 {all -> 0x02e8, blocks: (B:119:0x02db, B:121:0x02e5, B:125:0x02ed, B:128:0x0306, B:132:0x031c, B:142:0x0343, B:147:0x0352, B:150:0x0362), top: B:226:0x02db }] */
    /* JADX WARN: Code duplicated, block: B:140:0x033d A[Catch: all -> 0x03a4, TRY_LEAVE, TryCatch #1 {all -> 0x03a4, blocks: (B:130:0x0316, B:135:0x0323, B:138:0x032c, B:140:0x033d, B:145:0x034a, B:148:0x0354, B:161:0x0377, B:166:0x0398, B:171:0x03a9, B:172:0x03af, B:174:0x03b5, B:180:0x03cd, B:182:0x03d5, B:184:0x03db, B:193:0x040a, B:177:0x03c6, B:194:0x0449), top: B:225:0x0316 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0343 A[Catch: all -> 0x02e8, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x02e8, blocks: (B:119:0x02db, B:121:0x02e5, B:125:0x02ed, B:128:0x0306, B:132:0x031c, B:142:0x0343, B:147:0x0352, B:150:0x0362), top: B:226:0x02db }] */
    /* JADX WARN: Code duplicated, block: B:145:0x034a A[Catch: all -> 0x03a4, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x03a4, blocks: (B:130:0x0316, B:135:0x0323, B:138:0x032c, B:140:0x033d, B:145:0x034a, B:148:0x0354, B:161:0x0377, B:166:0x0398, B:171:0x03a9, B:172:0x03af, B:174:0x03b5, B:180:0x03cd, B:182:0x03d5, B:184:0x03db, B:193:0x040a, B:177:0x03c6, B:194:0x0449), top: B:225:0x0316 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x0352 A[Catch: all -> 0x02e8, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x02e8, blocks: (B:119:0x02db, B:121:0x02e5, B:125:0x02ed, B:128:0x0306, B:132:0x031c, B:142:0x0343, B:147:0x0352, B:150:0x0362), top: B:226:0x02db }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0362 A[Catch: all -> 0x02e8, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x02e8, blocks: (B:119:0x02db, B:121:0x02e5, B:125:0x02ed, B:128:0x0306, B:132:0x031c, B:142:0x0343, B:147:0x0352, B:150:0x0362), top: B:226:0x02db }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0366  */
    /* JADX WARN: Code duplicated, block: B:154:0x0369  */
    /* JADX WARN: Code duplicated, block: B:156:0x036c  */
    /* JADX WARN: Code duplicated, block: B:158:0x036f  */
    /* JADX WARN: Code duplicated, block: B:159:0x0372  */
    /* JADX WARN: Code duplicated, block: B:160:0x0375  */
    /* JADX WARN: Code duplicated, block: B:163:0x0391  */
    /* JADX WARN: Code duplicated, block: B:164:0x0394  */
    /* JADX WARN: Code duplicated, block: B:166:0x0398 A[Catch: all -> 0x03a4, TryCatch #1 {all -> 0x03a4, blocks: (B:130:0x0316, B:135:0x0323, B:138:0x032c, B:140:0x033d, B:145:0x034a, B:148:0x0354, B:161:0x0377, B:166:0x0398, B:171:0x03a9, B:172:0x03af, B:174:0x03b5, B:180:0x03cd, B:182:0x03d5, B:184:0x03db, B:193:0x040a, B:177:0x03c6, B:194:0x0449), top: B:225:0x0316 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x03a9 A[Catch: all -> 0x03a4, TryCatch #1 {all -> 0x03a4, blocks: (B:130:0x0316, B:135:0x0323, B:138:0x032c, B:140:0x033d, B:145:0x034a, B:148:0x0354, B:161:0x0377, B:166:0x0398, B:171:0x03a9, B:172:0x03af, B:174:0x03b5, B:180:0x03cd, B:182:0x03d5, B:184:0x03db, B:193:0x040a, B:177:0x03c6, B:194:0x0449), top: B:225:0x0316 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x03b5 A[Catch: all -> 0x03a4, TryCatch #1 {all -> 0x03a4, blocks: (B:130:0x0316, B:135:0x0323, B:138:0x032c, B:140:0x033d, B:145:0x034a, B:148:0x0354, B:161:0x0377, B:166:0x0398, B:171:0x03a9, B:172:0x03af, B:174:0x03b5, B:180:0x03cd, B:182:0x03d5, B:184:0x03db, B:193:0x040a, B:177:0x03c6, B:194:0x0449), top: B:225:0x0316 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x03c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:177:0x03c6 A[Catch: all -> 0x03a4, TryCatch #1 {all -> 0x03a4, blocks: (B:130:0x0316, B:135:0x0323, B:138:0x032c, B:140:0x033d, B:145:0x034a, B:148:0x0354, B:161:0x0377, B:166:0x0398, B:171:0x03a9, B:172:0x03af, B:174:0x03b5, B:180:0x03cd, B:182:0x03d5, B:184:0x03db, B:193:0x040a, B:177:0x03c6, B:194:0x0449), top: B:225:0x0316 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x03d5 A[Catch: all -> 0x03a4, TryCatch #1 {all -> 0x03a4, blocks: (B:130:0x0316, B:135:0x0323, B:138:0x032c, B:140:0x033d, B:145:0x034a, B:148:0x0354, B:161:0x0377, B:166:0x0398, B:171:0x03a9, B:172:0x03af, B:174:0x03b5, B:180:0x03cd, B:182:0x03d5, B:184:0x03db, B:193:0x040a, B:177:0x03c6, B:194:0x0449), top: B:225:0x0316 }] */
    /* JADX WARN: Code duplicated, block: B:191:0x0406 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:194:0x0449 A[Catch: all -> 0x03a4, TRY_LEAVE, TryCatch #1 {all -> 0x03a4, blocks: (B:130:0x0316, B:135:0x0323, B:138:0x032c, B:140:0x033d, B:145:0x034a, B:148:0x0354, B:161:0x0377, B:166:0x0398, B:171:0x03a9, B:172:0x03af, B:174:0x03b5, B:180:0x03cd, B:182:0x03d5, B:184:0x03db, B:193:0x040a, B:177:0x03c6, B:194:0x0449), top: B:225:0x0316 }] */
    /* JADX WARN: Code duplicated, block: B:195:0x044a  */
    /* JADX WARN: Code duplicated, block: B:197:0x0451  */
    /* JADX WARN: Code duplicated, block: B:199:0x0456  */
    /* JADX WARN: Code duplicated, block: B:200:0x0461  */
    /* JADX WARN: Code duplicated, block: B:207:0x0473  */
    /* JADX WARN: Code duplicated, block: B:209:0x0478  */
    /* JADX WARN: Code duplicated, block: B:210:0x048a  */
    /* JADX WARN: Code duplicated, block: B:212:0x0496  */
    /* JADX WARN: Code duplicated, block: B:213:0x049d  */
    /* JADX WARN: Code duplicated, block: B:216:0x04af  */
    /* JADX WARN: Code duplicated, block: B:218:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:225:0x0316 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x03fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x03fa A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:37:0x0132  */
    /* JADX WARN: Code duplicated, block: B:40:0x0139  */
    /* JADX WARN: Code duplicated, block: B:41:0x0142  */
    /* JADX WARN: Code duplicated, block: B:43:0x014d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0169  */
    /* JADX WARN: Code duplicated, block: B:57:0x016f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0185  */
    /* JADX WARN: Code duplicated, block: B:60:0x0192  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:70:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:71:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:78:0x01de  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:86:0x0205 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:89:0x0222  */
    /* JADX WARN: Code duplicated, block: B:91:0x0228  */
    /* JADX WARN: Code duplicated, block: B:92:0x022d  */
    /* JADX WARN: Code duplicated, block: B:95:0x023a  */
    private final ea k(dy dyVar, ej ejVar) throws Throwable {
        du duVarG;
        com.google.android.libraries.navigation.internal.ya.an anVar;
        ai aiVarE;
        ec ecVar;
        int i7;
        int i8;
        ea eaVarH;
        Object objA;
        com.google.android.libraries.navigation.internal.ph.d dVar;
        int i9;
        int iH;
        cu cuVar;
        com.google.android.libraries.navigation.internal.nk.d dVarB;
        as asVar;
        com.google.android.libraries.navigation.internal.ace.dt dtVar;
        com.google.android.libraries.navigation.internal.pk.g gVar;
        com.google.android.libraries.navigation.internal.pm.b bVar;
        com.google.android.libraries.navigation.internal.ps.ai aiVarA;
        com.google.android.libraries.navigation.internal.ps.ai aiVarA2;
        gm gmVar;
        float fA;
        int iA;
        int i10;
        float fA2;
        String str;
        boolean zIsEmpty;
        String str2;
        Iterator it;
        com.google.android.libraries.navigation.internal.pm.b bVar2;
        com.google.android.libraries.navigation.internal.ace.dp dpVar;
        com.google.android.libraries.navigation.internal.pk.e eVar;
        com.google.android.libraries.navigation.internal.ps.ai aiVarA3;
        Object objC;
        ai aiVarE2;
        ax axVar;
        s sVar;
        int i11;
        ax axVar2;
        com.google.android.libraries.navigation.internal.nu.ba baVarA;
        com.google.android.libraries.navigation.internal.ace.ed edVarN;
        com.google.android.libraries.navigation.internal.adh.bh bhVar;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS;
        ea eaVarH2;
        boolean z6;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS2;
        Object objK;
        Object objC2;
        com.google.android.libraries.navigation.internal.acj.s sVar2;
        com.google.android.libraries.navigation.internal.acj.s sVar3;
        boolean zU;
        com.google.android.libraries.navigation.internal.pi.b bVarG;
        int i12;
        com.google.android.libraries.navigation.internal.nk.d dVarB2;
        if (ejVar.g().h()) {
            s sVar4 = (s) dyVar;
            if (p(sVar4.f31841a.u().f30063l) && com.google.android.libraries.navigation.internal.ps.ay.f(4, ejVar.n().f11874h)) {
                ejVar.n();
                t tVar = new t();
                tVar.f(5);
                tVar.c(ejVar);
                objC = tVar.a();
            } else {
                du duVarG2 = g(dyVar, ejVar);
                com.google.android.libraries.navigation.internal.ya.an anVar2 = duVarG2.f31732b;
                if (anVar2.g()) {
                    objC = anVar2.c();
                } else {
                    com.google.android.libraries.navigation.internal.ps.c cVar = ((m) ejVar.g()).f31816a;
                    com.google.android.libraries.navigation.internal.ya.ar.q(cVar);
                    cu cuVar2 = this.B;
                    if (ejVar.am() || !ejVar.g().h()) {
                        aiVarE2 = e(duVarG2.f31731a);
                        if (aiVarE2 != null || (aiVarE2 instanceof ax)) {
                            axVar = (ax) aiVarE2;
                            if (axVar == null) {
                                cb cbVar = this.f31762q;
                                com.google.android.libraries.navigation.internal.ph.d dVar2 = sVar4.f31844d;
                                int iH2 = dyVar.h();
                                int i13 = duVarG2.f31731a;
                                boolean z7 = this.D;
                                dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("LabelFactory.createPointLabel");
                                try {
                                    sVar = sVar4;
                                    i11 = 1;
                                    ca caVarA = cbVar.f31597f.a(ejVar, iH2, i13, cbVar.f31594c, cbVar.f31593b, cbVar.f31595d, cbVar.f31596e, cbVar.f31592a, dVar2, z7);
                                    if (dVarB2 != null) {
                                        Trace.endSection();
                                    }
                                    axVar2 = caVarA.f31591c;
                                    if (axVar2 != null) {
                                        this.F++;
                                        axVar2.C(1);
                                    } else if (((s) dyVar).f31846f.o() && caVarA == ca.f31590b) {
                                        this.f31761p.c(duVarG2.f31731a);
                                    }
                                    if (axVar2 == null) {
                                        ejVar.n();
                                        t tVar2 = new t();
                                        tVar2.f(8);
                                        tVar2.c(ejVar);
                                        objC = tVar2.a();
                                    } else {
                                        baVarA = this.I.a(ejVar.n());
                                        if (baVarA != null) {
                                            axVar2.l(baVarA, false);
                                        }
                                        edVarN = ejVar.n();
                                        bhVar = com.google.android.libraries.navigation.internal.acj.k.f12999a;
                                        bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                                        edVarN.h(bhVarS);
                                        if (edVarN.A.n(bhVarS.f15126d)) {
                                            bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                                            edVarN.h(bhVarS2);
                                            objK = edVarN.A.k(bhVarS2.f15126d);
                                            if (objK == null) {
                                                objC2 = bhVarS2.f15124b;
                                            } else {
                                                objC2 = bhVarS2.c(objK);
                                            }
                                            sVar2 = ((com.google.android.libraries.navigation.internal.acj.x) objC2).f13039h;
                                            if (sVar2 == null) {
                                                sVar3 = com.google.android.libraries.navigation.internal.acj.s.f13015a;
                                            } else {
                                                sVar3 = sVar2;
                                            }
                                            if ((sVar3.f13017b & 2) == 0) {
                                                if (ejVar.A()) {
                                                    eaVarH2 = i(dyVar, axVar2);
                                                } else {
                                                    eaVarH2 = h(dyVar, axVar2);
                                                }
                                                z6 = ((u) eaVarH2).f31853b.f31738e;
                                                objC = eaVarH2;
                                                if (!z6) {
                                                    axVar2.D(i11);
                                                    return eaVarH2;
                                                }
                                            } else {
                                                if (sVar2 == null) {
                                                    sVar2 = com.google.android.libraries.navigation.internal.acj.s.f13015a;
                                                }
                                                if (sVar2.f13018c != 0) {
                                                    zU = axVar2.u(this.B, sVar.f31841a);
                                                    bVarG = axVar2.g();
                                                    if (bVarG == null && bVarG.e(sVar.f31847g.f31920b)) {
                                                        i12 = i11;
                                                    } else {
                                                        i12 = 0;
                                                    }
                                                    boolean zE = axVar2.f31428q.e(sVar.f31847g.f31920b);
                                                    if (zU || zE || i12 != 0) {
                                                        if (ejVar.A()) {
                                                            eaVarH2 = i(dyVar, axVar2);
                                                        } else {
                                                            eaVarH2 = h(dyVar, axVar2);
                                                        }
                                                        z6 = ((u) eaVarH2).f31853b.f31738e;
                                                        objC = eaVarH2;
                                                        if (!z6) {
                                                            axVar2.D(i11);
                                                            return eaVarH2;
                                                        }
                                                    } else {
                                                        axVar2.D(i11);
                                                        ejVar.n();
                                                        t tVar3 = new t();
                                                        tVar3.f(10);
                                                        tVar3.c(ejVar);
                                                        objC = tVar3.a();
                                                    }
                                                } else {
                                                    if (ejVar.A()) {
                                                        eaVarH2 = i(dyVar, axVar2);
                                                    } else {
                                                        eaVarH2 = h(dyVar, axVar2);
                                                    }
                                                    z6 = ((u) eaVarH2).f31853b.f31738e;
                                                    objC = eaVarH2;
                                                    if (!z6) {
                                                        axVar2.D(i11);
                                                        return eaVarH2;
                                                    }
                                                }
                                            }
                                        } else {
                                            if (ejVar.A()) {
                                                eaVarH2 = i(dyVar, axVar2);
                                            } else {
                                                eaVarH2 = h(dyVar, axVar2);
                                            }
                                            z6 = ((u) eaVarH2).f31853b.f31738e;
                                            objC = eaVarH2;
                                            if (!z6) {
                                                axVar2.D(i11);
                                                return eaVarH2;
                                            }
                                        }
                                    }
                                } catch (Throwable th) {
                                    if (dVarB2 == null) {
                                        throw th;
                                    }
                                    try {
                                        Trace.endSection();
                                        throw th;
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                        throw th;
                                    }
                                }
                            } else {
                                sVar = sVar4;
                                i11 = 1;
                            }
                            axVar2 = axVar;
                            if (axVar2 == null) {
                                ejVar.n();
                                t tVar4 = new t();
                                tVar4.f(8);
                                tVar4.c(ejVar);
                                objC = tVar4.a();
                            } else {
                                baVarA = this.I.a(ejVar.n());
                                if (baVarA != null) {
                                    axVar2.l(baVarA, false);
                                }
                                edVarN = ejVar.n();
                                bhVar = com.google.android.libraries.navigation.internal.acj.k.f12999a;
                                bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                                edVarN.h(bhVarS);
                                if (edVarN.A.n(bhVarS.f15126d)) {
                                    if (ejVar.A()) {
                                        eaVarH2 = i(dyVar, axVar2);
                                    } else {
                                        eaVarH2 = h(dyVar, axVar2);
                                    }
                                    z6 = ((u) eaVarH2).f31853b.f31738e;
                                    objC = eaVarH2;
                                    if (!z6) {
                                        axVar2.D(i11);
                                        return eaVarH2;
                                    }
                                } else {
                                    bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                                    edVarN.h(bhVarS2);
                                    objK = edVarN.A.k(bhVarS2.f15126d);
                                    if (objK == null) {
                                        objC2 = bhVarS2.f15124b;
                                    } else {
                                        objC2 = bhVarS2.c(objK);
                                    }
                                    sVar2 = ((com.google.android.libraries.navigation.internal.acj.x) objC2).f13039h;
                                    if (sVar2 == null) {
                                        sVar3 = com.google.android.libraries.navigation.internal.acj.s.f13015a;
                                    } else {
                                        sVar3 = sVar2;
                                    }
                                    if ((sVar3.f13017b & 2) == 0) {
                                        if (ejVar.A()) {
                                            eaVarH2 = i(dyVar, axVar2);
                                        } else {
                                            eaVarH2 = h(dyVar, axVar2);
                                        }
                                        z6 = ((u) eaVarH2).f31853b.f31738e;
                                        objC = eaVarH2;
                                        if (!z6) {
                                            axVar2.D(i11);
                                            return eaVarH2;
                                        }
                                    } else {
                                        if (sVar2 == null) {
                                            sVar2 = com.google.android.libraries.navigation.internal.acj.s.f13015a;
                                        }
                                        if (sVar2.f13018c != 0) {
                                            zU = axVar2.u(this.B, sVar.f31841a);
                                            bVarG = axVar2.g();
                                            if (bVarG == null) {
                                                i12 = 0;
                                            } else {
                                                i12 = 0;
                                            }
                                            boolean zE2 = axVar2.f31428q.e(sVar.f31847g.f31920b);
                                            if (zU) {
                                                if (ejVar.A()) {
                                                    eaVarH2 = i(dyVar, axVar2);
                                                } else {
                                                    eaVarH2 = h(dyVar, axVar2);
                                                }
                                                z6 = ((u) eaVarH2).f31853b.f31738e;
                                                objC = eaVarH2;
                                                if (!z6) {
                                                    axVar2.D(i11);
                                                    return eaVarH2;
                                                }
                                            } else {
                                                if (ejVar.A()) {
                                                    eaVarH2 = i(dyVar, axVar2);
                                                } else {
                                                    eaVarH2 = h(dyVar, axVar2);
                                                }
                                                z6 = ((u) eaVarH2).f31853b.f31738e;
                                                objC = eaVarH2;
                                                if (!z6) {
                                                    axVar2.D(i11);
                                                    return eaVarH2;
                                                }
                                            }
                                        } else {
                                            if (ejVar.A()) {
                                                eaVarH2 = i(dyVar, axVar2);
                                            } else {
                                                eaVarH2 = h(dyVar, axVar2);
                                            }
                                            z6 = ((u) eaVarH2).f31853b.f31738e;
                                            objC = eaVarH2;
                                            if (!z6) {
                                                axVar2.D(i11);
                                                return eaVarH2;
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            aiVarE2.D(1);
                            ejVar.n();
                            t tVar5 = new t();
                            tVar5.f(6);
                            tVar5.c(ejVar);
                            objC = tVar5.a();
                        }
                    } else {
                        float[] fArr = cuVar2.f31665i;
                        if (com.google.android.libraries.navigation.internal.oj.j.m(sVar4.f31841a, cVar.f32601a, fArr)) {
                            float f7 = fArr[0];
                            float f8 = fArr[1];
                            float fL = sVar4.f31841a.l() * 0.5f;
                            com.google.android.libraries.navigation.internal.pi.b bVar3 = new com.google.android.libraries.navigation.internal.pi.b();
                            bVar3.g(f7, f8, 0.0d, fL, fL);
                            if (sVar4.f31847g.b(new com.google.android.libraries.navigation.internal.pj.d(ejVar, bVar3), f31749j, ejVar.A() ? 2 : 1)) {
                                aiVarE2 = e(duVarG2.f31731a);
                                if (aiVarE2 != null) {
                                    axVar = (ax) aiVarE2;
                                    if (axVar == null) {
                                        cb cbVar2 = this.f31762q;
                                        com.google.android.libraries.navigation.internal.ph.d dVar3 = sVar4.f31844d;
                                        int iH3 = dyVar.h();
                                        int i14 = duVarG2.f31731a;
                                        boolean z8 = this.D;
                                        dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("LabelFactory.createPointLabel");
                                        sVar = sVar4;
                                        i11 = 1;
                                        ca caVarA2 = cbVar2.f31597f.a(ejVar, iH3, i14, cbVar2.f31594c, cbVar2.f31593b, cbVar2.f31595d, cbVar2.f31596e, cbVar2.f31592a, dVar3, z8);
                                        if (dVarB2 != null) {
                                            Trace.endSection();
                                        }
                                        axVar2 = caVarA2.f31591c;
                                        if (axVar2 != null) {
                                            this.F++;
                                            axVar2.C(1);
                                        } else if (((s) dyVar).f31846f.o()) {
                                            this.f31761p.c(duVarG2.f31731a);
                                        }
                                        if (axVar2 == null) {
                                            ejVar.n();
                                            t tVar6 = new t();
                                            tVar6.f(8);
                                            tVar6.c(ejVar);
                                            objC = tVar6.a();
                                        } else {
                                            baVarA = this.I.a(ejVar.n());
                                            if (baVarA != null) {
                                                axVar2.l(baVarA, false);
                                            }
                                            edVarN = ejVar.n();
                                            bhVar = com.google.android.libraries.navigation.internal.acj.k.f12999a;
                                            bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                                            edVarN.h(bhVarS);
                                            if (edVarN.A.n(bhVarS.f15126d)) {
                                                if (ejVar.A()) {
                                                    eaVarH2 = i(dyVar, axVar2);
                                                } else {
                                                    eaVarH2 = h(dyVar, axVar2);
                                                }
                                                z6 = ((u) eaVarH2).f31853b.f31738e;
                                                objC = eaVarH2;
                                                if (!z6) {
                                                    axVar2.D(i11);
                                                    return eaVarH2;
                                                }
                                            } else {
                                                bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                                                edVarN.h(bhVarS2);
                                                objK = edVarN.A.k(bhVarS2.f15126d);
                                                if (objK == null) {
                                                    objC2 = bhVarS2.f15124b;
                                                } else {
                                                    objC2 = bhVarS2.c(objK);
                                                }
                                                sVar2 = ((com.google.android.libraries.navigation.internal.acj.x) objC2).f13039h;
                                                if (sVar2 == null) {
                                                    sVar3 = com.google.android.libraries.navigation.internal.acj.s.f13015a;
                                                } else {
                                                    sVar3 = sVar2;
                                                }
                                                if ((sVar3.f13017b & 2) == 0) {
                                                    if (ejVar.A()) {
                                                        eaVarH2 = i(dyVar, axVar2);
                                                    } else {
                                                        eaVarH2 = h(dyVar, axVar2);
                                                    }
                                                    z6 = ((u) eaVarH2).f31853b.f31738e;
                                                    objC = eaVarH2;
                                                    if (!z6) {
                                                        axVar2.D(i11);
                                                        return eaVarH2;
                                                    }
                                                } else {
                                                    if (sVar2 == null) {
                                                        sVar2 = com.google.android.libraries.navigation.internal.acj.s.f13015a;
                                                    }
                                                    if (sVar2.f13018c != 0) {
                                                        zU = axVar2.u(this.B, sVar.f31841a);
                                                        bVarG = axVar2.g();
                                                        if (bVarG == null) {
                                                            i12 = 0;
                                                        } else {
                                                            i12 = 0;
                                                        }
                                                        boolean zE3 = axVar2.f31428q.e(sVar.f31847g.f31920b);
                                                        if (zU) {
                                                            if (ejVar.A()) {
                                                                eaVarH2 = i(dyVar, axVar2);
                                                            } else {
                                                                eaVarH2 = h(dyVar, axVar2);
                                                            }
                                                            z6 = ((u) eaVarH2).f31853b.f31738e;
                                                            objC = eaVarH2;
                                                            if (!z6) {
                                                                axVar2.D(i11);
                                                                return eaVarH2;
                                                            }
                                                        } else {
                                                            if (ejVar.A()) {
                                                                eaVarH2 = i(dyVar, axVar2);
                                                            } else {
                                                                eaVarH2 = h(dyVar, axVar2);
                                                            }
                                                            z6 = ((u) eaVarH2).f31853b.f31738e;
                                                            objC = eaVarH2;
                                                            if (!z6) {
                                                                axVar2.D(i11);
                                                                return eaVarH2;
                                                            }
                                                        }
                                                    } else {
                                                        if (ejVar.A()) {
                                                            eaVarH2 = i(dyVar, axVar2);
                                                        } else {
                                                            eaVarH2 = h(dyVar, axVar2);
                                                        }
                                                        z6 = ((u) eaVarH2).f31853b.f31738e;
                                                        objC = eaVarH2;
                                                        if (!z6) {
                                                            axVar2.D(i11);
                                                            return eaVarH2;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        sVar = sVar4;
                                        i11 = 1;
                                    }
                                    axVar2 = axVar;
                                    if (axVar2 == null) {
                                        ejVar.n();
                                        t tVar7 = new t();
                                        tVar7.f(8);
                                        tVar7.c(ejVar);
                                        objC = tVar7.a();
                                    } else {
                                        baVarA = this.I.a(ejVar.n());
                                        if (baVarA != null) {
                                            axVar2.l(baVarA, false);
                                        }
                                        edVarN = ejVar.n();
                                        bhVar = com.google.android.libraries.navigation.internal.acj.k.f12999a;
                                        bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                                        edVarN.h(bhVarS);
                                        if (edVarN.A.n(bhVarS.f15126d)) {
                                            if (ejVar.A()) {
                                                eaVarH2 = i(dyVar, axVar2);
                                            } else {
                                                eaVarH2 = h(dyVar, axVar2);
                                            }
                                            z6 = ((u) eaVarH2).f31853b.f31738e;
                                            objC = eaVarH2;
                                            if (!z6) {
                                                axVar2.D(i11);
                                                return eaVarH2;
                                            }
                                        } else {
                                            bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                                            edVarN.h(bhVarS2);
                                            objK = edVarN.A.k(bhVarS2.f15126d);
                                            if (objK == null) {
                                                objC2 = bhVarS2.f15124b;
                                            } else {
                                                objC2 = bhVarS2.c(objK);
                                            }
                                            sVar2 = ((com.google.android.libraries.navigation.internal.acj.x) objC2).f13039h;
                                            if (sVar2 == null) {
                                                sVar3 = com.google.android.libraries.navigation.internal.acj.s.f13015a;
                                            } else {
                                                sVar3 = sVar2;
                                            }
                                            if ((sVar3.f13017b & 2) == 0) {
                                                if (ejVar.A()) {
                                                    eaVarH2 = i(dyVar, axVar2);
                                                } else {
                                                    eaVarH2 = h(dyVar, axVar2);
                                                }
                                                z6 = ((u) eaVarH2).f31853b.f31738e;
                                                objC = eaVarH2;
                                                if (!z6) {
                                                    axVar2.D(i11);
                                                    return eaVarH2;
                                                }
                                            } else {
                                                if (sVar2 == null) {
                                                    sVar2 = com.google.android.libraries.navigation.internal.acj.s.f13015a;
                                                }
                                                if (sVar2.f13018c != 0) {
                                                    zU = axVar2.u(this.B, sVar.f31841a);
                                                    bVarG = axVar2.g();
                                                    if (bVarG == null) {
                                                        i12 = 0;
                                                    } else {
                                                        i12 = 0;
                                                    }
                                                    boolean zE4 = axVar2.f31428q.e(sVar.f31847g.f31920b);
                                                    if (zU) {
                                                        if (ejVar.A()) {
                                                            eaVarH2 = i(dyVar, axVar2);
                                                        } else {
                                                            eaVarH2 = h(dyVar, axVar2);
                                                        }
                                                        z6 = ((u) eaVarH2).f31853b.f31738e;
                                                        objC = eaVarH2;
                                                        if (!z6) {
                                                            axVar2.D(i11);
                                                            return eaVarH2;
                                                        }
                                                    } else {
                                                        if (ejVar.A()) {
                                                            eaVarH2 = i(dyVar, axVar2);
                                                        } else {
                                                            eaVarH2 = h(dyVar, axVar2);
                                                        }
                                                        z6 = ((u) eaVarH2).f31853b.f31738e;
                                                        objC = eaVarH2;
                                                        if (!z6) {
                                                            axVar2.D(i11);
                                                            return eaVarH2;
                                                        }
                                                    }
                                                } else {
                                                    if (ejVar.A()) {
                                                        eaVarH2 = i(dyVar, axVar2);
                                                    } else {
                                                        eaVarH2 = h(dyVar, axVar2);
                                                    }
                                                    z6 = ((u) eaVarH2).f31853b.f31738e;
                                                    objC = eaVarH2;
                                                    if (!z6) {
                                                        axVar2.D(i11);
                                                        return eaVarH2;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    axVar = (ax) aiVarE2;
                                    if (axVar == null) {
                                        cb cbVar3 = this.f31762q;
                                        com.google.android.libraries.navigation.internal.ph.d dVar4 = sVar4.f31844d;
                                        int iH4 = dyVar.h();
                                        int i15 = duVarG2.f31731a;
                                        boolean z9 = this.D;
                                        dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("LabelFactory.createPointLabel");
                                        sVar = sVar4;
                                        i11 = 1;
                                        ca caVarA3 = cbVar3.f31597f.a(ejVar, iH4, i15, cbVar3.f31594c, cbVar3.f31593b, cbVar3.f31595d, cbVar3.f31596e, cbVar3.f31592a, dVar4, z9);
                                        if (dVarB2 != null) {
                                            Trace.endSection();
                                        }
                                        axVar2 = caVarA3.f31591c;
                                        if (axVar2 != null) {
                                            this.F++;
                                            axVar2.C(1);
                                        } else if (((s) dyVar).f31846f.o()) {
                                            this.f31761p.c(duVarG2.f31731a);
                                        }
                                        if (axVar2 == null) {
                                            ejVar.n();
                                            t tVar8 = new t();
                                            tVar8.f(8);
                                            tVar8.c(ejVar);
                                            objC = tVar8.a();
                                        } else {
                                            baVarA = this.I.a(ejVar.n());
                                            if (baVarA != null) {
                                                axVar2.l(baVarA, false);
                                            }
                                            edVarN = ejVar.n();
                                            bhVar = com.google.android.libraries.navigation.internal.acj.k.f12999a;
                                            bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                                            edVarN.h(bhVarS);
                                            if (edVarN.A.n(bhVarS.f15126d)) {
                                                if (ejVar.A()) {
                                                    eaVarH2 = i(dyVar, axVar2);
                                                } else {
                                                    eaVarH2 = h(dyVar, axVar2);
                                                }
                                                z6 = ((u) eaVarH2).f31853b.f31738e;
                                                objC = eaVarH2;
                                                if (!z6) {
                                                    axVar2.D(i11);
                                                    return eaVarH2;
                                                }
                                            } else {
                                                bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                                                edVarN.h(bhVarS2);
                                                objK = edVarN.A.k(bhVarS2.f15126d);
                                                if (objK == null) {
                                                    objC2 = bhVarS2.f15124b;
                                                } else {
                                                    objC2 = bhVarS2.c(objK);
                                                }
                                                sVar2 = ((com.google.android.libraries.navigation.internal.acj.x) objC2).f13039h;
                                                if (sVar2 == null) {
                                                    sVar3 = com.google.android.libraries.navigation.internal.acj.s.f13015a;
                                                } else {
                                                    sVar3 = sVar2;
                                                }
                                                if ((sVar3.f13017b & 2) == 0) {
                                                    if (ejVar.A()) {
                                                        eaVarH2 = i(dyVar, axVar2);
                                                    } else {
                                                        eaVarH2 = h(dyVar, axVar2);
                                                    }
                                                    z6 = ((u) eaVarH2).f31853b.f31738e;
                                                    objC = eaVarH2;
                                                    if (!z6) {
                                                        axVar2.D(i11);
                                                        return eaVarH2;
                                                    }
                                                } else {
                                                    if (sVar2 == null) {
                                                        sVar2 = com.google.android.libraries.navigation.internal.acj.s.f13015a;
                                                    }
                                                    if (sVar2.f13018c != 0) {
                                                        zU = axVar2.u(this.B, sVar.f31841a);
                                                        bVarG = axVar2.g();
                                                        if (bVarG == null) {
                                                            i12 = 0;
                                                        } else {
                                                            i12 = 0;
                                                        }
                                                        boolean zE5 = axVar2.f31428q.e(sVar.f31847g.f31920b);
                                                        if (zU) {
                                                            if (ejVar.A()) {
                                                                eaVarH2 = i(dyVar, axVar2);
                                                            } else {
                                                                eaVarH2 = h(dyVar, axVar2);
                                                            }
                                                            z6 = ((u) eaVarH2).f31853b.f31738e;
                                                            objC = eaVarH2;
                                                            if (!z6) {
                                                                axVar2.D(i11);
                                                                return eaVarH2;
                                                            }
                                                        } else {
                                                            if (ejVar.A()) {
                                                                eaVarH2 = i(dyVar, axVar2);
                                                            } else {
                                                                eaVarH2 = h(dyVar, axVar2);
                                                            }
                                                            z6 = ((u) eaVarH2).f31853b.f31738e;
                                                            objC = eaVarH2;
                                                            if (!z6) {
                                                                axVar2.D(i11);
                                                                return eaVarH2;
                                                            }
                                                        }
                                                    } else {
                                                        if (ejVar.A()) {
                                                            eaVarH2 = i(dyVar, axVar2);
                                                        } else {
                                                            eaVarH2 = h(dyVar, axVar2);
                                                        }
                                                        z6 = ((u) eaVarH2).f31853b.f31738e;
                                                        objC = eaVarH2;
                                                        if (!z6) {
                                                            axVar2.D(i11);
                                                            return eaVarH2;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        sVar = sVar4;
                                        i11 = 1;
                                    }
                                    axVar2 = axVar;
                                    if (axVar2 == null) {
                                        ejVar.n();
                                        t tVar9 = new t();
                                        tVar9.f(8);
                                        tVar9.c(ejVar);
                                        objC = tVar9.a();
                                    } else {
                                        baVarA = this.I.a(ejVar.n());
                                        if (baVarA != null) {
                                            axVar2.l(baVarA, false);
                                        }
                                        edVarN = ejVar.n();
                                        bhVar = com.google.android.libraries.navigation.internal.acj.k.f12999a;
                                        bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                                        edVarN.h(bhVarS);
                                        if (edVarN.A.n(bhVarS.f15126d)) {
                                            if (ejVar.A()) {
                                                eaVarH2 = i(dyVar, axVar2);
                                            } else {
                                                eaVarH2 = h(dyVar, axVar2);
                                            }
                                            z6 = ((u) eaVarH2).f31853b.f31738e;
                                            objC = eaVarH2;
                                            if (!z6) {
                                                axVar2.D(i11);
                                                return eaVarH2;
                                            }
                                        } else {
                                            bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                                            edVarN.h(bhVarS2);
                                            objK = edVarN.A.k(bhVarS2.f15126d);
                                            if (objK == null) {
                                                objC2 = bhVarS2.f15124b;
                                            } else {
                                                objC2 = bhVarS2.c(objK);
                                            }
                                            sVar2 = ((com.google.android.libraries.navigation.internal.acj.x) objC2).f13039h;
                                            if (sVar2 == null) {
                                                sVar3 = com.google.android.libraries.navigation.internal.acj.s.f13015a;
                                            } else {
                                                sVar3 = sVar2;
                                            }
                                            if ((sVar3.f13017b & 2) == 0) {
                                                if (ejVar.A()) {
                                                    eaVarH2 = i(dyVar, axVar2);
                                                } else {
                                                    eaVarH2 = h(dyVar, axVar2);
                                                }
                                                z6 = ((u) eaVarH2).f31853b.f31738e;
                                                objC = eaVarH2;
                                                if (!z6) {
                                                    axVar2.D(i11);
                                                    return eaVarH2;
                                                }
                                            } else {
                                                if (sVar2 == null) {
                                                    sVar2 = com.google.android.libraries.navigation.internal.acj.s.f13015a;
                                                }
                                                if (sVar2.f13018c != 0) {
                                                    zU = axVar2.u(this.B, sVar.f31841a);
                                                    bVarG = axVar2.g();
                                                    if (bVarG == null) {
                                                        i12 = 0;
                                                    } else {
                                                        i12 = 0;
                                                    }
                                                    boolean zE6 = axVar2.f31428q.e(sVar.f31847g.f31920b);
                                                    if (zU) {
                                                        if (ejVar.A()) {
                                                            eaVarH2 = i(dyVar, axVar2);
                                                        } else {
                                                            eaVarH2 = h(dyVar, axVar2);
                                                        }
                                                        z6 = ((u) eaVarH2).f31853b.f31738e;
                                                        objC = eaVarH2;
                                                        if (!z6) {
                                                            axVar2.D(i11);
                                                            return eaVarH2;
                                                        }
                                                    } else {
                                                        if (ejVar.A()) {
                                                            eaVarH2 = i(dyVar, axVar2);
                                                        } else {
                                                            eaVarH2 = h(dyVar, axVar2);
                                                        }
                                                        z6 = ((u) eaVarH2).f31853b.f31738e;
                                                        objC = eaVarH2;
                                                        if (!z6) {
                                                            axVar2.D(i11);
                                                            return eaVarH2;
                                                        }
                                                    }
                                                } else {
                                                    if (ejVar.A()) {
                                                        eaVarH2 = i(dyVar, axVar2);
                                                    } else {
                                                        eaVarH2 = h(dyVar, axVar2);
                                                    }
                                                    z6 = ((u) eaVarH2).f31853b.f31738e;
                                                    objC = eaVarH2;
                                                    if (!z6) {
                                                        axVar2.D(i11);
                                                        return eaVarH2;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                ejVar.n();
                                t tVar10 = new t();
                                tVar10.f(13);
                                tVar10.e(dv.TRUMPED);
                                tVar10.c(ejVar);
                                objC = tVar10.a();
                            }
                        } else {
                            aiVarE2 = e(duVarG2.f31731a);
                            if (aiVarE2 != null) {
                                axVar = (ax) aiVarE2;
                                if (axVar == null) {
                                    cb cbVar4 = this.f31762q;
                                    com.google.android.libraries.navigation.internal.ph.d dVar5 = sVar4.f31844d;
                                    int iH5 = dyVar.h();
                                    int i16 = duVarG2.f31731a;
                                    boolean z10 = this.D;
                                    dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("LabelFactory.createPointLabel");
                                    sVar = sVar4;
                                    i11 = 1;
                                    ca caVarA4 = cbVar4.f31597f.a(ejVar, iH5, i16, cbVar4.f31594c, cbVar4.f31593b, cbVar4.f31595d, cbVar4.f31596e, cbVar4.f31592a, dVar5, z10);
                                    if (dVarB2 != null) {
                                        Trace.endSection();
                                    }
                                    axVar2 = caVarA4.f31591c;
                                    if (axVar2 != null) {
                                        this.F++;
                                        axVar2.C(1);
                                    } else if (((s) dyVar).f31846f.o()) {
                                        this.f31761p.c(duVarG2.f31731a);
                                    }
                                    if (axVar2 == null) {
                                        ejVar.n();
                                        t tVar11 = new t();
                                        tVar11.f(8);
                                        tVar11.c(ejVar);
                                        objC = tVar11.a();
                                    } else {
                                        baVarA = this.I.a(ejVar.n());
                                        if (baVarA != null) {
                                            axVar2.l(baVarA, false);
                                        }
                                        edVarN = ejVar.n();
                                        bhVar = com.google.android.libraries.navigation.internal.acj.k.f12999a;
                                        bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                                        edVarN.h(bhVarS);
                                        if (edVarN.A.n(bhVarS.f15126d)) {
                                            if (ejVar.A()) {
                                                eaVarH2 = i(dyVar, axVar2);
                                            } else {
                                                eaVarH2 = h(dyVar, axVar2);
                                            }
                                            z6 = ((u) eaVarH2).f31853b.f31738e;
                                            objC = eaVarH2;
                                            if (!z6) {
                                                axVar2.D(i11);
                                                return eaVarH2;
                                            }
                                        } else {
                                            bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                                            edVarN.h(bhVarS2);
                                            objK = edVarN.A.k(bhVarS2.f15126d);
                                            if (objK == null) {
                                                objC2 = bhVarS2.f15124b;
                                            } else {
                                                objC2 = bhVarS2.c(objK);
                                            }
                                            sVar2 = ((com.google.android.libraries.navigation.internal.acj.x) objC2).f13039h;
                                            if (sVar2 == null) {
                                                sVar3 = com.google.android.libraries.navigation.internal.acj.s.f13015a;
                                            } else {
                                                sVar3 = sVar2;
                                            }
                                            if ((sVar3.f13017b & 2) == 0) {
                                                if (ejVar.A()) {
                                                    eaVarH2 = i(dyVar, axVar2);
                                                } else {
                                                    eaVarH2 = h(dyVar, axVar2);
                                                }
                                                z6 = ((u) eaVarH2).f31853b.f31738e;
                                                objC = eaVarH2;
                                                if (!z6) {
                                                    axVar2.D(i11);
                                                    return eaVarH2;
                                                }
                                            } else {
                                                if (sVar2 == null) {
                                                    sVar2 = com.google.android.libraries.navigation.internal.acj.s.f13015a;
                                                }
                                                if (sVar2.f13018c != 0) {
                                                    zU = axVar2.u(this.B, sVar.f31841a);
                                                    bVarG = axVar2.g();
                                                    if (bVarG == null) {
                                                        i12 = 0;
                                                    } else {
                                                        i12 = 0;
                                                    }
                                                    boolean zE7 = axVar2.f31428q.e(sVar.f31847g.f31920b);
                                                    if (zU) {
                                                        if (ejVar.A()) {
                                                            eaVarH2 = i(dyVar, axVar2);
                                                        } else {
                                                            eaVarH2 = h(dyVar, axVar2);
                                                        }
                                                        z6 = ((u) eaVarH2).f31853b.f31738e;
                                                        objC = eaVarH2;
                                                        if (!z6) {
                                                            axVar2.D(i11);
                                                            return eaVarH2;
                                                        }
                                                    } else {
                                                        if (ejVar.A()) {
                                                            eaVarH2 = i(dyVar, axVar2);
                                                        } else {
                                                            eaVarH2 = h(dyVar, axVar2);
                                                        }
                                                        z6 = ((u) eaVarH2).f31853b.f31738e;
                                                        objC = eaVarH2;
                                                        if (!z6) {
                                                            axVar2.D(i11);
                                                            return eaVarH2;
                                                        }
                                                    }
                                                } else {
                                                    if (ejVar.A()) {
                                                        eaVarH2 = i(dyVar, axVar2);
                                                    } else {
                                                        eaVarH2 = h(dyVar, axVar2);
                                                    }
                                                    z6 = ((u) eaVarH2).f31853b.f31738e;
                                                    objC = eaVarH2;
                                                    if (!z6) {
                                                        axVar2.D(i11);
                                                        return eaVarH2;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    sVar = sVar4;
                                    i11 = 1;
                                }
                                axVar2 = axVar;
                                if (axVar2 == null) {
                                    ejVar.n();
                                    t tVar12 = new t();
                                    tVar12.f(8);
                                    tVar12.c(ejVar);
                                    objC = tVar12.a();
                                } else {
                                    baVarA = this.I.a(ejVar.n());
                                    if (baVarA != null) {
                                        axVar2.l(baVarA, false);
                                    }
                                    edVarN = ejVar.n();
                                    bhVar = com.google.android.libraries.navigation.internal.acj.k.f12999a;
                                    bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                                    edVarN.h(bhVarS);
                                    if (edVarN.A.n(bhVarS.f15126d)) {
                                        if (ejVar.A()) {
                                            eaVarH2 = i(dyVar, axVar2);
                                        } else {
                                            eaVarH2 = h(dyVar, axVar2);
                                        }
                                        z6 = ((u) eaVarH2).f31853b.f31738e;
                                        objC = eaVarH2;
                                        if (!z6) {
                                            axVar2.D(i11);
                                            return eaVarH2;
                                        }
                                    } else {
                                        bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                                        edVarN.h(bhVarS2);
                                        objK = edVarN.A.k(bhVarS2.f15126d);
                                        if (objK == null) {
                                            objC2 = bhVarS2.f15124b;
                                        } else {
                                            objC2 = bhVarS2.c(objK);
                                        }
                                        sVar2 = ((com.google.android.libraries.navigation.internal.acj.x) objC2).f13039h;
                                        if (sVar2 == null) {
                                            sVar3 = com.google.android.libraries.navigation.internal.acj.s.f13015a;
                                        } else {
                                            sVar3 = sVar2;
                                        }
                                        if ((sVar3.f13017b & 2) == 0) {
                                            if (ejVar.A()) {
                                                eaVarH2 = i(dyVar, axVar2);
                                            } else {
                                                eaVarH2 = h(dyVar, axVar2);
                                            }
                                            z6 = ((u) eaVarH2).f31853b.f31738e;
                                            objC = eaVarH2;
                                            if (!z6) {
                                                axVar2.D(i11);
                                                return eaVarH2;
                                            }
                                        } else {
                                            if (sVar2 == null) {
                                                sVar2 = com.google.android.libraries.navigation.internal.acj.s.f13015a;
                                            }
                                            if (sVar2.f13018c != 0) {
                                                zU = axVar2.u(this.B, sVar.f31841a);
                                                bVarG = axVar2.g();
                                                if (bVarG == null) {
                                                    i12 = 0;
                                                } else {
                                                    i12 = 0;
                                                }
                                                boolean zE8 = axVar2.f31428q.e(sVar.f31847g.f31920b);
                                                if (zU) {
                                                    if (ejVar.A()) {
                                                        eaVarH2 = i(dyVar, axVar2);
                                                    } else {
                                                        eaVarH2 = h(dyVar, axVar2);
                                                    }
                                                    z6 = ((u) eaVarH2).f31853b.f31738e;
                                                    objC = eaVarH2;
                                                    if (!z6) {
                                                        axVar2.D(i11);
                                                        return eaVarH2;
                                                    }
                                                } else {
                                                    if (ejVar.A()) {
                                                        eaVarH2 = i(dyVar, axVar2);
                                                    } else {
                                                        eaVarH2 = h(dyVar, axVar2);
                                                    }
                                                    z6 = ((u) eaVarH2).f31853b.f31738e;
                                                    objC = eaVarH2;
                                                    if (!z6) {
                                                        axVar2.D(i11);
                                                        return eaVarH2;
                                                    }
                                                }
                                            } else {
                                                if (ejVar.A()) {
                                                    eaVarH2 = i(dyVar, axVar2);
                                                } else {
                                                    eaVarH2 = h(dyVar, axVar2);
                                                }
                                                z6 = ((u) eaVarH2).f31853b.f31738e;
                                                objC = eaVarH2;
                                                if (!z6) {
                                                    axVar2.D(i11);
                                                    return eaVarH2;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                axVar = (ax) aiVarE2;
                                if (axVar == null) {
                                    cb cbVar5 = this.f31762q;
                                    com.google.android.libraries.navigation.internal.ph.d dVar6 = sVar4.f31844d;
                                    int iH6 = dyVar.h();
                                    int i17 = duVarG2.f31731a;
                                    boolean z11 = this.D;
                                    dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("LabelFactory.createPointLabel");
                                    sVar = sVar4;
                                    i11 = 1;
                                    ca caVarA5 = cbVar5.f31597f.a(ejVar, iH6, i17, cbVar5.f31594c, cbVar5.f31593b, cbVar5.f31595d, cbVar5.f31596e, cbVar5.f31592a, dVar6, z11);
                                    if (dVarB2 != null) {
                                        Trace.endSection();
                                    }
                                    axVar2 = caVarA5.f31591c;
                                    if (axVar2 != null) {
                                        this.F++;
                                        axVar2.C(1);
                                    } else if (((s) dyVar).f31846f.o()) {
                                        this.f31761p.c(duVarG2.f31731a);
                                    }
                                    if (axVar2 == null) {
                                        ejVar.n();
                                        t tVar13 = new t();
                                        tVar13.f(8);
                                        tVar13.c(ejVar);
                                        objC = tVar13.a();
                                    } else {
                                        baVarA = this.I.a(ejVar.n());
                                        if (baVarA != null) {
                                            axVar2.l(baVarA, false);
                                        }
                                        edVarN = ejVar.n();
                                        bhVar = com.google.android.libraries.navigation.internal.acj.k.f12999a;
                                        bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                                        edVarN.h(bhVarS);
                                        if (edVarN.A.n(bhVarS.f15126d)) {
                                            if (ejVar.A()) {
                                                eaVarH2 = i(dyVar, axVar2);
                                            } else {
                                                eaVarH2 = h(dyVar, axVar2);
                                            }
                                            z6 = ((u) eaVarH2).f31853b.f31738e;
                                            objC = eaVarH2;
                                            if (!z6) {
                                                axVar2.D(i11);
                                                return eaVarH2;
                                            }
                                        } else {
                                            bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                                            edVarN.h(bhVarS2);
                                            objK = edVarN.A.k(bhVarS2.f15126d);
                                            if (objK == null) {
                                                objC2 = bhVarS2.f15124b;
                                            } else {
                                                objC2 = bhVarS2.c(objK);
                                            }
                                            sVar2 = ((com.google.android.libraries.navigation.internal.acj.x) objC2).f13039h;
                                            if (sVar2 == null) {
                                                sVar3 = com.google.android.libraries.navigation.internal.acj.s.f13015a;
                                            } else {
                                                sVar3 = sVar2;
                                            }
                                            if ((sVar3.f13017b & 2) == 0) {
                                                if (ejVar.A()) {
                                                    eaVarH2 = i(dyVar, axVar2);
                                                } else {
                                                    eaVarH2 = h(dyVar, axVar2);
                                                }
                                                z6 = ((u) eaVarH2).f31853b.f31738e;
                                                objC = eaVarH2;
                                                if (!z6) {
                                                    axVar2.D(i11);
                                                    return eaVarH2;
                                                }
                                            } else {
                                                if (sVar2 == null) {
                                                    sVar2 = com.google.android.libraries.navigation.internal.acj.s.f13015a;
                                                }
                                                if (sVar2.f13018c != 0) {
                                                    zU = axVar2.u(this.B, sVar.f31841a);
                                                    bVarG = axVar2.g();
                                                    if (bVarG == null) {
                                                        i12 = 0;
                                                    } else {
                                                        i12 = 0;
                                                    }
                                                    boolean zE9 = axVar2.f31428q.e(sVar.f31847g.f31920b);
                                                    if (zU) {
                                                        if (ejVar.A()) {
                                                            eaVarH2 = i(dyVar, axVar2);
                                                        } else {
                                                            eaVarH2 = h(dyVar, axVar2);
                                                        }
                                                        z6 = ((u) eaVarH2).f31853b.f31738e;
                                                        objC = eaVarH2;
                                                        if (!z6) {
                                                            axVar2.D(i11);
                                                            return eaVarH2;
                                                        }
                                                    } else {
                                                        if (ejVar.A()) {
                                                            eaVarH2 = i(dyVar, axVar2);
                                                        } else {
                                                            eaVarH2 = h(dyVar, axVar2);
                                                        }
                                                        z6 = ((u) eaVarH2).f31853b.f31738e;
                                                        objC = eaVarH2;
                                                        if (!z6) {
                                                            axVar2.D(i11);
                                                            return eaVarH2;
                                                        }
                                                    }
                                                } else {
                                                    if (ejVar.A()) {
                                                        eaVarH2 = i(dyVar, axVar2);
                                                    } else {
                                                        eaVarH2 = h(dyVar, axVar2);
                                                    }
                                                    z6 = ((u) eaVarH2).f31853b.f31738e;
                                                    objC = eaVarH2;
                                                    if (!z6) {
                                                        axVar2.D(i11);
                                                        return eaVarH2;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    sVar = sVar4;
                                    i11 = 1;
                                }
                                axVar2 = axVar;
                                if (axVar2 == null) {
                                    ejVar.n();
                                    t tVar14 = new t();
                                    tVar14.f(8);
                                    tVar14.c(ejVar);
                                    objC = tVar14.a();
                                } else {
                                    baVarA = this.I.a(ejVar.n());
                                    if (baVarA != null) {
                                        axVar2.l(baVarA, false);
                                    }
                                    edVarN = ejVar.n();
                                    bhVar = com.google.android.libraries.navigation.internal.acj.k.f12999a;
                                    bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                                    edVarN.h(bhVarS);
                                    if (edVarN.A.n(bhVarS.f15126d)) {
                                        if (ejVar.A()) {
                                            eaVarH2 = i(dyVar, axVar2);
                                        } else {
                                            eaVarH2 = h(dyVar, axVar2);
                                        }
                                        z6 = ((u) eaVarH2).f31853b.f31738e;
                                        objC = eaVarH2;
                                        if (!z6) {
                                            axVar2.D(i11);
                                            return eaVarH2;
                                        }
                                    } else {
                                        bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                                        edVarN.h(bhVarS2);
                                        objK = edVarN.A.k(bhVarS2.f15126d);
                                        if (objK == null) {
                                            objC2 = bhVarS2.f15124b;
                                        } else {
                                            objC2 = bhVarS2.c(objK);
                                        }
                                        sVar2 = ((com.google.android.libraries.navigation.internal.acj.x) objC2).f13039h;
                                        if (sVar2 == null) {
                                            sVar3 = com.google.android.libraries.navigation.internal.acj.s.f13015a;
                                        } else {
                                            sVar3 = sVar2;
                                        }
                                        if ((sVar3.f13017b & 2) == 0) {
                                            if (ejVar.A()) {
                                                eaVarH2 = i(dyVar, axVar2);
                                            } else {
                                                eaVarH2 = h(dyVar, axVar2);
                                            }
                                            z6 = ((u) eaVarH2).f31853b.f31738e;
                                            objC = eaVarH2;
                                            if (!z6) {
                                                axVar2.D(i11);
                                                return eaVarH2;
                                            }
                                        } else {
                                            if (sVar2 == null) {
                                                sVar2 = com.google.android.libraries.navigation.internal.acj.s.f13015a;
                                            }
                                            if (sVar2.f13018c != 0) {
                                                zU = axVar2.u(this.B, sVar.f31841a);
                                                bVarG = axVar2.g();
                                                if (bVarG == null) {
                                                    i12 = 0;
                                                } else {
                                                    i12 = 0;
                                                }
                                                boolean zE10 = axVar2.f31428q.e(sVar.f31847g.f31920b);
                                                if (zU) {
                                                    if (ejVar.A()) {
                                                        eaVarH2 = i(dyVar, axVar2);
                                                    } else {
                                                        eaVarH2 = h(dyVar, axVar2);
                                                    }
                                                    z6 = ((u) eaVarH2).f31853b.f31738e;
                                                    objC = eaVarH2;
                                                    if (!z6) {
                                                        axVar2.D(i11);
                                                        return eaVarH2;
                                                    }
                                                } else {
                                                    if (ejVar.A()) {
                                                        eaVarH2 = i(dyVar, axVar2);
                                                    } else {
                                                        eaVarH2 = h(dyVar, axVar2);
                                                    }
                                                    z6 = ((u) eaVarH2).f31853b.f31738e;
                                                    objC = eaVarH2;
                                                    if (!z6) {
                                                        axVar2.D(i11);
                                                        return eaVarH2;
                                                    }
                                                }
                                            } else {
                                                if (ejVar.A()) {
                                                    eaVarH2 = i(dyVar, axVar2);
                                                } else {
                                                    eaVarH2 = h(dyVar, axVar2);
                                                }
                                                z6 = ((u) eaVarH2).f31853b.f31738e;
                                                objC = eaVarH2;
                                                if (!z6) {
                                                    axVar2.D(i11);
                                                    return eaVarH2;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (!ejVar.g().g()) {
                t tVar15 = new t();
                tVar15.f(3);
                tVar15.c(ejVar);
                return tVar15.a();
            }
            if ((ejVar.n().f11868b & 1) != 0 || (ejVar.n().f11868b & 2) != 0) {
                com.google.android.libraries.geo.mapcore.renderer.ag agVar = com.google.android.libraries.geo.mapcore.renderer.ce.LABELS;
                if (ejVar.D()) {
                    agVar = com.google.android.libraries.geo.mapcore.renderer.cg.MY_MAPS_LABELS;
                }
                com.google.android.libraries.geo.mapcore.renderer.ag agVar2 = agVar;
                s sVar5 = (s) dyVar;
                if (p(sVar5.f31841a.u().f30063l)) {
                    com.google.android.libraries.navigation.internal.ace.ed edVarN2 = ejVar.n();
                    int i18 = com.google.android.libraries.navigation.internal.qk.a.f33757a;
                    if (com.google.android.libraries.navigation.internal.qk.a.h(4, edVarN2.f11874h)) {
                        ejVar.n();
                        t tVar16 = new t();
                        tVar16.f(5);
                        tVar16.c(ejVar);
                        objC = tVar16.a();
                    } else {
                        duVarG = g(dyVar, ejVar);
                        anVar = duVarG.f31732b;
                        if (anVar.g()) {
                            objC = anVar.c();
                        } else {
                            aiVarE = e(duVarG.f31731a);
                            if (aiVarE == null) {
                                cb cbVar6 = this.f31762q;
                                dVar = sVar5.f31844d;
                                i9 = duVarG.f31731a;
                                iH = dyVar.h();
                                cuVar = this.B;
                                dVarB = com.google.android.libraries.navigation.internal.nk.e.b("LabelFactory.createLineLabel");
                                try {
                                    asVar = cbVar6.f31598g;
                                    dtVar = ejVar.n().f11869c;
                                    if (dtVar == null) {
                                        dtVar = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
                                    }
                                    gVar = cbVar6.f31595d;
                                    bVar = cbVar6.f31593b;
                                    com.google.android.libraries.navigation.internal.ph.a aVar = cbVar6.f31594c;
                                    com.google.android.libraries.navigation.internal.qi.g gVar2 = cbVar6.f31596e;
                                    if (dtVar.f11818c.size() == 0) {
                                        aiVarE = null;
                                        i7 = 8;
                                        i8 = 1;
                                    } else {
                                        aiVarA = gVar.a((com.google.android.libraries.navigation.internal.ace.dp) dtVar.f11818c.get(0), ejVar, iH);
                                        if (!aiVarA.f32378f) {
                                            i7 = 8;
                                            i8 = 1;
                                            aiVarE = null;
                                        } else {
                                            try {
                                                if ((!aiVarA.q() || aiVarA.i()) && dtVar.f11818c.size() > 0) {
                                                    aiVarA2 = gVar.a((com.google.android.libraries.navigation.internal.ace.dp) dtVar.f11818c.get(0), ejVar, iH);
                                                    if (aiVarA2.f32378f) {
                                                        i7 = 8;
                                                        i8 = 1;
                                                        aiVarE = null;
                                                    } else if (!aiVarA2.q() || aiVarA2.i()) {
                                                        gmVar = ejVar.n().f11872f;
                                                        if (gmVar == null) {
                                                            gmVar = gm.f12156a;
                                                        }
                                                        fA = com.google.android.libraries.navigation.internal.ps.ay.a(gmVar.f12160d);
                                                        iA = gk.a(gmVar.f12161e);
                                                        if (iA == 0) {
                                                            iA = gk.f12152a;
                                                        }
                                                        if (iA == 0) {
                                                            throw null;
                                                        }
                                                        if (iA == 1) {
                                                            i10 = 2;
                                                        } else if (iA == 2) {
                                                            i10 = 1;
                                                        } else if (iA != 3) {
                                                            i10 = 2;
                                                        } else {
                                                            i10 = 3;
                                                        }
                                                        fA2 = com.google.android.libraries.navigation.internal.ps.ay.a(gmVar.f12162f);
                                                        str = ((com.google.android.libraries.navigation.internal.ace.dp) dtVar.f11818c.get(0)).f11803c;
                                                        zIsEmpty = TextUtils.isEmpty(str);
                                                        i8 = 1;
                                                        if (true == zIsEmpty) {
                                                            str2 = null;
                                                        } else {
                                                            str2 = str;
                                                        }
                                                        if (str2 != null || ar.o(bVar, str2, aiVarA)) {
                                                            it = dtVar.f11818c.iterator();
                                                            while (true) {
                                                                if (it.hasNext()) {
                                                                    dpVar = (com.google.android.libraries.navigation.internal.ace.dp) it.next();
                                                                    bVar2 = bVar;
                                                                    int i19 = dpVar.f11802b;
                                                                    aiVarA3 = ((i19 & 4) != 0 && (i19 & 2) == 0) ? null : gVar.a(dpVar, ejVar, iH);
                                                                    if (aiVarA3 == null && aiVarA3.i()) {
                                                                        com.google.android.libraries.navigation.internal.pk.e eVarB = com.google.android.libraries.navigation.internal.pk.e.b(aVar, com.google.android.libraries.navigation.internal.yc.er.o(ejVar.n().f11886t), dpVar, aiVarA3, dVar, gVar2, false);
                                                                        if (eVarB != null) {
                                                                            eVar = eVarB;
                                                                        }
                                                                        aiVarE = null;
                                                                        i7 = 8;
                                                                        i8 = 1;
                                                                    } else {
                                                                        bVar = bVar2;
                                                                    }
                                                                } else {
                                                                    bVar2 = bVar;
                                                                    dpVar = null;
                                                                    eVar = null;
                                                                }
                                                                if (str2 == null || dpVar != null) {
                                                                    com.google.android.libraries.geo.mapcore.api.model.z zVar = cuVar.f31663g;
                                                                    com.google.android.libraries.geo.mapcore.api.model.ak akVar = ((m) ejVar.g()).f31817b;
                                                                    com.google.android.libraries.navigation.internal.ya.ar.q(akVar);
                                                                    int iG = akVar.g(0.5f, zVar);
                                                                    at atVar = (at) asVar.c();
                                                                    i7 = 8;
                                                                    i8 = 1;
                                                                    atVar.b(ejVar, i9, str2, aiVarA, fA, i10, fA2, zVar, iG, agVar2, dVar, bVar2, eVar, ejVar.ag());
                                                                    aiVarE = atVar;
                                                                } else {
                                                                    aiVarE = null;
                                                                    i7 = 8;
                                                                    i8 = 1;
                                                                }
                                                            }
                                                        } else {
                                                            aiVarE = null;
                                                            i7 = 8;
                                                        }
                                                    } else {
                                                        aiVarE = null;
                                                        i7 = 8;
                                                        i8 = 1;
                                                    }
                                                } else {
                                                    aiVarE = null;
                                                    i7 = 8;
                                                    i8 = 1;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                Throwable th4 = th;
                                                if (dVarB == null) {
                                                    throw th4;
                                                }
                                                try {
                                                    Trace.endSection();
                                                    throw th4;
                                                } catch (Throwable th5) {
                                                    th4.addSuppressed(th5);
                                                    throw th4;
                                                }
                                            }
                                        }
                                    }
                                    if (dVarB != null) {
                                        Trace.endSection();
                                    }
                                    if (aiVarE != null) {
                                        ecVar = this;
                                        ecVar.F += i8;
                                        aiVarE.C(i8);
                                    } else {
                                        ecVar = this;
                                        ejVar.n();
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                            } else {
                                ecVar = this;
                                i7 = 8;
                                i8 = 1;
                            }
                            if (aiVarE == null) {
                                t tVar17 = new t();
                                tVar17.f(i7);
                                tVar17.c(ejVar);
                                objA = tVar17.a();
                            } else {
                                if (((b) aiVarE.A()).f31457j) {
                                    eaVarH = ecVar.i(dyVar, aiVarE);
                                } else {
                                    eaVarH = ecVar.h(dyVar, aiVarE);
                                }
                                ejVar.n();
                                if (!((u) eaVarH).f31853b.f31738e) {
                                    aiVarE.D(i8);
                                    return eaVarH;
                                }
                                objA = eaVarH;
                            }
                        }
                    }
                } else {
                    duVarG = g(dyVar, ejVar);
                    anVar = duVarG.f31732b;
                    if (anVar.g()) {
                        objC = anVar.c();
                    } else {
                        aiVarE = e(duVarG.f31731a);
                        if (aiVarE == null) {
                            cb cbVar7 = this.f31762q;
                            dVar = sVar5.f31844d;
                            i9 = duVarG.f31731a;
                            iH = dyVar.h();
                            cuVar = this.B;
                            dVarB = com.google.android.libraries.navigation.internal.nk.e.b("LabelFactory.createLineLabel");
                            asVar = cbVar7.f31598g;
                            dtVar = ejVar.n().f11869c;
                            if (dtVar == null) {
                                dtVar = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
                            }
                            gVar = cbVar7.f31595d;
                            bVar = cbVar7.f31593b;
                            com.google.android.libraries.navigation.internal.ph.a aVar2 = cbVar7.f31594c;
                            com.google.android.libraries.navigation.internal.qi.g gVar3 = cbVar7.f31596e;
                            if (dtVar.f11818c.size() == 0) {
                                aiVarE = null;
                                i7 = 8;
                                i8 = 1;
                            } else {
                                aiVarA = gVar.a((com.google.android.libraries.navigation.internal.ace.dp) dtVar.f11818c.get(0), ejVar, iH);
                                if (!aiVarA.f32378f) {
                                    i7 = 8;
                                    i8 = 1;
                                    aiVarE = null;
                                } else if (aiVarA.q()) {
                                    aiVarA2 = gVar.a((com.google.android.libraries.navigation.internal.ace.dp) dtVar.f11818c.get(0), ejVar, iH);
                                    if (aiVarA2.f32378f) {
                                        i7 = 8;
                                        i8 = 1;
                                        aiVarE = null;
                                    } else if (aiVarA2.q()) {
                                        gmVar = ejVar.n().f11872f;
                                        if (gmVar == null) {
                                            gmVar = gm.f12156a;
                                        }
                                        fA = com.google.android.libraries.navigation.internal.ps.ay.a(gmVar.f12160d);
                                        iA = gk.a(gmVar.f12161e);
                                        if (iA == 0) {
                                            iA = gk.f12152a;
                                        }
                                        if (iA == 0) {
                                            throw null;
                                        }
                                        if (iA == 1) {
                                            i10 = 2;
                                        } else if (iA == 2) {
                                            i10 = 1;
                                        } else if (iA != 3) {
                                            i10 = 2;
                                        } else {
                                            i10 = 3;
                                        }
                                        fA2 = com.google.android.libraries.navigation.internal.ps.ay.a(gmVar.f12162f);
                                        str = ((com.google.android.libraries.navigation.internal.ace.dp) dtVar.f11818c.get(0)).f11803c;
                                        zIsEmpty = TextUtils.isEmpty(str);
                                        i8 = 1;
                                        if (true == zIsEmpty) {
                                            str2 = null;
                                        } else {
                                            str2 = str;
                                        }
                                        if (str2 != null) {
                                            it = dtVar.f11818c.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    dpVar = (com.google.android.libraries.navigation.internal.ace.dp) it.next();
                                                    bVar2 = bVar;
                                                    int i110 = dpVar.f11802b;
                                                    if ((i110 & 4) != 0) {
                                                        if (aiVarA3 == null) {
                                                        }
                                                        bVar = bVar2;
                                                    }
                                                    if (aiVarA3 == null) {
                                                    }
                                                    bVar = bVar2;
                                                } else {
                                                    bVar2 = bVar;
                                                    dpVar = null;
                                                    eVar = null;
                                                }
                                                if (str2 == null) {
                                                }
                                                com.google.android.libraries.geo.mapcore.api.model.z zVar2 = cuVar.f31663g;
                                                com.google.android.libraries.geo.mapcore.api.model.ak akVar2 = ((m) ejVar.g()).f31817b;
                                                com.google.android.libraries.navigation.internal.ya.ar.q(akVar2);
                                                int iG2 = akVar2.g(0.5f, zVar2);
                                                at atVar2 = (at) asVar.c();
                                                i7 = 8;
                                                i8 = 1;
                                                atVar2.b(ejVar, i9, str2, aiVarA, fA, i10, fA2, zVar2, iG2, agVar2, dVar, bVar2, eVar, ejVar.ag());
                                                aiVarE = atVar2;
                                            }
                                        } else {
                                            it = dtVar.f11818c.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    dpVar = (com.google.android.libraries.navigation.internal.ace.dp) it.next();
                                                    bVar2 = bVar;
                                                    int i111 = dpVar.f11802b;
                                                    if ((i111 & 4) != 0) {
                                                        if (aiVarA3 == null) {
                                                        }
                                                        bVar = bVar2;
                                                    }
                                                    if (aiVarA3 == null) {
                                                    }
                                                    bVar = bVar2;
                                                } else {
                                                    bVar2 = bVar;
                                                    dpVar = null;
                                                    eVar = null;
                                                }
                                                if (str2 == null) {
                                                }
                                                com.google.android.libraries.geo.mapcore.api.model.z zVar3 = cuVar.f31663g;
                                                com.google.android.libraries.geo.mapcore.api.model.ak akVar3 = ((m) ejVar.g()).f31817b;
                                                com.google.android.libraries.navigation.internal.ya.ar.q(akVar3);
                                                int iG3 = akVar3.g(0.5f, zVar3);
                                                at atVar3 = (at) asVar.c();
                                                i7 = 8;
                                                i8 = 1;
                                                atVar3.b(ejVar, i9, str2, aiVarA, fA, i10, fA2, zVar3, iG3, agVar2, dVar, bVar2, eVar, ejVar.ag());
                                                aiVarE = atVar3;
                                            }
                                        }
                                    } else {
                                        gmVar = ejVar.n().f11872f;
                                        if (gmVar == null) {
                                            gmVar = gm.f12156a;
                                        }
                                        fA = com.google.android.libraries.navigation.internal.ps.ay.a(gmVar.f12160d);
                                        iA = gk.a(gmVar.f12161e);
                                        if (iA == 0) {
                                            iA = gk.f12152a;
                                        }
                                        if (iA == 0) {
                                            throw null;
                                        }
                                        if (iA == 1) {
                                            i10 = 2;
                                        } else if (iA == 2) {
                                            i10 = 1;
                                        } else if (iA != 3) {
                                            i10 = 2;
                                        } else {
                                            i10 = 3;
                                        }
                                        fA2 = com.google.android.libraries.navigation.internal.ps.ay.a(gmVar.f12162f);
                                        str = ((com.google.android.libraries.navigation.internal.ace.dp) dtVar.f11818c.get(0)).f11803c;
                                        zIsEmpty = TextUtils.isEmpty(str);
                                        i8 = 1;
                                        if (true == zIsEmpty) {
                                            str2 = null;
                                        } else {
                                            str2 = str;
                                        }
                                        if (str2 != null) {
                                            it = dtVar.f11818c.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    dpVar = (com.google.android.libraries.navigation.internal.ace.dp) it.next();
                                                    bVar2 = bVar;
                                                    int i112 = dpVar.f11802b;
                                                    if ((i112 & 4) != 0) {
                                                        if (aiVarA3 == null) {
                                                        }
                                                        bVar = bVar2;
                                                    }
                                                    if (aiVarA3 == null) {
                                                    }
                                                    bVar = bVar2;
                                                } else {
                                                    bVar2 = bVar;
                                                    dpVar = null;
                                                    eVar = null;
                                                }
                                                if (str2 == null) {
                                                }
                                                com.google.android.libraries.geo.mapcore.api.model.z zVar4 = cuVar.f31663g;
                                                com.google.android.libraries.geo.mapcore.api.model.ak akVar4 = ((m) ejVar.g()).f31817b;
                                                com.google.android.libraries.navigation.internal.ya.ar.q(akVar4);
                                                int iG4 = akVar4.g(0.5f, zVar4);
                                                at atVar4 = (at) asVar.c();
                                                i7 = 8;
                                                i8 = 1;
                                                atVar4.b(ejVar, i9, str2, aiVarA, fA, i10, fA2, zVar4, iG4, agVar2, dVar, bVar2, eVar, ejVar.ag());
                                                aiVarE = atVar4;
                                            }
                                        } else {
                                            it = dtVar.f11818c.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    dpVar = (com.google.android.libraries.navigation.internal.ace.dp) it.next();
                                                    bVar2 = bVar;
                                                    int i113 = dpVar.f11802b;
                                                    if ((i113 & 4) != 0) {
                                                        if (aiVarA3 == null) {
                                                        }
                                                        bVar = bVar2;
                                                    }
                                                    if (aiVarA3 == null) {
                                                    }
                                                    bVar = bVar2;
                                                } else {
                                                    bVar2 = bVar;
                                                    dpVar = null;
                                                    eVar = null;
                                                }
                                                if (str2 == null) {
                                                }
                                                com.google.android.libraries.geo.mapcore.api.model.z zVar5 = cuVar.f31663g;
                                                com.google.android.libraries.geo.mapcore.api.model.ak akVar5 = ((m) ejVar.g()).f31817b;
                                                com.google.android.libraries.navigation.internal.ya.ar.q(akVar5);
                                                int iG5 = akVar5.g(0.5f, zVar5);
                                                at atVar5 = (at) asVar.c();
                                                i7 = 8;
                                                i8 = 1;
                                                atVar5.b(ejVar, i9, str2, aiVarA, fA, i10, fA2, zVar5, iG5, agVar2, dVar, bVar2, eVar, ejVar.ag());
                                                aiVarE = atVar5;
                                            }
                                        }
                                    }
                                } else {
                                    aiVarA2 = gVar.a((com.google.android.libraries.navigation.internal.ace.dp) dtVar.f11818c.get(0), ejVar, iH);
                                    if (aiVarA2.f32378f) {
                                        i7 = 8;
                                        i8 = 1;
                                        aiVarE = null;
                                    } else if (aiVarA2.q()) {
                                        gmVar = ejVar.n().f11872f;
                                        if (gmVar == null) {
                                            gmVar = gm.f12156a;
                                        }
                                        fA = com.google.android.libraries.navigation.internal.ps.ay.a(gmVar.f12160d);
                                        iA = gk.a(gmVar.f12161e);
                                        if (iA == 0) {
                                            iA = gk.f12152a;
                                        }
                                        if (iA == 0) {
                                            throw null;
                                        }
                                        if (iA == 1) {
                                            i10 = 2;
                                        } else if (iA == 2) {
                                            i10 = 1;
                                        } else if (iA != 3) {
                                            i10 = 2;
                                        } else {
                                            i10 = 3;
                                        }
                                        fA2 = com.google.android.libraries.navigation.internal.ps.ay.a(gmVar.f12162f);
                                        str = ((com.google.android.libraries.navigation.internal.ace.dp) dtVar.f11818c.get(0)).f11803c;
                                        zIsEmpty = TextUtils.isEmpty(str);
                                        i8 = 1;
                                        if (true == zIsEmpty) {
                                            str2 = null;
                                        } else {
                                            str2 = str;
                                        }
                                        if (str2 != null) {
                                            it = dtVar.f11818c.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    dpVar = (com.google.android.libraries.navigation.internal.ace.dp) it.next();
                                                    bVar2 = bVar;
                                                    int i114 = dpVar.f11802b;
                                                    if ((i114 & 4) != 0) {
                                                        if (aiVarA3 == null) {
                                                        }
                                                        bVar = bVar2;
                                                    }
                                                    if (aiVarA3 == null) {
                                                    }
                                                    bVar = bVar2;
                                                } else {
                                                    bVar2 = bVar;
                                                    dpVar = null;
                                                    eVar = null;
                                                }
                                                if (str2 == null) {
                                                }
                                                com.google.android.libraries.geo.mapcore.api.model.z zVar6 = cuVar.f31663g;
                                                com.google.android.libraries.geo.mapcore.api.model.ak akVar6 = ((m) ejVar.g()).f31817b;
                                                com.google.android.libraries.navigation.internal.ya.ar.q(akVar6);
                                                int iG6 = akVar6.g(0.5f, zVar6);
                                                at atVar6 = (at) asVar.c();
                                                i7 = 8;
                                                i8 = 1;
                                                atVar6.b(ejVar, i9, str2, aiVarA, fA, i10, fA2, zVar6, iG6, agVar2, dVar, bVar2, eVar, ejVar.ag());
                                                aiVarE = atVar6;
                                            }
                                        } else {
                                            it = dtVar.f11818c.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    dpVar = (com.google.android.libraries.navigation.internal.ace.dp) it.next();
                                                    bVar2 = bVar;
                                                    int i115 = dpVar.f11802b;
                                                    if ((i115 & 4) != 0) {
                                                        if (aiVarA3 == null) {
                                                        }
                                                        bVar = bVar2;
                                                    }
                                                    if (aiVarA3 == null) {
                                                    }
                                                    bVar = bVar2;
                                                } else {
                                                    bVar2 = bVar;
                                                    dpVar = null;
                                                    eVar = null;
                                                }
                                                if (str2 == null) {
                                                }
                                                com.google.android.libraries.geo.mapcore.api.model.z zVar7 = cuVar.f31663g;
                                                com.google.android.libraries.geo.mapcore.api.model.ak akVar7 = ((m) ejVar.g()).f31817b;
                                                com.google.android.libraries.navigation.internal.ya.ar.q(akVar7);
                                                int iG7 = akVar7.g(0.5f, zVar7);
                                                at atVar7 = (at) asVar.c();
                                                i7 = 8;
                                                i8 = 1;
                                                atVar7.b(ejVar, i9, str2, aiVarA, fA, i10, fA2, zVar7, iG7, agVar2, dVar, bVar2, eVar, ejVar.ag());
                                                aiVarE = atVar7;
                                            }
                                        }
                                    } else {
                                        gmVar = ejVar.n().f11872f;
                                        if (gmVar == null) {
                                            gmVar = gm.f12156a;
                                        }
                                        fA = com.google.android.libraries.navigation.internal.ps.ay.a(gmVar.f12160d);
                                        iA = gk.a(gmVar.f12161e);
                                        if (iA == 0) {
                                            iA = gk.f12152a;
                                        }
                                        if (iA == 0) {
                                            throw null;
                                        }
                                        if (iA == 1) {
                                            i10 = 2;
                                        } else if (iA == 2) {
                                            i10 = 1;
                                        } else if (iA != 3) {
                                            i10 = 2;
                                        } else {
                                            i10 = 3;
                                        }
                                        fA2 = com.google.android.libraries.navigation.internal.ps.ay.a(gmVar.f12162f);
                                        str = ((com.google.android.libraries.navigation.internal.ace.dp) dtVar.f11818c.get(0)).f11803c;
                                        zIsEmpty = TextUtils.isEmpty(str);
                                        i8 = 1;
                                        if (true == zIsEmpty) {
                                            str2 = null;
                                        } else {
                                            str2 = str;
                                        }
                                        if (str2 != null) {
                                            it = dtVar.f11818c.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    dpVar = (com.google.android.libraries.navigation.internal.ace.dp) it.next();
                                                    bVar2 = bVar;
                                                    int i116 = dpVar.f11802b;
                                                    if ((i116 & 4) != 0) {
                                                        if (aiVarA3 == null) {
                                                        }
                                                        bVar = bVar2;
                                                    }
                                                    if (aiVarA3 == null) {
                                                    }
                                                    bVar = bVar2;
                                                } else {
                                                    bVar2 = bVar;
                                                    dpVar = null;
                                                    eVar = null;
                                                }
                                                if (str2 == null) {
                                                }
                                                com.google.android.libraries.geo.mapcore.api.model.z zVar8 = cuVar.f31663g;
                                                com.google.android.libraries.geo.mapcore.api.model.ak akVar8 = ((m) ejVar.g()).f31817b;
                                                com.google.android.libraries.navigation.internal.ya.ar.q(akVar8);
                                                int iG8 = akVar8.g(0.5f, zVar8);
                                                at atVar8 = (at) asVar.c();
                                                i7 = 8;
                                                i8 = 1;
                                                atVar8.b(ejVar, i9, str2, aiVarA, fA, i10, fA2, zVar8, iG8, agVar2, dVar, bVar2, eVar, ejVar.ag());
                                                aiVarE = atVar8;
                                            }
                                        } else {
                                            it = dtVar.f11818c.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    dpVar = (com.google.android.libraries.navigation.internal.ace.dp) it.next();
                                                    bVar2 = bVar;
                                                    int i117 = dpVar.f11802b;
                                                    if ((i117 & 4) != 0) {
                                                        if (aiVarA3 == null) {
                                                        }
                                                        bVar = bVar2;
                                                    }
                                                    if (aiVarA3 == null) {
                                                    }
                                                    bVar = bVar2;
                                                } else {
                                                    bVar2 = bVar;
                                                    dpVar = null;
                                                    eVar = null;
                                                }
                                                if (str2 == null) {
                                                }
                                                com.google.android.libraries.geo.mapcore.api.model.z zVar9 = cuVar.f31663g;
                                                com.google.android.libraries.geo.mapcore.api.model.ak akVar9 = ((m) ejVar.g()).f31817b;
                                                com.google.android.libraries.navigation.internal.ya.ar.q(akVar9);
                                                int iG9 = akVar9.g(0.5f, zVar9);
                                                at atVar9 = (at) asVar.c();
                                                i7 = 8;
                                                i8 = 1;
                                                atVar9.b(ejVar, i9, str2, aiVarA, fA, i10, fA2, zVar9, iG9, agVar2, dVar, bVar2, eVar, ejVar.ag());
                                                aiVarE = atVar9;
                                            }
                                        }
                                    }
                                }
                            }
                            if (dVarB != null) {
                                Trace.endSection();
                            }
                            if (aiVarE != null) {
                                ecVar = this;
                                ecVar.F += i8;
                                aiVarE.C(i8);
                            } else {
                                ecVar = this;
                                ejVar.n();
                            }
                        } else {
                            ecVar = this;
                            i7 = 8;
                            i8 = 1;
                        }
                        if (aiVarE == null) {
                            t tVar18 = new t();
                            tVar18.f(i7);
                            tVar18.c(ejVar);
                            objA = tVar18.a();
                        } else {
                            if (((b) aiVarE.A()).f31457j) {
                                eaVarH = ecVar.i(dyVar, aiVarE);
                            } else {
                                eaVarH = ecVar.h(dyVar, aiVarE);
                            }
                            ejVar.n();
                            if (!((u) eaVarH).f31853b.f31738e) {
                                aiVarE.D(i8);
                                return eaVarH;
                            }
                            objA = eaVarH;
                        }
                    }
                }
                return (ea) objA;
            }
            t tVar19 = new t();
            tVar19.f(4);
            tVar19.c(ejVar);
            objC = tVar19.a();
        }
        objA = objC;
        return (ea) objA;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    private static void l(ea eaVar) {
        if (eaVar.a().f31738e && eaVar.c().g() && !eaVar.b().A()) {
            eaVar.c().c().D(1);
        }
    }

    private final void m(ai aiVar) {
        int iZ = aiVar.z();
        if (aiVar.G()) {
            if (aiVar.r()) {
                this.f31754e.c(aiVar);
            }
            this.f31753d.c(aiVar);
            this.f31769x.e(iZ);
            aiVar.E(false);
        }
        this.f31751b.l(iZ);
    }

    private final boolean n(ai aiVar) {
        return this.C || !((b) aiVar.A()).f31456i;
    }

    private static boolean o(ai aiVar) {
        ej ejVarA = aiVar.A();
        if (ejVarA.am() && ejVarA.ao() && (((b) ejVarA).f31448a.f11868b & 2) != 0) {
            return true;
        }
        if (aiVar instanceof ax) {
            return aiVar.A().am() && !((ax) aiVar).E.isEmpty();
        }
        return false;
    }

    private static boolean p(float f7) {
        return Math.abs(f7) > 20.0f;
    }

    private final boolean q(ej ejVar, com.google.android.libraries.geo.mapcore.api.model.bl blVar, com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        if (blVar == null) {
            return true;
        }
        if (!ejVar.g().h()) {
            if (!ejVar.g().g()) {
                return false;
            }
            com.google.android.libraries.geo.mapcore.api.model.ak akVar = ((m) ejVar.g()).f31817b;
            com.google.android.libraries.navigation.internal.ya.ar.q(akVar);
            return blVar.j(akVar.n());
        }
        com.google.android.libraries.navigation.internal.nu.ba baVarA = this.I.a(ejVar.n());
        if (baVarA == null || (1 & baVarA.f29484b) == 0) {
            com.google.android.libraries.navigation.internal.ps.c cVar = ((m) ejVar.g()).f31816a;
            com.google.android.libraries.navigation.internal.ya.ar.q(cVar);
            return blVar.g(cVar.f32601a);
        }
        com.google.android.libraries.navigation.internal.aba.d dVar = baVarA.f29485c;
        double d7 = (dVar == null ? com.google.android.libraries.navigation.internal.aba.d.f8428a : dVar).f8432d;
        if (dVar == null) {
            dVar = com.google.android.libraries.navigation.internal.aba.d.f8428a;
        }
        zVar.L(d7, dVar.f8431c);
        return blVar.g(zVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean r(dy dyVar, ax axVar, boolean z6, int i7) {
        dp dpVar = new dp(z6);
        com.google.android.libraries.navigation.internal.pi.b bVarG = axVar.g();
        boolean z7 = bVarG != null && ((s) dyVar).f31847g.b(new com.google.android.libraries.navigation.internal.pj.d(axVar.f31340c, bVarG), dpVar, i7);
        if (axVar.E.isEmpty()) {
            return z7;
        }
        if (z7) {
            return true;
        }
        au auVar = axVar.f31436y;
        if (auVar == null) {
            auVar = ax.f31426a;
        }
        ar arVar = axVar.f31429r;
        int i8 = arVar == null ? ax.G : arVar.f31384j;
        com.google.android.libraries.navigation.internal.yc.er erVar = axVar.E;
        int size = erVar.size();
        for (int i9 = 0; i9 < size; i9++) {
            com.google.android.libraries.navigation.internal.ps.aj ajVar = (com.google.android.libraries.navigation.internal.ps.aj) erVar.get(i9);
            au auVarB = ax.b(ajVar.a());
            if (!auVar.equals(auVarB)) {
                axVar.f31436y = auVarB;
                axVar.x(ajVar.b());
                s sVar = (s) dyVar;
                axVar.u(this.B, sVar.f31841a);
                com.google.android.libraries.navigation.internal.pi.b bVarG2 = axVar.g();
                if (bVarG2 != null && sVar.f31847g.b(new com.google.android.libraries.navigation.internal.pj.d(axVar.f31340c, bVarG2), dpVar, i7)) {
                    return true;
                }
            }
        }
        axVar.f31436y = auVar;
        axVar.x(i8);
        axVar.u(this.B, ((s) dyVar).f31841a);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean s(dy dyVar, ax axVar, int i7) {
        dp dpVar = new dp(false);
        com.google.android.libraries.navigation.internal.pi.b bVarG = axVar.g();
        com.google.android.libraries.navigation.internal.pi.b bVarH = axVar.h();
        boolean z6 = (bVarH == null || (bVarG != null && bVarH != null && bVarH.f(bVarG)) || !((s) dyVar).f31847g.b(new com.google.android.libraries.navigation.internal.pj.d(axVar.f31340c, bVarH), dpVar, i7)) ? false : true;
        if (axVar.F.isEmpty()) {
            return z6;
        }
        if (z6) {
            return true;
        }
        au auVar = axVar.f31437z;
        if (auVar == null) {
            auVar = ax.f31426a;
        }
        ar arVar = axVar.f31430s;
        int i8 = arVar == null ? ax.G : arVar.f31384j;
        com.google.android.libraries.navigation.internal.yc.er erVar = axVar.F;
        int size = erVar.size();
        for (int i9 = 0; i9 < size; i9++) {
            com.google.android.libraries.navigation.internal.ps.aj ajVar = (com.google.android.libraries.navigation.internal.ps.aj) erVar.get(i9);
            au auVarB = ax.b(ajVar.a());
            if (!auVar.equals(auVarB)) {
                axVar.f31437z = auVarB;
                axVar.y(ajVar.b());
                s sVar = (s) dyVar;
                axVar.u(this.B, sVar.f31841a);
                com.google.android.libraries.navigation.internal.pi.b bVarH2 = axVar.h();
                boolean z7 = (bVarG == null || bVarH2 == null || !bVarH2.f(bVarG)) ? false : true;
                if (bVarH2 != null && !z7 && sVar.f31847g.b(new com.google.android.libraries.navigation.internal.pj.d(axVar.f31340c, bVarH2), dpVar, i7)) {
                    return true;
                }
            }
        }
        axVar.f31437z = auVar;
        axVar.y(i8);
        axVar.u(this.B, ((s) dyVar).f31841a);
        return false;
    }

    private final boolean t(dy dyVar, ai aiVar, int i7) {
        com.google.android.libraries.navigation.internal.pi.b bVarH;
        ax axVar = aiVar instanceof ax ? (ax) aiVar : null;
        return (axVar == null || axVar.h() == null || !s(dyVar, axVar, i7) || (bVarH = axVar.h()) == null || !((s) dyVar).f31847g.a(new com.google.android.libraries.navigation.internal.pj.d(axVar.f31340c, bVarH), new dp(false), i7)) ? false : true;
    }

    private final boolean u(dy dyVar, ai aiVar, boolean z6, int i7) {
        com.google.android.libraries.navigation.internal.pi.b bVarG;
        boolean z7 = aiVar instanceof ax;
        ax axVar = z7 ? (ax) aiVar : null;
        return (!z7 || (axVar != null ? r(dyVar, axVar, z6, i7) : false)) && (bVarG = aiVar.g()) != null && ((s) dyVar).f31847g.a(new com.google.android.libraries.navigation.internal.pj.d(aiVar.A(), bVarG), new dp(z6), i7);
    }

    private static boolean v(com.google.android.libraries.navigation.internal.pj.c cVar, com.google.android.libraries.navigation.internal.pj.d dVar, com.google.android.libraries.navigation.internal.pj.f fVar, int i7) {
        return cVar.a(dVar, fVar, i7);
    }

    /* JADX WARN: Type inference failed for: r0v34, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v40, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v3, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v21, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v12, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v16, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    private final void w(ea eaVar, dy dyVar) {
        com.google.android.libraries.navigation.internal.ya.an anVar;
        com.google.android.libraries.navigation.internal.ya.an anVar2;
        s sVar = (s) dyVar;
        if (sVar.f31845e) {
            eg egVar = this.f31750a;
            if (!eaVar.a().f31738e || eaVar.b().A()) {
                anVar = com.google.android.libraries.navigation.internal.ya.a.f39427a;
            } else {
                ?? C = eaVar.c().c();
                if (egVar.f31776d.p(C.z()) != null) {
                    anVar = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                } else {
                    com.google.android.libraries.navigation.internal.ace.ed edVar = ((b) C.A()).f31449b;
                    if (edVar == null) {
                        anVar2 = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                    } else {
                        com.google.android.libraries.navigation.internal.ya.an anVarH = com.google.android.libraries.navigation.internal.ya.an.h((ea) egVar.f31779g.get(edVar));
                        if (anVarH.g()) {
                            ea eaVar2 = (ea) anVarH.c();
                            egVar.f31776d.b(eaVar2.c().c().z());
                            if (eaVar2.b().e() != 0) {
                                egVar.f31777e.b(eaVar2.b().e());
                            } else if (!eaVar2.b().s().isEmpty()) {
                                egVar.f31778f.remove(eaVar2.b().s());
                            }
                            egVar.f31779g.remove(edVar);
                            ((ea) anVarH.c()).c().c().C(1);
                        }
                        anVar2 = anVarH;
                    }
                    if (anVar2.g()) {
                        ?? C2 = ((ea) anVar2.c()).c().c();
                        if (!egVar.f31773a.c(C2.z())) {
                            C2.D(2);
                        }
                    }
                    egVar.f31776d.a(C.z(), eaVar);
                    long j7 = ((b) C.A()).f31450c;
                    String str = ((b) C.A()).f31452e;
                    boolean z6 = ((b) C.A()).f31455h;
                    if (j7 != 0 && !z6) {
                        egVar.f31777e.a(j7, eaVar);
                    }
                    if (j7 == 0 && !str.isEmpty() && !z6) {
                        egVar.f31778f.put(str, eaVar);
                    }
                    com.google.android.libraries.navigation.internal.ace.ed edVar2 = ((b) C.A()).f31449b;
                    if (edVar2 != null) {
                        egVar.f31779g.put(edVar2, eaVar);
                    }
                    if (!egVar.f31773a.c(C.z())) {
                        C.C(2);
                    }
                    anVar = anVar2;
                }
            }
            boolean z7 = false;
            if (anVar.g()) {
                ?? C3 = ((ea) anVar.c()).c().c();
                com.google.android.libraries.navigation.internal.pj.c cVar = sVar.f31847g;
                ej ejVarA = C3.A();
                for (com.google.android.libraries.navigation.internal.pj.b bVar : cVar.f31921c) {
                    if (bVar != null) {
                        int i7 = 0;
                        while (i7 < bVar.f31918a.size()) {
                            if (((com.google.android.libraries.navigation.internal.pj.d) bVar.f31918a.get(i7)).f31925a == ejVarA) {
                                int size = bVar.f31918a.size() - 1;
                                ArrayList arrayList = bVar.f31918a;
                                arrayList.set(i7, (com.google.android.libraries.navigation.internal.pj.d) arrayList.get(size));
                                bVar.f31918a.remove(size);
                            } else {
                                i7++;
                            }
                        }
                    }
                }
                C3.D(1);
            }
            boolean zH = eaVar.b().g().h();
            if (eaVar.c().g() && (eaVar.c().c() instanceof ah)) {
                z7 = true;
            }
            if (eaVar.b().A()) {
                ej ejVarB = eaVar.b();
                if (!eaVar.a().f31738e) {
                    if (eaVar.a().f31740g && ejVarB.x()) {
                        this.f31769x.h(ejVarB, cl.f31630a);
                        this.f31767v.c(ejVarB, 7);
                        return;
                    }
                    return;
                }
                ?? C4 = eaVar.c().c();
                this.f31765t.add(C4);
                if (eaVar.a().f31739f) {
                    this.f31769x.h(C4.A(), cl.f31631b);
                    this.f31767v.c(ejVarB, 5);
                    return;
                }
                return;
            }
            if (!zH || z7) {
                return;
            }
            float f7 = sVar.f31842b;
            ej ejVarB2 = eaVar.b();
            if (f7 >= 14.0f && ejVarB2.g().h() && this.f31768w.j() && ejVarB2.J()) {
                com.google.android.libraries.navigation.internal.ace.ed edVarN = ejVarB2.n();
                com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.bh.W);
                edVarN.h(bhVarS);
                Object objK = edVarN.A.k(bhVarS.f15126d);
                com.google.android.libraries.navigation.internal.yc.er erVarE = com.google.android.libraries.navigation.internal.yc.da.c(((com.google.android.libraries.navigation.internal.abv.j) (objK == null ? bhVarS.f15124b : bhVarS.c(objK))).f11153b).d(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.pf.dl
                    @Override // com.google.android.libraries.navigation.internal.ya.aa
                    public final Object a(Object obj) {
                        com.google.android.libraries.navigation.internal.pb.d dVarB = com.google.android.libraries.navigation.internal.pb.d.b((com.google.android.libraries.navigation.internal.abv.h) obj);
                        return dVarB != null ? dVarB : com.google.android.libraries.navigation.internal.pb.d.f31050a;
                    }
                }).e();
                if (!erVarE.isEmpty()) {
                    this.f31764s.addAll(erVarE);
                }
            }
            if (!eaVar.b().A()) {
                ej ejVarB3 = eaVar.b();
                if (eaVar.a().f31740g && ejVarB3.x()) {
                    this.f31769x.h(ejVarB3, cl.f31630a);
                    this.f31767v.c(ejVarB3, 7);
                }
            }
            ej ejVarB4 = eaVar.b();
            if (eaVar.a().f31740g && ejVarB4.x()) {
                this.f31769x.h(ejVarB4, cl.f31630a);
                this.f31767v.c(ejVarB4, 7);
                return;
            }
            if (eaVar.a().f31738e) {
                ax axVar = (ax) eaVar.c().c();
                if (!eaVar.a().f31739f) {
                    this.f31767v.c(ejVarB4, 6);
                    return;
                }
                if (axVar.B) {
                    if (axVar.H()) {
                        this.f31767v.c(ejVarB4, 3);
                        return;
                    } else {
                        this.f31767v.c(ejVarB4, 1);
                        return;
                    }
                }
                if (axVar.H()) {
                    this.f31767v.c(ejVarB4, 4);
                } else {
                    this.f31767v.c(ejVarB4, 2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    @Override // com.google.android.libraries.navigation.internal.pf.ct
    public final void a() {
        Iterator it = Collections.unmodifiableCollection(this.f31750a.f31776d.values()).iterator();
        while (it.hasNext()) {
            m(((ea) it.next()).c().c());
        }
        Iterator it2 = Collections.unmodifiableCollection(this.f31750a.f31773a.values()).iterator();
        while (it2.hasNext()) {
            m(((ea) it2.next()).c().c());
        }
        this.f31750a.c();
        this.f31753d.e();
    }

    /* JADX WARN: Code duplicated, block: B:554:0x0be5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:730:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v14, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v10, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v12, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v8, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.libraries.navigation.internal.pf.ec] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r23v0, types: [com.google.android.libraries.navigation.internal.pf.ec] */
    /* JADX WARN: Type inference failed for: r29v0, types: [com.google.android.libraries.navigation.internal.pf.dq] */
    /* JADX WARN: Type inference failed for: r29v1 */
    /* JADX WARN: Type inference failed for: r29v2 */
    /* JADX WARN: Type inference failed for: r29v3 */
    /* JADX WARN: Type inference failed for: r29v4 */
    /* JADX WARN: Type inference failed for: r29v5 */
    /* JADX WARN: Type inference failed for: r29v6 */
    /* JADX WARN: Type inference failed for: r29v7 */
    /* JADX WARN: Type inference failed for: r29v8 */
    /* JADX WARN: Type inference failed for: r5v41, types: [com.google.android.libraries.navigation.internal.pf.ce] */
    /* JADX WARN: Type inference failed for: r5v45, types: [com.google.android.libraries.navigation.internal.pf.co] */
    /* JADX WARN: Type inference failed for: r5v48, types: [com.google.android.libraries.navigation.internal.pf.ce] */
    /* JADX WARN: Type inference failed for: r5v50, types: [com.google.android.libraries.navigation.internal.pf.ce] */
    /* JADX WARN: Type inference failed for: r5v54, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v43, types: [com.google.android.libraries.navigation.internal.pf.cz] */
    /* JADX WARN: Type inference failed for: r6v45, types: [com.google.android.libraries.navigation.internal.pf.co] */
    /* JADX WARN: Type inference failed for: r6v49, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v54, types: [com.google.android.libraries.navigation.internal.pf.co] */
    /* JADX WARN: Type inference failed for: r7v61, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v64, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v72, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v23, types: [com.google.android.libraries.navigation.internal.pf.ce] */
    /* JADX WARN: Type inference failed for: r8v25, types: [com.google.android.libraries.navigation.internal.pf.cz] */
    /* JADX WARN: Type inference failed for: r8v28, types: [com.google.android.libraries.navigation.internal.pf.ce] */
    /* JADX WARN: Type inference failed for: r8v43, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:601:? -> B:114:0x02d5). Please report as a decompilation issue!!! */
    @Override // com.google.android.libraries.navigation.internal.pf.ct
    public final void b(com.google.android.libraries.navigation.internal.oj.t tVar, cr crVar, com.google.android.libraries.navigation.internal.ph.d dVar, com.google.android.libraries.navigation.internal.ps.aq aqVar, boolean z6, dq dqVar, com.google.android.libraries.navigation.internal.nu.af afVar) throws Throwable {
        ?? r29;
        Throwable th;
        s sVar;
        Object obj;
        Throwable th2;
        ah ahVar;
        boolean z7;
        ea eaVarI;
        hc hcVar;
        com.google.android.libraries.navigation.internal.yc.er erVarQ;
        int i7;
        com.google.android.libraries.navigation.internal.nu.ae aeVarC;
        Iterator it;
        HashSet hashSet;
        s sVar2;
        ?? r6 = this;
        com.google.android.libraries.navigation.internal.ya.ar.q(dVar);
        com.google.android.libraries.navigation.internal.ya.ar.q(aqVar);
        int size = crVar.f31652b.size();
        String[] strArr = com.google.android.libraries.navigation.internal.nk.e.f29327a;
        Trace.setCounter("numInputLabels", size);
        q qVar = new q();
        qVar.g(crVar.f31652b.size());
        qVar.f(crVar.f31656f.size());
        qVar.c(SystemClock.elapsedRealtime());
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("Labeler.placeLabels");
        try {
            r6.f31769x.f31647h.getAndIncrement();
            com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("Labeler.placeLabels - prepareArea");
            try {
                try {
                    cw cwVarA = cv.a(tVar, dVar.f31898f);
                    co coVar = r6.f31769x;
                    com.google.android.libraries.navigation.internal.pi.a aVar = cwVarA.f31677b;
                    coVar.f31648i = aVar;
                    com.google.android.libraries.navigation.internal.pj.c cVar = new com.google.android.libraries.navigation.internal.pj.c(cwVarA.f31676a, aVar);
                    com.google.android.libraries.navigation.internal.pi.a aVar2 = cVar.f31919a;
                    if (dVarB2 != null) {
                        Trace.endSection();
                    }
                    dqVar = dVarB;
                    s sVar3 = sVar;
                    com.google.android.libraries.navigation.internal.pi.a aVar3 = aVar2;
                    try {
                        sVar = new s(tVar, tVar.u().f30062k, aqVar, dVar, cVar, r6.f31753d.f31682a, (com.google.android.libraries.navigation.internal.nv.n) r6.f31766u.a());
                        com.google.android.libraries.navigation.internal.ps.aq aqVar2 = r6.E;
                        r6.E = aqVar;
                        com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("Labeler.placeLabels - clientParams");
                        try {
                            r6.C = sVar3.f31846f.r();
                            if (dVarB3 != null) {
                                Trace.endSection();
                            }
                            com.google.android.libraries.navigation.internal.nk.d dVarB4 = com.google.android.libraries.navigation.internal.nk.e.b("Labeler.placeLabels - destroyInvalid");
                            if (aqVar2 != aqVar || z6) {
                                try {
                                    a();
                                    r6.f31751b.j();
                                    r6.f31757l.b();
                                    r6.f31761p.b();
                                } catch (Throwable th3) {
                                    if (dVarB4 == null) {
                                        throw th3;
                                    }
                                    try {
                                        Trace.endSection();
                                        throw th3;
                                    } catch (Throwable th4) {
                                        th3.addSuppressed(th4);
                                        throw th3;
                                    }
                                }
                            }
                            if (dVarB4 != null) {
                                Trace.endSection();
                            }
                            com.google.android.libraries.navigation.internal.nk.d dVarB5 = com.google.android.libraries.navigation.internal.nk.e.b("Labeler.placeLabels - clearUnplacedLogs");
                            try {
                                r6.f31769x.f();
                                if (dVarB5 != null) {
                                    Trace.endSection();
                                }
                                long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
                                if (r6.A < 0) {
                                    r6.A = jCurrentThreadTimeMillis;
                                }
                                aa aaVar = r6.f31771z;
                                com.google.android.libraries.navigation.internal.nv.n nVar = sVar3.f31846f;
                                com.google.android.libraries.navigation.internal.pi.a aVar4 = cVar.f31920b;
                                com.google.android.libraries.navigation.internal.afa.bz bzVar = new com.google.android.libraries.navigation.internal.afa.bz(((com.google.android.libraries.navigation.internal.afa.bz) crVar.f31655e).f19124h);
                                gi it2 = ((com.google.android.libraries.navigation.internal.afa.bz) crVar.f31655e).l().listIterator();
                                r6 = r6;
                                while (it2.hasNext()) {
                                    try {
                                        com.google.android.libraries.navigation.internal.afa.bh bhVar = (com.google.android.libraries.navigation.internal.afa.bh) it2.next();
                                        int iA = bhVar.a();
                                        com.google.android.libraries.navigation.internal.nu.aa aaVar2 = (com.google.android.libraries.navigation.internal.nu.aa) bhVar.getValue();
                                        et etVar = (et) ((es) aaVar).f31789a.p(iA);
                                        int iB = nVar.b();
                                        if (etVar != null) {
                                            hashSet = new HashSet(etVar.f31797d);
                                            hashSet.addAll(etVar.f31796c);
                                        } else {
                                            hashSet = new HashSet();
                                        }
                                        HashSet hashSet2 = etVar != null ? new HashSet(etVar.f31798e) : new HashSet();
                                        HashSet hashSet3 = new HashSet();
                                        gi giVar = it2;
                                        HashSet hashSet4 = new HashSet();
                                        Iterator it3 = hashSet.iterator();
                                        while (it3.hasNext()) {
                                            Iterator it4 = it3;
                                            er erVar = (er) it3.next();
                                            if (((es) aaVar).d(erVar.f31787b, aVar4, tVar, iB)) {
                                                hashSet4.add(erVar);
                                            } else {
                                                hashSet3.add(erVar);
                                            }
                                            it3 = it4;
                                        }
                                        HashSet hashSet5 = new HashSet();
                                        int iA2 = aaVar2.a();
                                        int iB2 = aaVar2.b();
                                        com.google.android.libraries.navigation.internal.pi.a aVar5 = aVar3;
                                        int iC = aaVar2.c() + iB2;
                                        if (iA2 <= 0 || iB2 < 0 || iB2 > iA2) {
                                            sVar2 = sVar3;
                                            break;
                                        }
                                        hashSet2.addAll(hashSet3);
                                        ArrayList arrayList = new ArrayList(hashSet2);
                                        Collections.sort(arrayList, Collections.reverseOrder());
                                        int size2 = arrayList.size();
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 >= size2) {
                                                sVar2 = sVar3;
                                                break;
                                                break;
                                            }
                                            int i9 = size2;
                                            er erVar2 = (er) arrayList.get(i8);
                                            ArrayList arrayList2 = arrayList;
                                            sVar2 = sVar3;
                                            if (((es) aaVar).d(erVar2.f31787b, aVar4, tVar, iB) && hashSet4.size() < iC) {
                                                hashSet4.add(erVar2);
                                            } else {
                                                if (iA2 <= 0) {
                                                    break;
                                                }
                                                hashSet5.add(erVar2);
                                                iA2--;
                                            }
                                            i8++;
                                            arrayList = arrayList2;
                                            size2 = i9;
                                            sVar3 = sVar2;
                                        }
                                        bzVar.a(iA, new et(aaVar2, hashSet4, hashSet5));
                                        r6 = this;
                                        nVar = nVar;
                                        it2 = giVar;
                                        aVar3 = aVar5;
                                        sVar3 = sVar2;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        r29 = dqVar;
                                        th = th;
                                        if (r29 != 0) {
                                            throw th;
                                        }
                                        try {
                                            Trace.endSection();
                                            throw th;
                                        } catch (Throwable th6) {
                                            th.addSuppressed(th6);
                                            throw th;
                                        }
                                    }
                                }
                                com.google.android.libraries.navigation.internal.pi.a aVar6 = aVar3;
                                final s sVar4 = sVar3;
                                ((es) aaVar).f31789a = bzVar;
                                com.google.android.libraries.navigation.internal.nk.d dVarB6 = com.google.android.libraries.navigation.internal.nk.e.b("Labeler.placeLabels - cameraSetup");
                                try {
                                    try {
                                        com.google.android.libraries.geo.mapcore.api.model.l lVarH = com.google.android.libraries.navigation.internal.oj.j.h(sVar4.f31841a, aVar6.f31899a, aVar6.f31901c, aVar6.f31900b, aVar6.f31902d, this.f31763r);
                                        com.google.android.libraries.geo.mapcore.api.model.ap apVar = lVarH != null ? lVarH.f3758b : null;
                                        com.google.android.libraries.geo.mapcore.api.model.bl blVar = apVar != null ? new com.google.android.libraries.geo.mapcore.api.model.bl(apVar) : null;
                                        if (dVarB6 != null) {
                                            Trace.endSection();
                                        }
                                        this.f31764s.clear();
                                        com.google.android.libraries.navigation.internal.nk.d dVarB7 = com.google.android.libraries.navigation.internal.nk.e.b("Labeler.placeLabels - placeCallouts");
                                        try {
                                            List<ag> list = crVar.f31656f;
                                            if (!list.isEmpty()) {
                                                for (ag agVar : list) {
                                                    Object obj2 = agVar.f31320b;
                                                    synchronized (obj2) {
                                                        try {
                                                            if (agVar.f31319a == null) {
                                                                try {
                                                                } catch (Throwable th7) {
                                                                    th2 = th7;
                                                                    obj = obj2;
                                                                    throw th2;
                                                                }
                                                            } else {
                                                                try {
                                                                    synchronized (agVar.f31320b) {
                                                                        try {
                                                                            ahVar = agVar.f31319a;
                                                                            com.google.android.libraries.navigation.internal.ya.ar.q(ahVar);
                                                                            com.google.android.libraries.navigation.internal.ace.ed edVar = ((b) ahVar.A()).f31448a;
                                                                            obj = obj2;
                                                                            try {
                                                                                if (this.f31750a.b(ahVar.z(), 0L, "").g()) {
                                                                                    t tVar2 = new t();
                                                                                    tVar2.f(6);
                                                                                    tVar2.c(ahVar.f31340c);
                                                                                    eaVarI = tVar2.a();
                                                                                } else if (ahVar.A().ac(sVar4.f31842b)) {
                                                                                    ai aiVarE = e(ahVar.z());
                                                                                    if (aiVarE == null || aiVarE == ahVar) {
                                                                                        if (aiVarE == null) {
                                                                                            ahVar.C(1);
                                                                                        }
                                                                                        if (agVar.f31321c) {
                                                                                            this.B.f31664h.a(agVar.f31322d);
                                                                                            agVar.f31321c = false;
                                                                                            z7 = true;
                                                                                        } else {
                                                                                            z7 = false;
                                                                                        }
                                                                                    } else {
                                                                                        aiVarE.D(1);
                                                                                        t tVar3 = new t();
                                                                                        tVar3.f(6);
                                                                                        tVar3.c(ahVar.f31340c);
                                                                                        eaVarI = tVar3.a();
                                                                                    }
                                                                                } else {
                                                                                    t tVar4 = new t();
                                                                                    tVar4.f(11);
                                                                                    tVar4.c(ahVar.f31340c);
                                                                                    eaVarI = tVar4.a();
                                                                                }
                                                                                w(eaVarI, sVar4);
                                                                                l(eaVarI);
                                                                            } catch (Throwable th8) {
                                                                                th = th8;
                                                                                throw th;
                                                                            }
                                                                        } catch (Throwable th9) {
                                                                            th = th9;
                                                                            throw th;
                                                                        }
                                                                    }
                                                                    w(eaVarI, sVar4);
                                                                    l(eaVarI);
                                                                } catch (Throwable th10) {
                                                                    th = th10;
                                                                    th2 = th;
                                                                    throw th2;
                                                                }
                                                                if (z7) {
                                                                    com.google.android.libraries.navigation.internal.nu.m mVar = this.B.f31664h;
                                                                    ahVar.y(mVar.f29520a, mVar.f29521b);
                                                                }
                                                                eaVarI = ((b) ahVar.f31340c).f31457j ? i(sVar4, ahVar) : h(sVar4, ahVar);
                                                                if (!((u) eaVarI).f31853b.f31738e) {
                                                                    ahVar.D(1);
                                                                }
                                                            }
                                                        } catch (Throwable th11) {
                                                            th = th11;
                                                            obj = obj2;
                                                        }
                                                    }
                                                }
                                            }
                                            if (dVarB7 != null) {
                                                Trace.endSection();
                                            }
                                            com.google.android.libraries.geo.mapcore.api.model.z zVar = new com.google.android.libraries.geo.mapcore.api.model.z();
                                            dq dqVar2 = H;
                                            this.f31758m.f31772a.clear();
                                            this.f31759n.clear();
                                            int i10 = com.google.android.libraries.navigation.internal.op.a.f30135a;
                                            com.google.android.libraries.navigation.internal.nk.d dVarB8 = com.google.android.libraries.navigation.internal.nk.e.b("Labeler.placeLabels - apply styled-off and viewport bound filters");
                                            try {
                                                int i11 = 0;
                                                for (Iterator it5 = crVar.f31652b.iterator(); it5.hasNext(); it5 = it) {
                                                    ej ejVar = (ej) it5.next();
                                                    if (sVar4.f31846f.o()) {
                                                        it = it5;
                                                        if (this.f31761p.d(c(ejVar.n(), sVar4.h(), ejVar.j() != null ? ejVar.j().f32777b : sVar4.f31843c, sVar4.f31844d, ejVar.H()))) {
                                                            ejVar.n();
                                                        }
                                                    } else {
                                                        it = it5;
                                                    }
                                                    if (ejVar.P() || q(ejVar, blVar, zVar)) {
                                                        if (ejVar.ai()) {
                                                            this.f31758m.f31772a.add(ejVar);
                                                        } else {
                                                            this.f31759n.add(ejVar);
                                                        }
                                                        if (ejVar.am()) {
                                                            i11++;
                                                        }
                                                    } else {
                                                        ejVar.n();
                                                    }
                                                }
                                                if (dVarB8 != null) {
                                                    Trace.endSection();
                                                }
                                                com.google.android.libraries.navigation.internal.nk.d dVarB9 = com.google.android.libraries.navigation.internal.nk.e.b("Labeler.placeLabels - apply deduping rules");
                                                try {
                                                    this.f31760o.clear();
                                                    this.f31760o.ensureCapacity(this.f31759n.size());
                                                    this.f31756k.a(dqVar2, this.f31759n, this.f31760o);
                                                    if (dVarB9 != null) {
                                                        Trace.endSection();
                                                    }
                                                    com.google.android.libraries.navigation.internal.nk.d dVarB10 = com.google.android.libraries.navigation.internal.nk.e.b("Labeler.expandMultiRepresentationInstances");
                                                    try {
                                                        ArrayList arrayList3 = this.f31760o;
                                                        int size3 = arrayList3.size();
                                                        for (int i12 = 0; i12 < size3; i12++) {
                                                            com.google.android.libraries.navigation.internal.yc.er erVarL = ((ej) arrayList3.get(i12)).l();
                                                            if (!erVarL.isEmpty()) {
                                                                arrayList3.set(i12, (ej) erVarL.get(0));
                                                                for (int i13 = 1; i13 < ((lr) erVarL).f40144c; i13++) {
                                                                    arrayList3.add((ej) erVarL.get(i13));
                                                                }
                                                            }
                                                        }
                                                        if (dVarB10 != null) {
                                                            Trace.endSection();
                                                        }
                                                        com.google.android.libraries.navigation.internal.nk.d dVarB11 = com.google.android.libraries.navigation.internal.nk.e.b("Labeler.placeLabels - apply label annotations");
                                                        if (afVar != null) {
                                                            try {
                                                                hcVar = ((com.google.android.libraries.navigation.internal.ow.ck) afVar).f30506d;
                                                            } catch (Throwable th12) {
                                                                if (dVarB11 == null) {
                                                                    throw th12;
                                                                }
                                                                try {
                                                                    Trace.endSection();
                                                                    throw th12;
                                                                } catch (Throwable th13) {
                                                                    th12.addSuppressed(th13);
                                                                    throw th12;
                                                                }
                                                            }
                                                        } else {
                                                            hcVar = null;
                                                        }
                                                        bh bhVar2 = this.f31757l;
                                                        ArrayList arrayList4 = this.f31760o;
                                                        float fH = sVar4.h();
                                                        g gVar = crVar.f31651a;
                                                        if (hcVar == null) {
                                                            int i14 = com.google.android.libraries.navigation.internal.yc.er.f39868d;
                                                            erVarQ = lr.f40142a;
                                                        } else {
                                                            erVarQ = com.google.android.libraries.navigation.internal.yc.er.q(hcVar);
                                                        }
                                                        bhVar2.a(arrayList4, fH, new f(gVar, erVarQ));
                                                        if (dVarB11 != null) {
                                                            Trace.endSection();
                                                        }
                                                        com.google.android.libraries.navigation.internal.nk.d dVarB12 = com.google.android.libraries.navigation.internal.nk.e.b("Labeler.placeLabels - apply styled-off and zoom filters");
                                                        int i15 = 0;
                                                        while (i15 < this.f31760o.size()) {
                                                            try {
                                                                if (((ej) this.f31760o.get(i15)).ac(sVar4.f31842b)) {
                                                                    if (sVar4.f31846f.o()) {
                                                                        if (this.f31761p.d(c(((ej) this.f31760o.get(i15)).n(), sVar4.h(), ((ej) this.f31760o.get(i15)).j() != null ? ((ej) this.f31760o.get(i15)).j().f32777b : sVar4.f31843c, sVar4.f31844d, ((ej) this.f31760o.get(i15)).H()))) {
                                                                        }
                                                                    }
                                                                    i15++;
                                                                }
                                                                int size4 = this.f31760o.size() - 1;
                                                                ArrayList arrayList5 = this.f31760o;
                                                                arrayList5.set(i15, (ej) arrayList5.get(size4));
                                                                this.f31760o.remove(size4);
                                                            } catch (Throwable th14) {
                                                                if (dVarB12 == null) {
                                                                    throw th14;
                                                                }
                                                                try {
                                                                    Trace.endSection();
                                                                    throw th14;
                                                                } catch (Throwable th15) {
                                                                    th14.addSuppressed(th15);
                                                                    throw th14;
                                                                }
                                                            }
                                                        }
                                                        if (dVarB12 != null) {
                                                            Trace.endSection();
                                                        }
                                                        ArrayList arrayList6 = this.f31760o;
                                                        Collections.sort(arrayList6, Collections.reverseOrder(new ci(arrayList6, new com.google.android.libraries.navigation.internal.ya.as() { // from class: com.google.android.libraries.navigation.internal.pf.do
                                                            @Override // com.google.android.libraries.navigation.internal.ya.as
                                                            public final boolean a(Object obj3) {
                                                                ej ejVar2 = (ej) obj3;
                                                                int i16 = ec.f31746g;
                                                                return ((s) sVar4).f31846f.n() && !ejVar2.ah();
                                                            }
                                                        })));
                                                        com.google.android.libraries.navigation.internal.nk.d dVarB13 = com.google.android.libraries.navigation.internal.nk.e.b("Labeler.placeLabels - iterateFeatures");
                                                        try {
                                                            ArrayList<ej> arrayList7 = new ArrayList(this.f31760o.size());
                                                            ArrayList arrayList8 = new ArrayList((int) (((double) i11) * 1.3d));
                                                            ej ejVar2 = null;
                                                            for (int i16 = 0; i16 < this.f31760o.size(); i16++) {
                                                                ej ejVar3 = (ej) this.f31760o.get(i16);
                                                                if (ejVar3.ac(sVar4.f31842b)) {
                                                                    com.google.android.libraries.navigation.internal.ace.ed edVarN = ejVar3.n();
                                                                    Iterator it6 = crVar.f31654d.iterator();
                                                                    do {
                                                                        if (!it6.hasNext()) {
                                                                            boolean z8 = afVar != null && afVar.b(ejVar3);
                                                                            boolean z9 = ejVar2 == null && ejVar3.K();
                                                                            if (!z8) {
                                                                                if (ejVar3.am()) {
                                                                                    arrayList8.add(new eb(ejVar3));
                                                                                    break;
                                                                                } else {
                                                                                    arrayList7.add(ejVar3);
                                                                                    break;
                                                                                }
                                                                            }
                                                                            if (!z9) {
                                                                                break;
                                                                            }
                                                                            com.google.android.libraries.navigation.internal.ya.ar.q(afVar);
                                                                            com.google.android.libraries.navigation.internal.nu.ae aeVarA = afVar.a(ejVar3, sVar4.f31842b);
                                                                            ej ejVar4 = aeVarA.f29466a;
                                                                            if (aeVarA.f29467b) {
                                                                                ejVar4.n();
                                                                                ea eaVarJ = j(sVar4, ejVar4, this.f31771z);
                                                                                w(eaVarJ, sVar4);
                                                                                l(eaVarJ);
                                                                            } else {
                                                                                ejVar4.n();
                                                                                if (ejVar4.am()) {
                                                                                    arrayList8.add(new eb(ejVar4));
                                                                                } else {
                                                                                    arrayList7.add(ejVar4);
                                                                                }
                                                                            }
                                                                            ejVar2 = ejVar3;
                                                                            break;
                                                                        }
                                                                    } while (!((com.google.android.libraries.navigation.internal.ya.as) it6.next()).a(edVarN));
                                                                }
                                                            }
                                                            com.google.android.libraries.navigation.internal.afa.bz bzVar2 = new com.google.android.libraries.navigation.internal.afa.bz();
                                                            qVar.d(arrayList8.size() + arrayList7.size());
                                                            Iterator it7 = arrayList8.iterator();
                                                            while (it7.hasNext()) {
                                                                eb ebVar = (eb) it7.next();
                                                                Iterator it8 = it7;
                                                                int iC2 = c(ebVar.f31744a.n(), sVar4.h(), ebVar.f31744a.j() != null ? ebVar.f31744a.j().f32777b : sVar4.f31843c, sVar4.f31844d, ebVar.f31744a.H());
                                                                if (bzVar2.c(iC2)) {
                                                                    t tVar5 = new t();
                                                                    tVar5.f(6);
                                                                    tVar5.c(ebVar.f31744a);
                                                                    ebVar.f31745b = com.google.android.libraries.navigation.internal.ya.an.i(tVar5.a());
                                                                } else {
                                                                    ea eaVarJ2 = j(sVar4, ebVar.f31744a, this.f31771z);
                                                                    ebVar.f31745b = com.google.android.libraries.navigation.internal.ya.an.i(eaVarJ2);
                                                                    bzVar2.a(iC2, eaVarJ2);
                                                                }
                                                                it7 = it8;
                                                            }
                                                            Iterator it9 = arrayList8.iterator();
                                                            while (it9.hasNext()) {
                                                                eb ebVar2 = (eb) it9.next();
                                                                if (!ebVar2.f31745b.g()) {
                                                                    break;
                                                                }
                                                                Object objC = ebVar2.f31745b.c();
                                                                if (((ea) objC).a().f31738e) {
                                                                    ?? C = ((ea) objC).c().c();
                                                                    if (C instanceof ax) {
                                                                        ax axVar = (ax) C;
                                                                        if (o(axVar) && n(C) && axVar.g() != null) {
                                                                            axVar.A = u(sVar4, axVar, !C.A().ao(), 1);
                                                                        }
                                                                    }
                                                                }
                                                                Object objC2 = ebVar2.f31745b.c();
                                                                w((ea) objC2, sVar4);
                                                                l((ea) objC2);
                                                            }
                                                            int iA3 = sVar4.f31846f.a();
                                                            if (sVar4.f31841a.u().f30063l <= 0.0f || iA3 <= 0) {
                                                                Iterator it10 = arrayList7.iterator();
                                                                while (it10.hasNext()) {
                                                                    ea eaVarJ3 = j(sVar4, (ej) it10.next(), this.f31771z);
                                                                    w(eaVarJ3, sVar4);
                                                                    l(eaVarJ3);
                                                                }
                                                            } else {
                                                                com.google.android.libraries.navigation.internal.afa.aq aqVar3 = new com.google.android.libraries.navigation.internal.afa.aq();
                                                                for (ej ejVar5 : arrayList7) {
                                                                    int iS = aqVar3.s(ejVar5.T());
                                                                    if (iS < iA3) {
                                                                        ea eaVarJ4 = j(sVar4, ejVar5, this.f31771z);
                                                                        w(eaVarJ4, sVar4);
                                                                        if (eaVarJ4.a().f31738e) {
                                                                            aqVar3.a(ejVar5.T(), iS + 1);
                                                                        }
                                                                        l(eaVarJ4);
                                                                    }
                                                                }
                                                            }
                                                            while (it9.hasNext()) {
                                                                com.google.android.libraries.navigation.internal.ya.an anVar = ((eb) it9.next()).f31745b;
                                                                if (anVar.g()) {
                                                                    l((ea) anVar.c());
                                                                }
                                                            }
                                                            if (ejVar2 != null && afVar != null && (aeVarC = afVar.c()) != null) {
                                                                ea eaVarK = k(sVar4, aeVarC.f29466a);
                                                                w(eaVarK, sVar4);
                                                                l(eaVarK);
                                                                if (eaVarK.a().f31738e) {
                                                                    this.f31771z.a(aeVarC.f29466a);
                                                                }
                                                            }
                                                            if (dVarB13 != null) {
                                                                Trace.endSection();
                                                            }
                                                            this.f31768w.i(this.f31764s);
                                                            Trace.setCounter("numLabelsCreated", this.F);
                                                            this.F = 0;
                                                            eg egVar = this.f31750a;
                                                            com.google.android.libraries.navigation.internal.yc.em emVar = new com.google.android.libraries.navigation.internal.yc.em();
                                                            com.google.android.libraries.navigation.internal.yc.em emVar2 = new com.google.android.libraries.navigation.internal.yc.em();
                                                            com.google.android.libraries.navigation.internal.yc.em emVar3 = new com.google.android.libraries.navigation.internal.yc.em();
                                                            ex exVar = new ex();
                                                            ge geVarA = ((com.google.android.libraries.navigation.internal.afa.bb) ((com.google.android.libraries.navigation.internal.afa.be) egVar.f31773a).l()).listIterator();
                                                            while (geVarA.hasNext()) {
                                                                ea eaVar = (ea) ((com.google.android.libraries.navigation.internal.afa.bh) geVarA.next()).getValue();
                                                                int iZ = eaVar.c().c().z();
                                                                ea eaVar2 = (ea) egVar.f31776d.p(iZ);
                                                                if (eaVar2 != null) {
                                                                    emVar3.h(new w(eaVar, eaVar2));
                                                                    exVar.c(iZ);
                                                                    geVarA.remove();
                                                                }
                                                            }
                                                            ge geVarA2 = ((com.google.android.libraries.navigation.internal.afa.bb) ((com.google.android.libraries.navigation.internal.afa.be) egVar.f31773a).l()).listIterator();
                                                            while (geVarA2.hasNext()) {
                                                                ea eaVar3 = (ea) ((com.google.android.libraries.navigation.internal.afa.bh) geVarA2.next()).getValue();
                                                                ?? C2 = eaVar3.c().c();
                                                                if (!((b) C2.A()).f31455h) {
                                                                    long j7 = ((b) C2.A()).f31450c;
                                                                    String str = ((b) C2.A()).f31452e;
                                                                    if (j7 == 0) {
                                                                        if (!str.isEmpty()) {
                                                                            j7 = 0;
                                                                        }
                                                                    }
                                                                    ea eaVar4 = j7 != 0 ? (ea) egVar.f31777e.aN(j7) : (ea) egVar.f31778f.get(str);
                                                                    if (eaVar4 != null && !exVar.f(eaVar4.c().c().z())) {
                                                                        emVar3.h(new w(eaVar3, eaVar4));
                                                                        exVar.c(eaVar4.c().c().z());
                                                                        geVarA2.remove();
                                                                        C2.D(2);
                                                                    }
                                                                }
                                                            }
                                                            ge geVarA3 = ((com.google.android.libraries.navigation.internal.afa.bb) ((com.google.android.libraries.navigation.internal.afa.be) egVar.f31773a).l()).listIterator();
                                                            while (geVarA3.hasNext()) {
                                                                com.google.android.libraries.navigation.internal.afa.bh bhVar3 = (com.google.android.libraries.navigation.internal.afa.bh) geVarA3.next();
                                                                ?? C3 = ((ea) bhVar3.getValue()).c().c();
                                                                emVar.h((ea) bhVar3.getValue());
                                                                C3.D(2);
                                                            }
                                                            ge geVarA4 = ((com.google.android.libraries.navigation.internal.afa.bb) ((com.google.android.libraries.navigation.internal.afa.be) egVar.f31776d).l()).listIterator();
                                                            while (geVarA4.hasNext()) {
                                                                com.google.android.libraries.navigation.internal.afa.bh bhVar4 = (com.google.android.libraries.navigation.internal.afa.bh) geVarA4.next();
                                                                if (!exVar.f(((ea) bhVar4.getValue()).c().c().z())) {
                                                                    emVar2.h((ea) bhVar4.getValue());
                                                                }
                                                            }
                                                            com.google.android.libraries.navigation.internal.afb.ea eaVar5 = egVar.f31774b;
                                                            egVar.f31774b = egVar.f31777e;
                                                            egVar.f31777e = eaVar5;
                                                            eaVar5.clear();
                                                            ey eyVar = egVar.f31775c;
                                                            egVar.f31775c = egVar.f31778f;
                                                            egVar.f31778f = eyVar;
                                                            eyVar.clear();
                                                            egVar.f31779g.clear();
                                                            com.google.android.libraries.navigation.internal.afa.bj bjVar = egVar.f31773a;
                                                            egVar.f31773a = egVar.f31776d;
                                                            egVar.f31776d = bjVar;
                                                            bjVar.clear();
                                                            v vVar = new v(emVar.g(), emVar2.g(), emVar3.g());
                                                            qVar.b(((lr) vVar.f31857b).f40144c);
                                                            qVar.h(((lr) vVar.f31858c).f40144c);
                                                            qVar.e(((lr) vVar.f31856a).f40144c);
                                                            if (sVar4.f31845e) {
                                                                com.google.android.libraries.navigation.internal.yc.er erVar3 = vVar.f31856a;
                                                                int i17 = ((lr) erVar3).f40144c;
                                                                for (int i18 = 0; i18 < i17; i18++) {
                                                                    m(((ea) erVar3.get(i18)).c().c());
                                                                }
                                                                com.google.android.libraries.navigation.internal.yc.er erVar4 = vVar.f31858c;
                                                                int i19 = ((lr) erVar4).f40144c;
                                                                for (int i20 = 0; i20 < i19; i20++) {
                                                                    ef efVar = (ef) erVar4.get(i20);
                                                                    ?? C4 = efVar.b().c().c();
                                                                    ?? C5 = efVar.a().c().c();
                                                                    boolean z10 = efVar.a().a().f31739f;
                                                                    if (C4 == C5) {
                                                                        boolean zG = this.f31769x.g(C5.z());
                                                                        if (z10) {
                                                                            this.f31754e.d(C5, this.f31769x.b(C5));
                                                                        } else if (zG) {
                                                                            this.f31769x.e(C5.z());
                                                                            this.f31754e.d(C5, com.google.android.libraries.navigation.internal.ya.a.f39427a);
                                                                        }
                                                                    } else {
                                                                        if (!C5.G()) {
                                                                            com.google.android.libraries.navigation.internal.ya.an anVarB = z10 ? this.f31769x.b(C5) : com.google.android.libraries.navigation.internal.ya.a.f39427a;
                                                                            if (C5.r()) {
                                                                                this.f31754e.a(C5, anVarB);
                                                                            }
                                                                            C5.E(true);
                                                                        }
                                                                        if (C4.G()) {
                                                                            if (C4.r()) {
                                                                                this.f31754e.c(C4);
                                                                            }
                                                                            this.f31769x.e(C4.z());
                                                                            C4.E(false);
                                                                        }
                                                                        this.f31753d.d(C4, C5);
                                                                    }
                                                                }
                                                                i7 = 0;
                                                                com.google.android.libraries.navigation.internal.yc.er erVar5 = vVar.f31857b;
                                                                int i21 = ((lr) erVar5).f40144c;
                                                                for (int i22 = 0; i22 < i21; i22++) {
                                                                    ea eaVar6 = (ea) erVar5.get(i22);
                                                                    ?? C6 = eaVar6.c().c();
                                                                    com.google.android.libraries.navigation.internal.ya.an anVarB2 = eaVar6.a().f31739f ? this.f31769x.b(C6) : com.google.android.libraries.navigation.internal.ya.a.f39427a;
                                                                    if (!C6.G()) {
                                                                        if (C6.r()) {
                                                                            this.f31754e.a(C6, anVarB2);
                                                                        }
                                                                        this.f31753d.a(C6);
                                                                        C6.E(true);
                                                                    }
                                                                }
                                                                this.f31752c.b(vVar);
                                                                Trace.setCounter("numLabelsPlaced", ((lr) vVar.f31857b).f40144c + ((lr) vVar.f31858c).f40144c);
                                                            } else {
                                                                i7 = 0;
                                                            }
                                                            for (int i23 = i7; i23 < this.f31765t.size(); i23++) {
                                                                ((ai) this.f31765t.get(i23)).D(1);
                                                            }
                                                            this.f31765t.clear();
                                                            long jCurrentThreadTimeMillis2 = SystemClock.currentThreadTimeMillis();
                                                            long j8 = this.A;
                                                            long j9 = jCurrentThreadTimeMillis2 - j8;
                                                            if (j8 > 0 && j9 > TimeUnit.SECONDS.toMillis(20L)) {
                                                                TimeUnit.MILLISECONDS.toSeconds(j9);
                                                            }
                                                            this.A = -1L;
                                                            this.f31770y.b(this.f31767v.a());
                                                            this.f31767v.b();
                                                            qVar.f31824a = SystemClock.elapsedRealtime();
                                                            qVar.f31825b = (byte) (qVar.f31825b | UnsignedBytes.MAX_POWER_OF_TWO);
                                                            this.G.set(qVar.a());
                                                            if (dqVar != 0) {
                                                                Trace.endSection();
                                                            }
                                                        } catch (Throwable th16) {
                                                            if (dVarB13 == null) {
                                                                throw th16;
                                                            }
                                                            try {
                                                                Trace.endSection();
                                                                throw th16;
                                                            } catch (Throwable th17) {
                                                                th16.addSuppressed(th17);
                                                                throw th16;
                                                            }
                                                        }
                                                    } catch (Throwable th18) {
                                                        if (dVarB10 == null) {
                                                            throw th18;
                                                        }
                                                        try {
                                                            Trace.endSection();
                                                            throw th18;
                                                        } catch (Throwable th19) {
                                                            th18.addSuppressed(th19);
                                                            throw th18;
                                                        }
                                                    }
                                                } catch (Throwable th20) {
                                                    if (dVarB9 == null) {
                                                        throw th20;
                                                    }
                                                    try {
                                                        Trace.endSection();
                                                        throw th20;
                                                    } catch (Throwable th21) {
                                                        th20.addSuppressed(th21);
                                                        throw th20;
                                                    }
                                                }
                                            } catch (Throwable th22) {
                                                if (dVarB8 == null) {
                                                    throw th22;
                                                }
                                                try {
                                                    Trace.endSection();
                                                    throw th22;
                                                } catch (Throwable th23) {
                                                    th22.addSuppressed(th23);
                                                    throw th22;
                                                }
                                            }
                                        } catch (Throwable th24) {
                                            if (dVarB7 == null) {
                                                throw th24;
                                            }
                                            try {
                                                Trace.endSection();
                                                throw th24;
                                            } catch (Throwable th25) {
                                                th24.addSuppressed(th25);
                                                throw th24;
                                            }
                                        }
                                    } catch (Throwable th26) {
                                        th = th26;
                                        Throwable th27 = th;
                                        if (dVarB6 == null) {
                                            throw th27;
                                        }
                                        try {
                                            Trace.endSection();
                                            throw th27;
                                        } catch (Throwable th28) {
                                            th27.addSuppressed(th28);
                                            throw th27;
                                        }
                                    }
                                } catch (Throwable th29) {
                                    th = th29;
                                }
                            } catch (Throwable th30) {
                                if (dVarB5 == null) {
                                    throw th30;
                                }
                                try {
                                    Trace.endSection();
                                    throw th30;
                                } catch (Throwable th31) {
                                    th30.addSuppressed(th31);
                                    throw th30;
                                }
                            }
                        } catch (Throwable th32) {
                            if (dVarB3 == null) {
                                throw th32;
                            }
                            try {
                                Trace.endSection();
                                throw th32;
                            } catch (Throwable th33) {
                                th32.addSuppressed(th33);
                                throw th32;
                            }
                        }
                    } catch (Throwable th34) {
                        th = th34;
                        r29 = dqVar;
                    }
                } catch (Throwable th35) {
                    dqVar = dVarB;
                    if (dVarB2 == null) {
                        throw th35;
                    }
                    try {
                        Trace.endSection();
                        throw th35;
                    } catch (Throwable th36) {
                        th35.addSuppressed(th36);
                        throw th35;
                    }
                }
            } catch (Throwable th37) {
                th = th37;
                r29 = dqVar;
                th = th;
                if (r29 != 0) {
                    throw th;
                }
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th38) {
            th = th38;
            r29 = dVarB;
        }
    }
}
