package com.google.android.libraries.navigation.internal.pc;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.libraries.geo.mapcore.api.model.ba;
import com.google.android.libraries.navigation.internal.ow.gi;
import com.google.android.libraries.navigation.internal.ow.gn;
import com.google.android.libraries.navigation.internal.ps.cm;
import com.google.android.libraries.navigation.internal.qd.ce;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class s implements com.google.android.libraries.navigation.internal.ael.f {
    private final com.google.android.libraries.navigation.internal.aff.a A;
    private final com.google.android.libraries.navigation.internal.aff.a B;
    private final com.google.android.libraries.navigation.internal.aff.a C;
    private final com.google.android.libraries.navigation.internal.aff.a D;
    private final com.google.android.libraries.navigation.internal.aff.a E;
    private final com.google.android.libraries.navigation.internal.aff.a F;
    private final com.google.android.libraries.navigation.internal.aff.a G;
    private final com.google.android.libraries.navigation.internal.aff.a H;
    private final com.google.android.libraries.navigation.internal.aff.a I;
    private final com.google.android.libraries.navigation.internal.aff.a J;
    private final com.google.android.libraries.navigation.internal.aff.a K;
    private final com.google.android.libraries.navigation.internal.aff.a L;
    private final com.google.android.libraries.navigation.internal.aff.a M;
    private final com.google.android.libraries.navigation.internal.aff.a N;
    private final com.google.android.libraries.navigation.internal.aff.a O;
    private final com.google.android.libraries.navigation.internal.aff.a P;
    private final com.google.android.libraries.navigation.internal.aff.a Q;
    private final com.google.android.libraries.navigation.internal.aff.a R;
    private final com.google.android.libraries.navigation.internal.aff.a S;
    private final com.google.android.libraries.navigation.internal.aff.a T;
    private final com.google.android.libraries.navigation.internal.aff.a U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31205h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31206i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31207j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31208k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31209l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31210m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31211n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31212o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31213p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31214q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31215r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31216s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31217t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31218u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31219v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31220w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31221x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31222y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31223z;

    public s(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4, com.google.android.libraries.navigation.internal.aff.a aVar5, com.google.android.libraries.navigation.internal.aff.a aVar6, com.google.android.libraries.navigation.internal.aff.a aVar7, com.google.android.libraries.navigation.internal.aff.a aVar8, com.google.android.libraries.navigation.internal.aff.a aVar9, com.google.android.libraries.navigation.internal.aff.a aVar10, com.google.android.libraries.navigation.internal.aff.a aVar11, com.google.android.libraries.navigation.internal.aff.a aVar12, com.google.android.libraries.navigation.internal.aff.a aVar13, com.google.android.libraries.navigation.internal.aff.a aVar14, com.google.android.libraries.navigation.internal.aff.a aVar15, com.google.android.libraries.navigation.internal.aff.a aVar16, com.google.android.libraries.navigation.internal.aff.a aVar17, com.google.android.libraries.navigation.internal.aff.a aVar18, com.google.android.libraries.navigation.internal.aff.a aVar19, com.google.android.libraries.navigation.internal.aff.a aVar20, com.google.android.libraries.navigation.internal.aff.a aVar21, com.google.android.libraries.navigation.internal.aff.a aVar22, com.google.android.libraries.navigation.internal.aff.a aVar23, com.google.android.libraries.navigation.internal.aff.a aVar24, com.google.android.libraries.navigation.internal.aff.a aVar25, com.google.android.libraries.navigation.internal.aff.a aVar26, com.google.android.libraries.navigation.internal.aff.a aVar27, com.google.android.libraries.navigation.internal.aff.a aVar28, com.google.android.libraries.navigation.internal.aff.a aVar29, com.google.android.libraries.navigation.internal.aff.a aVar30, com.google.android.libraries.navigation.internal.aff.a aVar31, com.google.android.libraries.navigation.internal.aff.a aVar32, com.google.android.libraries.navigation.internal.aff.a aVar33, com.google.android.libraries.navigation.internal.aff.a aVar34, com.google.android.libraries.navigation.internal.aff.a aVar35, com.google.android.libraries.navigation.internal.aff.a aVar36, com.google.android.libraries.navigation.internal.aff.a aVar37, com.google.android.libraries.navigation.internal.aff.a aVar38, com.google.android.libraries.navigation.internal.aff.a aVar39, com.google.android.libraries.navigation.internal.aff.a aVar40, com.google.android.libraries.navigation.internal.aff.a aVar41, com.google.android.libraries.navigation.internal.aff.a aVar42, com.google.android.libraries.navigation.internal.aff.a aVar43, com.google.android.libraries.navigation.internal.aff.a aVar44, com.google.android.libraries.navigation.internal.aff.a aVar45, com.google.android.libraries.navigation.internal.aff.a aVar46, com.google.android.libraries.navigation.internal.aff.a aVar47) {
        this.f31198a = aVar;
        this.f31199b = aVar2;
        this.f31200c = aVar3;
        this.f31201d = aVar4;
        this.f31202e = aVar5;
        this.f31203f = aVar6;
        this.f31204g = aVar7;
        this.f31205h = aVar8;
        this.f31206i = aVar9;
        this.f31207j = aVar10;
        this.f31208k = aVar11;
        this.f31209l = aVar12;
        this.f31210m = aVar13;
        this.f31211n = aVar14;
        this.f31212o = aVar15;
        this.f31213p = aVar16;
        this.f31214q = aVar17;
        this.f31215r = aVar18;
        this.f31216s = aVar19;
        this.f31217t = aVar20;
        this.f31218u = aVar21;
        this.f31219v = aVar22;
        this.f31220w = aVar23;
        this.f31221x = aVar24;
        this.f31222y = aVar25;
        this.f31223z = aVar26;
        this.A = aVar27;
        this.B = aVar28;
        this.C = aVar29;
        this.D = aVar30;
        this.E = aVar31;
        this.F = aVar32;
        this.G = aVar33;
        this.H = aVar34;
        this.I = aVar35;
        this.J = aVar36;
        this.K = aVar37;
        this.L = aVar38;
        this.M = aVar39;
        this.N = aVar40;
        this.O = aVar41;
        this.P = aVar42;
        this.Q = aVar43;
        this.R = aVar44;
        this.S = aVar45;
        this.T = aVar46;
        this.U = aVar47;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        com.google.android.libraries.navigation.internal.ps.x xVar = (com.google.android.libraries.navigation.internal.ps.x) this.f31198a.a();
        com.google.android.libraries.navigation.internal.np.m mVar = (com.google.android.libraries.navigation.internal.np.m) ((com.google.android.libraries.navigation.internal.ael.g) this.f31199b).f18183a;
        Context context = (Context) ((com.google.android.libraries.navigation.internal.ael.g) this.f31200c).f18183a;
        com.google.android.libraries.navigation.internal.oy.b bVar = (com.google.android.libraries.navigation.internal.oy.b) this.f31201d.a();
        com.google.android.libraries.navigation.internal.aei.a aVarC = com.google.android.libraries.navigation.internal.ael.e.c(this.f31202e);
        gn gnVar = (gn) this.f31203f.a();
        com.google.android.libraries.navigation.internal.aei.a aVarC2 = com.google.android.libraries.navigation.internal.ael.e.c(this.f31204g);
        com.google.android.libraries.navigation.internal.aei.a aVarC3 = com.google.android.libraries.navigation.internal.ael.e.c(this.f31205h);
        com.google.android.libraries.navigation.internal.pl.k kVar = (com.google.android.libraries.navigation.internal.pl.k) this.f31206i.a();
        Context context2 = (Context) this.f31207j.a();
        com.google.android.libraries.navigation.internal.gb.f fVar = (com.google.android.libraries.navigation.internal.gb.f) this.f31208k.a();
        com.google.android.libraries.navigation.internal.kc.b bVar2 = (com.google.android.libraries.navigation.internal.kc.b) this.f31209l.a();
        com.google.android.libraries.navigation.internal.nv.p pVar = (com.google.android.libraries.navigation.internal.nv.p) this.f31210m.a();
        com.google.android.libraries.navigation.internal.ou.c cVar = (com.google.android.libraries.navigation.internal.ou.c) this.f31211n.a();
        com.google.android.libraries.navigation.internal.mb.b bVar3 = (com.google.android.libraries.navigation.internal.mb.b) this.f31212o.a();
        com.google.android.libraries.navigation.internal.ih.e eVar = (com.google.android.libraries.navigation.internal.ih.e) this.f31213p.a();
        com.google.android.libraries.navigation.internal.my.a aVar = (com.google.android.libraries.navigation.internal.my.a) this.f31214q.a();
        com.google.android.libraries.navigation.internal.oq.s sVar = (com.google.android.libraries.navigation.internal.oq.s) this.f31215r.a();
        com.google.android.libraries.navigation.internal.ir.e eVar2 = (com.google.android.libraries.navigation.internal.ir.e) this.f31216s.a();
        com.google.android.libraries.navigation.internal.jx.c cVar2 = (com.google.android.libraries.navigation.internal.jx.c) this.f31217t.a();
        com.google.android.libraries.navigation.internal.pn.d dVar = (com.google.android.libraries.navigation.internal.pn.d) this.f31218u.a();
        com.google.android.libraries.navigation.internal.hi.d dVar2 = (com.google.android.libraries.navigation.internal.hi.d) this.f31219v.a();
        com.google.android.libraries.navigation.internal.dq.c cVar3 = (com.google.android.libraries.navigation.internal.dq.c) this.f31220w.a();
        com.google.android.libraries.navigation.internal.qh.h hVar = (com.google.android.libraries.navigation.internal.qh.h) this.f31221x.a();
        com.google.android.libraries.navigation.internal.ou.a aVar2 = (com.google.android.libraries.navigation.internal.ou.a) this.f31222y.a();
        com.google.android.libraries.navigation.internal.qj.a aVar3 = (com.google.android.libraries.navigation.internal.qj.a) this.f31223z.a();
        com.google.android.libraries.navigation.internal.hl.v vVar = (com.google.android.libraries.navigation.internal.hl.v) this.A.a();
        bl blVarA = ((com.google.android.libraries.navigation.internal.mz.h) this.B).a();
        bl blVarA2 = ((com.google.android.libraries.navigation.internal.mz.b) this.C).a();
        bl blVarA3 = ((com.google.android.libraries.navigation.internal.ip.ac) this.D).a();
        Executor executorA = ((com.google.android.libraries.navigation.internal.ip.n) this.E).a();
        bl blVarB = com.google.android.libraries.navigation.internal.ip.q.b();
        ce ceVar = (ce) this.G.a();
        com.google.android.libraries.navigation.internal.oo.e eVar3 = (com.google.android.libraries.navigation.internal.oo.e) this.H.a();
        com.google.android.libraries.navigation.internal.ya.an anVar = (com.google.android.libraries.navigation.internal.ya.an) ((com.google.android.libraries.navigation.internal.ael.g) this.I).f18183a;
        com.google.android.libraries.navigation.internal.ov.l lVar = (com.google.android.libraries.navigation.internal.ov.l) this.J.a();
        cm cmVar = (cm) this.K.a();
        br brVar = (br) this.L.a();
        com.google.android.libraries.navigation.internal.np.r rVar = (com.google.android.libraries.navigation.internal.np.r) this.M.a();
        com.google.android.libraries.navigation.internal.qb.a aVar4 = (com.google.android.libraries.navigation.internal.qb.a) this.N.a();
        com.google.android.libraries.navigation.internal.ql.c cVar4 = (com.google.android.libraries.navigation.internal.ql.c) this.O.a();
        ba baVar = (ba) this.P.a();
        boolean zBooleanValue = ((Boolean) ((com.google.android.libraries.navigation.internal.ael.g) this.Q).f18183a).booleanValue();
        com.google.android.libraries.navigation.internal.acg.an anVar2 = (com.google.android.libraries.navigation.internal.acg.an) ((com.google.android.libraries.navigation.internal.ael.g) this.R).f18183a;
        com.google.android.libraries.navigation.internal.ya.an anVar3 = (com.google.android.libraries.navigation.internal.ya.an) ((com.google.android.libraries.navigation.internal.ael.g) this.S).f18183a;
        com.google.android.libraries.navigation.internal.ya.an anVar4 = (com.google.android.libraries.navigation.internal.ya.an) ((com.google.android.libraries.navigation.internal.ael.g) this.T).f18183a;
        com.google.android.libraries.navigation.internal.ov.g gVar = new com.google.android.libraries.navigation.internal.ov.g((com.google.android.libraries.navigation.internal.ov.j) anVar.f(), lVar);
        String str = (String) anVar3.e("");
        Integer num = (Integer) anVar4.f();
        Resources resources = context.getResources();
        com.google.android.libraries.navigation.internal.pa.y yVar = (com.google.android.libraries.navigation.internal.pa.y) bVar;
        pVar.b();
        resources.getClass();
        xVar.getClass();
        mVar.getClass();
        yVar.getClass();
        anVar2.getClass();
        aVarC.getClass();
        gnVar.getClass();
        aVarC2.getClass();
        aVarC3.getClass();
        kVar.getClass();
        context2.getClass();
        fVar.getClass();
        bVar2.getClass();
        cVar.getClass();
        bVar3.getClass();
        eVar.getClass();
        aVar.getClass();
        sVar.getClass();
        eVar2.getClass();
        cVar2.getClass();
        dVar.getClass();
        dVar2.getClass();
        cVar3.getClass();
        hVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        vVar.getClass();
        ceVar.getClass();
        eVar3.getClass();
        cmVar.getClass();
        brVar.getClass();
        aVar4.getClass();
        cVar4.getClass();
        baVar.getClass();
        return new gi(str, num, resources, xVar, mVar, context, yVar, anVar2, aVarC, gnVar, aVarC2, aVarC3, kVar, context2, fVar, bVar2, pVar, cVar, bVar3, eVar, aVar, sVar, eVar2, cVar2, dVar, dVar2, cVar3, hVar, aVar2, aVar3, vVar, blVarA, blVarA2, blVarA3, executorA, blVarB, ceVar, eVar3, cmVar, gVar, brVar, rVar, aVar4, cVar4, baVar, zBooleanValue);
    }
}
