package com.google.android.libraries.navigation.internal.ow;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.hardware.SensorManager;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.ace.jn;
import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class gi extends com.google.android.libraries.navigation.internal.no.f {
    private final com.google.android.libraries.navigation.internal.aff.a A;
    private final com.google.android.libraries.navigation.internal.ou.c B;
    private final String D;
    private final Integer E;
    private final com.google.android.libraries.navigation.internal.gb.f F;
    private final com.google.android.libraries.navigation.internal.mb.b G;
    private final com.google.android.libraries.navigation.internal.ih.e H;
    private final com.google.android.libraries.navigation.internal.my.a I;
    private final com.google.android.libraries.navigation.internal.jx.c J;
    private final com.google.android.libraries.navigation.internal.pn.d K;
    private final com.google.android.libraries.navigation.internal.ir.e L;
    private final com.google.android.libraries.navigation.internal.dq.c M;
    private final com.google.android.libraries.navigation.internal.pl.k N;
    private final com.google.android.libraries.navigation.internal.hl.v O;
    private final com.google.android.libraries.navigation.internal.pa.y P;
    private final com.google.android.libraries.navigation.internal.qj.a Q;
    private final com.google.android.libraries.navigation.internal.ze.bl R;
    private final Executor S;
    private final Executor T;
    private final gh U;
    private final com.google.android.libraries.navigation.internal.oo.e V;
    private final com.google.android.libraries.navigation.internal.qd.ce W;
    private final com.google.android.libraries.geo.mapcore.api.model.aw X;
    private final com.google.android.libraries.navigation.internal.ps.cm Y;
    private final com.google.android.libraries.navigation.internal.ql.c Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aff.a f30788a;
    private final com.google.android.libraries.navigation.internal.ov.g aa;
    private final com.google.android.libraries.navigation.internal.np.r ab;
    private final com.google.android.libraries.navigation.internal.ya.br ac;
    private final boolean ad;
    private final com.google.android.libraries.navigation.internal.ou.a al;
    private final com.google.android.libraries.navigation.internal.qb.a am;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aff.a f30789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f30790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kc.b f30791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f30792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ps.x f30793f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oq.s f30794g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f30795h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f30796i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f30797j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f30798k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.np.m f30799l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qh.h f30800m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Resources f30801n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ze.bl f30802o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f30803p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f30804q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oj.m f30805r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oj.i f30806s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f30807t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.ba f30808u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f30809v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final gn f30810w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f30811x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f30812y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f30813z;
    private final Map C = new EnumMap(com.google.android.libraries.navigation.internal.yc.ez.m(jn.WORLD_ENCODING_LAT_LNG_E7, new com.google.android.libraries.geo.mapcore.api.model.v(), jn.WORLD_ENCODING_LAT_LNG_DOUBLE, new com.google.android.libraries.geo.mapcore.api.model.u(), jn.SCREEN_SPACE_FLOAT, new com.google.android.libraries.geo.mapcore.api.model.at()));
    private final com.google.android.libraries.navigation.internal.ya.br ae = com.google.android.libraries.navigation.internal.ya.bw.a(new fv(this));
    private final com.google.android.libraries.navigation.internal.ya.br af = com.google.android.libraries.navigation.internal.ya.bw.a(new fw(this));
    private final com.google.android.libraries.navigation.internal.ya.br ag = com.google.android.libraries.navigation.internal.ya.bw.a(new fx(this));
    private com.google.android.libraries.navigation.internal.no.e ah = null;
    private com.google.android.libraries.navigation.internal.pm.e ai = null;
    private com.google.android.libraries.navigation.internal.og.a aj = null;
    private final com.google.android.libraries.navigation.internal.aei.a ak = com.google.android.libraries.navigation.internal.iv.a.b(new gf(this));

    static {
        SensorManager.getAltitude(1.0f, 1.0f);
    }

    public gi(String str, Integer num, Resources resources, com.google.android.libraries.navigation.internal.ps.x xVar, com.google.android.libraries.navigation.internal.np.m mVar, Context context, com.google.android.libraries.navigation.internal.pa.y yVar, com.google.android.libraries.navigation.internal.acg.an anVar, com.google.android.libraries.navigation.internal.aei.a aVar, gn gnVar, com.google.android.libraries.navigation.internal.aei.a aVar2, com.google.android.libraries.navigation.internal.aei.a aVar3, com.google.android.libraries.navigation.internal.pl.k kVar, Context context2, com.google.android.libraries.navigation.internal.gb.f fVar, com.google.android.libraries.navigation.internal.kc.b bVar, final com.google.android.libraries.navigation.internal.nv.p pVar, com.google.android.libraries.navigation.internal.ou.c cVar, com.google.android.libraries.navigation.internal.mb.b bVar2, com.google.android.libraries.navigation.internal.ih.e eVar, com.google.android.libraries.navigation.internal.my.a aVar4, com.google.android.libraries.navigation.internal.oq.s sVar, com.google.android.libraries.navigation.internal.ir.e eVar2, com.google.android.libraries.navigation.internal.jx.c cVar2, com.google.android.libraries.navigation.internal.pn.d dVar, com.google.android.libraries.navigation.internal.hi.d dVar2, com.google.android.libraries.navigation.internal.dq.c cVar3, com.google.android.libraries.navigation.internal.qh.h hVar, com.google.android.libraries.navigation.internal.ou.a aVar5, com.google.android.libraries.navigation.internal.qj.a aVar6, com.google.android.libraries.navigation.internal.hl.v vVar, com.google.android.libraries.navigation.internal.ze.bl blVar, com.google.android.libraries.navigation.internal.ze.bl blVar2, Executor executor, Executor executor2, com.google.android.libraries.navigation.internal.ze.bl blVar3, com.google.android.libraries.navigation.internal.qd.ce ceVar, com.google.android.libraries.navigation.internal.oo.e eVar3, com.google.android.libraries.navigation.internal.ps.cm cmVar, com.google.android.libraries.navigation.internal.ov.g gVar, com.google.android.libraries.navigation.internal.ya.br brVar, com.google.android.libraries.navigation.internal.np.r rVar, com.google.android.libraries.navigation.internal.qb.a aVar7, com.google.android.libraries.navigation.internal.ql.c cVar4, com.google.android.libraries.geo.mapcore.api.model.ba baVar, boolean z6) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("PhoenixGoogleMapActivityEnvironment.<init>");
        try {
            this.D = str;
            this.E = num;
            this.f30790c = context2;
            this.F = fVar;
            this.f30791d = bVar;
            Objects.requireNonNull(pVar);
            this.f30788a = new com.google.android.libraries.navigation.internal.aff.a() { // from class: com.google.android.libraries.navigation.internal.ow.fp
                @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
                public final Object a() {
                    return pVar.b();
                }
            };
            this.f30811x = new com.google.android.libraries.navigation.internal.aff.a() { // from class: com.google.android.libraries.navigation.internal.ow.fq
                @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
                public final Object a() {
                    return pVar.a();
                }
            };
            this.f30789b = new com.google.android.libraries.navigation.internal.aff.a() { // from class: com.google.android.libraries.navigation.internal.ow.fr
                @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
                public final Object a() {
                    return pVar.e();
                }
            };
            com.google.android.libraries.navigation.internal.aff.a aVar8 = new com.google.android.libraries.navigation.internal.aff.a() { // from class: com.google.android.libraries.navigation.internal.ow.fs
                @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
                public final Object a() {
                    return pVar.c();
                }
            };
            this.f30812y = aVar8;
            this.f30813z = new com.google.android.libraries.navigation.internal.aff.a() { // from class: com.google.android.libraries.navigation.internal.ow.ft
                @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
                public final Object a() {
                    return pVar.f();
                }
            };
            this.A = new com.google.android.libraries.navigation.internal.aff.a() { // from class: com.google.android.libraries.navigation.internal.ow.fj
                @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
                public final Object a() {
                    return pVar.d();
                }
            };
            this.B = cVar;
            this.G = bVar2;
            this.H = eVar;
            this.I = aVar4;
            this.f30794g = sVar;
            this.L = eVar2;
            this.J = cVar2;
            this.K = dVar;
            this.M = cVar3;
            this.f30800m = hVar;
            this.al = aVar5;
            this.f30795h = dVar2;
            this.O = vVar;
            this.Q = aVar6;
            this.R = blVar;
            this.f30802o = blVar2;
            this.S = executor;
            this.T = executor2;
            this.U = new gh(blVar3);
            this.W = ceVar;
            this.V = eVar3;
            this.Y = cmVar;
            this.aa = gVar;
            this.ac = brVar;
            this.ad = ((com.google.android.libraries.navigation.internal.nv.n) aVar8.a()).p();
            this.f30801n = resources;
            this.f30799l = mVar;
            this.f30797j = aVar;
            this.f30793f = xVar;
            this.f30792e = context;
            this.P = yVar;
            this.X = new com.google.android.libraries.geo.mapcore.api.model.ax(baVar).a(anVar);
            this.f30810w = gnVar;
            this.f30798k = aVar2;
            this.f30796i = aVar3;
            this.N = kVar;
            this.ab = rVar;
            this.am = aVar7;
            this.Z = cVar4;
            com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("PhoenixGoogleMapActivityEnvironment.createCameraPositionSanitizer");
            try {
                com.google.android.libraries.navigation.internal.oj.m mVar2 = new com.google.android.libraries.navigation.internal.oj.m(resources.getDisplayMetrics(), ((com.google.android.libraries.navigation.internal.nv.b) pVar.a()).f29527a);
                if (dVarB2 != null) {
                    Trace.endSection();
                }
                this.f30805r = mVar2;
                this.f30806s = new com.google.android.libraries.navigation.internal.oj.i(mVar2);
                this.f30808u = baVar;
                this.f30807t = z6;
                this.f30809v = com.google.android.libraries.navigation.internal.iv.a.b(new fz(pVar, dVar2, eVar, bVar2));
                this.f30803p = com.google.android.libraries.navigation.internal.ya.bw.a(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.ow.fk
                    @Override // com.google.android.libraries.navigation.internal.ya.br
                    public final Object a() {
                        return Boolean.valueOf(((com.google.android.libraries.navigation.internal.nv.l) this.f30757a.f30788a.a()).y());
                    }
                });
                this.f30804q = com.google.android.libraries.navigation.internal.ya.bw.a(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.ow.fl
                    @Override // com.google.android.libraries.navigation.internal.ya.br
                    public final Object a() {
                        return Boolean.valueOf(((com.google.android.libraries.navigation.internal.nv.l) this.f30758a.f30788a.a()).w());
                    }
                });
                if (dVarB != null) {
                    Trace.endSection();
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
        } catch (Throwable th3) {
            if (dVarB == null) {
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

    private final synchronized com.google.android.libraries.navigation.internal.no.e i() {
        com.google.android.libraries.navigation.internal.oj.t tVarC;
        he heVarH;
        di diVar;
        com.google.android.libraries.geo.mapcore.renderer.ax axVar;
        com.google.android.libraries.navigation.internal.pf.cb cbVar;
        com.google.android.libraries.navigation.internal.pf.bq bqVar;
        dq dqVar;
        com.google.android.libraries.navigation.internal.pl.y yVar;
        com.google.android.libraries.geo.mapcore.api.model.ax axVar2;
        com.google.android.libraries.navigation.internal.pl.x xVarA;
        com.google.android.libraries.navigation.internal.pz.al alVar;
        dy dyVar;
        dp dpVar;
        e eVar;
        bt btVar;
        bx bxVar;
        String str;
        gn gnVar;
        com.google.android.libraries.navigation.internal.pa.y yVar2;
        Context context;
        com.google.android.libraries.navigation.internal.aff.a aVar;
        com.google.android.libraries.navigation.internal.aff.a aVar2;
        com.google.android.libraries.geo.mapcore.api.model.m mVar;
        com.google.android.libraries.navigation.internal.pl.k kVar;
        com.google.android.libraries.navigation.internal.pm.e eVar2;
        com.google.android.libraries.navigation.internal.gb.f fVar;
        com.google.android.libraries.navigation.internal.kc.b bVar;
        com.google.android.libraries.navigation.internal.ir.e eVar3;
        com.google.android.libraries.navigation.internal.oq.s sVar;
        com.google.android.libraries.navigation.internal.ps.x xVar;
        com.google.android.libraries.navigation.internal.hi.d dVar;
        com.google.android.libraries.navigation.internal.qh.h hVar;
        com.google.android.libraries.navigation.internal.qj.a aVar3;
        com.google.android.libraries.navigation.internal.ze.bl blVar;
        com.google.android.libraries.navigation.internal.ze.bl blVar2;
        com.google.android.libraries.navigation.internal.qd.ce ceVar;
        com.google.android.libraries.navigation.internal.ps.cm cmVar;
        com.google.android.libraries.navigation.internal.pt.m mVar2;
        com.google.android.libraries.navigation.internal.np.r rVar;
        com.google.android.libraries.navigation.internal.dq.c cVar;
        boolean z6;
        boolean zI;
        fg fgVar;
        try {
            tVarC = c();
            ga gaVar = new ga(this);
            heVarH = h();
            cq cqVar = new cq(heVarH);
            diVar = new di(heVarH, cqVar, gaVar, this.C, this.f30801n.getDisplayMetrics().density, ((com.google.android.libraries.navigation.internal.nv.n) this.f30812y.a()).h() ? ag.f30308a : new cb(this.f30802o, this.f30800m, cqVar), this.f30810w, this.f30807t, this.ad);
            int i7 = c.f30481a;
            axVar = (com.google.android.libraries.geo.mapcore.renderer.ax) this.f30797j.a();
            axVar.f4570z = this.D;
            com.google.android.libraries.geo.mapcore.renderer.em emVar = axVar.f4557m;
            com.google.android.libraries.geo.mapcore.renderer.em emVar2 = axVar.f4558n;
            Resources resources = this.f30801n;
            float f7 = resources.getDisplayMetrics().density;
            com.google.android.libraries.navigation.internal.gb.f fVar2 = this.F;
            com.google.android.libraries.navigation.internal.qh.h hVar2 = this.f30800m;
            com.google.android.libraries.navigation.internal.ou.a aVar4 = this.al;
            cbVar = new com.google.android.libraries.navigation.internal.pf.cb(fVar2, resources, new com.google.android.libraries.navigation.internal.pm.b(emVar, f7, new Paint(), new Paint(), ((com.google.android.libraries.navigation.internal.nv.n) this.f30812y.a()).s()), new com.google.android.libraries.navigation.internal.ph.a(emVar, hVar2, aVar4, f7), new com.google.android.libraries.navigation.internal.ph.a(emVar2, hVar2, aVar4, f7), diVar, cqVar);
            com.google.android.libraries.navigation.internal.pa.y yVar3 = this.P;
            dh dhVar = diVar.f30584c;
            dg dgVar = diVar.f30585d;
            com.google.android.libraries.navigation.internal.gb.f fVar3 = this.F;
            com.google.android.libraries.navigation.internal.kc.b bVar2 = this.f30791d;
            com.google.android.libraries.navigation.internal.aff.a aVar5 = this.f30812y;
            gh ghVar = this.U;
            com.google.android.libraries.navigation.internal.ze.bl blVar3 = this.R;
            com.google.android.libraries.navigation.internal.ze.bl blVarA = ghVar.a();
            com.google.android.libraries.navigation.internal.aff.a aVar6 = new com.google.android.libraries.navigation.internal.aff.a() { // from class: com.google.android.libraries.navigation.internal.ow.fn
                @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
                public final Object a() {
                    return this.f30760a.f30795h.i(com.google.android.libraries.navigation.internal.hi.y.B, "");
                }
            };
            com.google.android.libraries.navigation.internal.my.a aVar7 = this.I;
            this.f30799l.f();
            bqVar = new com.google.android.libraries.navigation.internal.pf.bq(yVar3, dhVar, dgVar, cbVar, fVar3, bVar2, aVar5, blVarA, blVar3, cqVar, aVar6, aVar7, new com.google.android.libraries.navigation.internal.ql.f(this.H, this.G), this.f30807t, heVarH, this.f30795h.x(com.google.android.libraries.navigation.internal.hi.y.H, false), ((com.google.android.libraries.navigation.internal.nv.l) this.f30788a.a()).s());
            dqVar = new dq(bqVar);
            yVar = new com.google.android.libraries.navigation.internal.pl.y(axVar, this.ak, this.f30793f, tVarC, this.X, this.W, this.P, this.N, this.K, this.G, this.H, this.f30802o, this.S, this.V, this.Y, this.J, this.f30791d, this.f30799l.i(), diVar, this.f30789b, this.am, this.f30808u, this.f30803p, this.f30809v, false);
            axVar2 = new com.google.android.libraries.geo.mapcore.api.model.ax(this.f30808u);
            com.google.android.libraries.navigation.internal.aff.a aVar8 = this.A;
            String str2 = this.D;
            com.google.android.libraries.navigation.internal.pz.e eVar4 = com.google.android.libraries.navigation.internal.pz.e.f33099b;
            Object objA = aVar8.a();
            com.google.android.libraries.navigation.internal.acg.an anVar = com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_BASE;
            xVarA = yVar.a(anVar, com.google.android.libraries.navigation.internal.ps.ca.f32604g.z(((com.google.android.libraries.navigation.internal.nv.t) objA).a(str2, anVar), ((com.google.android.libraries.navigation.internal.nv.t) this.A.a()).b(this.D, ((com.google.android.libraries.navigation.internal.pz.b) eVar4.a(this.f30807t)).f33084a.B), ((com.google.android.libraries.navigation.internal.pz.b) eVar4.a(this.f30807t)).f33085b), this.f30801n, eVar4.a(this.f30807t), false);
            alVar = (com.google.android.libraries.navigation.internal.pz.al) this.f30798k.a();
            dyVar = new dy(this.f30801n, tVarC, alVar, axVar, bqVar, this.ac, this.W, this.f30808u, this.f30807t, com.google.android.libraries.navigation.internal.ya.bw.a(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.ow.fo
                @Override // com.google.android.libraries.navigation.internal.ya.br
                public final Object a() {
                    return Boolean.valueOf(((com.google.android.libraries.navigation.internal.nv.v) this.f30761a.f30789b.a()).g());
                }
            }), this.E, this.f30802o);
            ds dsVar = new ds();
            dl dlVar = new dl(yVar, this.W, dyVar, this.f30801n);
            dpVar = new dp(axVar, heVarH, this.C, this.f30810w, tVarC, this.f30794g, this.f30790c);
            eVar = new e(heVarH, dpVar, this.C, axVar, this.f30810w, tVarC, this.f30794g, this.f30792e, this.f30803p);
            bw bwVar = new bw();
            btVar = new bt(tVarC, this.f30801n.getDisplayMetrics().density, axVar, bwVar, this.T, this.R, this.Z);
            bxVar = new bx(this, axVar, bwVar, eVar, dpVar, diVar, heVarH, dlVar, dsVar);
            com.google.android.libraries.navigation.internal.pm.e eVar5 = new com.google.android.libraries.navigation.internal.pm.e(this.f30792e, tVarC, this.f30806s, this.I, this.f30811x, this.f30794g);
            this.ai = eVar5;
            eVar5.f32138a.f30016c.f29954b = new gb(tVarC, dyVar);
            str = this.D;
            gnVar = this.f30810w;
            yVar2 = this.P;
            context = this.f30792e;
            aVar = this.f30789b;
            aVar2 = this.A;
            mVar = new com.google.android.libraries.geo.mapcore.api.model.m();
            kVar = this.N;
            eVar2 = this.ai;
            com.google.android.libraries.navigation.internal.ya.ar.q(eVar2);
            fVar = this.F;
            bVar = this.f30791d;
            eVar3 = this.L;
            sVar = this.f30794g;
            xVar = this.f30793f;
            dVar = this.f30795h;
            hVar = this.f30800m;
            aVar3 = this.Q;
            blVar = this.R;
            blVar2 = this.f30802o;
            ceVar = this.W;
            cmVar = this.Y;
            mVar2 = new com.google.android.libraries.navigation.internal.pt.m(diVar);
            rVar = this.ab;
            cVar = this.M;
            com.google.android.libraries.navigation.internal.np.m mVar3 = this.f30799l;
            z6 = this.f30807t;
            com.google.android.libraries.navigation.internal.aff.a aVar9 = this.f30788a;
            zI = mVar3.i();
            fgVar = new fg(mVar3.a(), aVar9);
            this.f30788a.a();
        } catch (Throwable th) {
            throw th;
        }
        return new fi(str, bxVar, gnVar, axVar, yVar2, tVarC, alVar, context, aVar, aVar2, mVar, kVar, eVar2, btVar, dyVar, bqVar, yVar, axVar2, heVarH, diVar, dpVar, eVar, cbVar, fVar, bVar, eVar3, sVar, xVar, dVar, hVar, aVar3, blVar, blVar2, ceVar, cmVar, mVar2, dqVar, rVar, cVar, xVarA, null, zI, z6, fgVar);
    }

    @Override // com.google.android.libraries.navigation.internal.no.f
    public final com.google.android.libraries.navigation.internal.no.e a() {
        com.google.android.libraries.navigation.internal.no.e eVarI;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("PhoenixGoogleMapActivityEnvironment.getMap");
        try {
            synchronized (this) {
                try {
                    eVarI = this.ah;
                    if (eVarI == null) {
                        eVarI = i();
                        this.ah = eVarI;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
            return eVarI;
        } catch (Throwable th2) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.f
    public final com.google.android.libraries.navigation.internal.og.a b() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("PhoenixGoogleMapActivityEnvironment.getVectorMapGestureView");
        try {
            com.google.android.libraries.navigation.internal.og.a aVarG = g();
            if (dVarB != null) {
                Trace.endSection();
            }
            return aVarG;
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

    @Override // com.google.android.libraries.navigation.internal.no.f
    public final com.google.android.libraries.navigation.internal.oj.t c() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("PhoenixGoogleMapActivityEnvironment.getGmmCamera");
        try {
            com.google.android.libraries.navigation.internal.oj.t tVar = (com.google.android.libraries.navigation.internal.oj.t) this.af.a();
            if (dVarB != null) {
                Trace.endSection();
            }
            return tVar;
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

    @Override // com.google.android.libraries.navigation.internal.no.f
    public final synchronized com.google.android.libraries.navigation.internal.ok.f d() {
        com.google.android.libraries.navigation.internal.pm.e eVar;
        a();
        eVar = this.ai;
        com.google.android.libraries.navigation.internal.ya.ar.q(eVar);
        return eVar;
    }

    @Override // com.google.android.libraries.navigation.internal.no.f
    public final com.google.android.libraries.geo.mapcore.renderer.bg e() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("PhoenixGoogleMapActivityEnvironment.getGLView");
        try {
            com.google.android.libraries.geo.mapcore.renderer.bg bgVar = (com.google.android.libraries.geo.mapcore.renderer.bg) this.ae.a();
            if (dVarB != null) {
                Trace.endSection();
            }
            return bgVar;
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

    public final synchronized com.google.android.libraries.navigation.internal.nu.y f() {
        com.google.android.libraries.navigation.internal.nu.y yVarS;
        yVarS = a().S();
        com.google.android.libraries.navigation.internal.ya.ar.q(yVarS);
        return yVarS;
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [com.google.android.libraries.navigation.internal.oj.a, com.google.android.libraries.navigation.internal.ok.f] */
    public final synchronized com.google.android.libraries.navigation.internal.og.a g() {
        com.google.android.libraries.navigation.internal.ov.j jVar;
        com.google.android.libraries.navigation.internal.ov.j kVar;
        try {
            com.google.android.libraries.navigation.internal.og.a aVar = this.aj;
            if (aVar != null) {
                return aVar;
            }
            a();
            com.google.android.libraries.geo.mapcore.renderer.bg bgVarE = e();
            com.google.android.libraries.navigation.internal.ov.g gVar = this.aa;
            if (gVar == null || (jVar = gVar.f30235a) == null) {
                jVar = null;
            }
            if (jVar == null) {
                kVar = new com.google.android.libraries.navigation.internal.pm.k(this.G, this.L, (com.google.android.libraries.navigation.internal.pm.e) d(), this.f30801n.getDisplayMetrics().density);
            } else {
                kVar = jVar;
            }
            com.google.android.libraries.navigation.internal.oj.t tVarC = c();
            com.google.android.libraries.navigation.internal.nu.y yVarF = f();
            com.google.android.libraries.navigation.internal.ya.ar.q(yVarF);
            com.google.android.libraries.navigation.internal.pm.j jVar2 = new com.google.android.libraries.navigation.internal.pm.j(bgVarE, tVarC, yVarF, kVar, this.N);
            com.google.android.libraries.navigation.internal.ov.g gVar2 = this.aa;
            if (gVar2 == null || gVar2.f30235a != null) {
                tVarC.f30017d = null;
            } else {
                tVarC.f30017d = d();
            }
            com.google.android.libraries.navigation.internal.ov.g gVar3 = this.aa;
            jVar2.f32164c = gVar3 != null ? gVar3.f30236b : new com.google.android.libraries.navigation.internal.ov.a();
            kVar.p(jVar2);
            bgVarE.setGestureController$ar$class_merging(new fu(jVar2));
            this.aj = jVar2;
            return jVar2;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final he h() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("PhoenixGoogleMapActivityEnvironment.getStylesImpl");
        try {
            he heVar = (he) this.ag.a();
            if (dVarB != null) {
                Trace.endSection();
            }
            return heVar;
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
