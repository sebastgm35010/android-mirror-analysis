package com.google.android.libraries.navigation.internal.br;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import com.google.android.libraries.geo.mapcore.api.model.au;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.eq;
import com.google.android.libraries.navigation.internal.ace.gh;
import com.google.android.libraries.navigation.internal.ace.gi;
import com.google.android.libraries.navigation.internal.ace.jn;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.aef.mf;
import com.google.android.libraries.navigation.internal.bs.av;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.bg;
import com.google.android.libraries.navigation.internal.bs.bh;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.bs.bs;
import com.google.android.libraries.navigation.internal.cs.ay;
import com.google.android.libraries.navigation.internal.cs.ba;
import com.google.android.libraries.navigation.internal.cs.bb;
import com.google.android.libraries.navigation.internal.cs.bc;
import com.google.android.libraries.navigation.internal.cs.bm;
import com.google.android.libraries.navigation.internal.ow.di;
import com.google.android.libraries.navigation.internal.ps.aw;
import com.google.android.libraries.navigation.internal.pt.ax;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yc.lw;
import com.google.android.libraries.navigation.internal.yc.nj;
import com.google.android.libraries.navigation.internal.yc.nk;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class g {
    private final com.google.android.libraries.navigation.internal.no.e A;
    private final Resources B;
    private final com.google.android.libraries.navigation.internal.oq.s C;
    private final com.google.android.libraries.navigation.internal.cz.b D;
    private final com.google.android.libraries.navigation.internal.pt.al E;
    private final boolean F;
    private final List G;
    private final Rect H;
    private final Set I;
    private final Context J;
    private ba K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bc f20813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f20814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f20815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f20816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f20817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f20818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f20819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.cs.at f20820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final er f20821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ay f20822j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ez f20823k = lw.f40155b;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map f20824l = new HashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Map f20825m = new HashMap();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final er f20826n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private er f20827o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ct.e f20828p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ct.d f20829q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ax f20830r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private er f20831s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private bb f20832t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f20833u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f20834v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f20835w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f20836x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final boolean f20837y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final boolean f20838z;

    /* JADX WARN: Code duplicated, block: B:106:0x010c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:17:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:18:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:20:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:24:0x0104  */
    /* JADX WARN: Code duplicated, block: B:53:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:65:0x01e8  */
    public g(com.google.android.libraries.navigation.internal.oq.s sVar, List list, Resources resources, bn bnVar, com.google.android.libraries.navigation.internal.no.e eVar, t tVar, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, Rect rect, com.google.android.libraries.navigation.internal.tw.g gVar, ay ayVar, boolean z12, bc bcVar, boolean z13, com.google.android.libraries.navigation.internal.gk.d dVar, Context context, com.google.android.libraries.navigation.internal.ny.h hVar, com.google.android.libraries.navigation.internal.pt.al alVar, com.google.android.libraries.navigation.internal.cz.b bVar, boolean z14) {
        com.google.android.libraries.geo.mapcore.api.model.ak akVar;
        u uVar;
        em emVar;
        bs bsVarC;
        ba baVar;
        int i7 = er.f39868d;
        er erVar = lr.f40142a;
        this.f20827o = erVar;
        this.f20831s = erVar;
        this.f20832t = bb.SHOW_ALTERNATES_ONLY;
        this.I = new HashSet();
        this.f20816d = new Object();
        this.C = sVar;
        this.B = resources;
        this.f20836x = z6;
        this.f20834v = z7;
        this.f20837y = z8;
        this.f20833u = z9;
        this.A = eVar;
        this.f20822j = ayVar;
        this.G = list;
        this.H = rect;
        this.f20838z = z12;
        this.f20813a = bcVar;
        this.f20815c = tVar;
        this.E = alVar;
        this.D = null;
        this.F = z14;
        em emVar2 = new em();
        av avVar = null;
        for (int i8 = 0; i8 < list.size(); i8++) {
            av avVar2 = (av) list.get(i8);
            bd bdVarA = avVar2.a();
            if (Objects.equals(bdVarA.f20980h, com.google.android.libraries.navigation.internal.acv.al.TRANSIT)) {
                com.google.android.libraries.navigation.internal.aef.aq aqVar = dVar.z().f16394h;
                int iA = com.google.android.libraries.navigation.internal.aef.ap.a((aqVar == null ? com.google.android.libraries.navigation.internal.aef.aq.f16382a : aqVar).f16384b);
                if ((iA == 0 ? com.google.android.libraries.navigation.internal.aef.ap.f16377a : iA) != com.google.android.libraries.navigation.internal.aef.ap.f16379c) {
                    if (bdVarA.f20980h.equals(com.google.android.libraries.navigation.internal.acv.al.BIKESHARING)) {
                        baVar = new ba(bdVarA, bdVarA.f20983k);
                    } else {
                        au auVarE = avVar2.b().e();
                        baVar = new ba(bdVarA, (auVarE == null ? bdVarA.C() : auVarE).c());
                    }
                    emVar2.h(new f(baVar, i8));
                    this.f20824l.put(baVar, Integer.valueOf(baVar.f21973d.j()));
                    this.f20825m.put(baVar, Integer.valueOf(baVar.f21973d.i()));
                    if (avVar2.d()) {
                        this.I.add(baVar);
                        this.K = baVar;
                        avVar = avVar2;
                    }
                }
            } else {
                if (bdVarA.f20980h.equals(com.google.android.libraries.navigation.internal.acv.al.BIKESHARING)) {
                    baVar = new ba(bdVarA, bdVarA.f20983k);
                } else {
                    au auVarE2 = avVar2.b().e();
                    baVar = new ba(bdVarA, (auVarE2 == null ? bdVarA.C() : auVarE2).c());
                }
                emVar2.h(new f(baVar, i8));
                this.f20824l.put(baVar, Integer.valueOf(baVar.f21973d.j()));
                this.f20825m.put(baVar, Integer.valueOf(baVar.f21973d.i()));
                if (avVar2.d()) {
                    this.I.add(baVar);
                    this.K = baVar;
                    avVar = avVar2;
                }
            }
        }
        this.f20821i = emVar2.g();
        int i9 = -1;
        int i10 = bnVar != null ? bnVar.f21041i : -1;
        if (avVar == null || !z10) {
            i9 = -1;
            this.f20826n = lr.f40142a;
        } else if (!com.google.android.libraries.navigation.internal.cs.as.f21950c.contains(avVar.a().f20980h) || i10 < 0) {
            i9 = -1;
            this.f20826n = lr.f40142a;
        } else {
            bd bdVarA2 = avVar.a();
            bg bgVarB = avVar.b();
            em emVar3 = new em();
            while (true) {
                if (i10 >= bdVarA2.m()) {
                    emVar = emVar3;
                    bsVarC = null;
                    break;
                }
                bn bnVarV = bdVarA2.v(i10);
                int i11 = i10 + 1;
                if (com.google.android.libraries.navigation.internal.cs.as.c(bnVarV)) {
                    emVar = emVar3;
                    emVar.h(new com.google.android.libraries.navigation.internal.cs.as(bdVarA2, bgVarB, bnVarV, rect, com.google.android.libraries.navigation.internal.tw.a.c(gVar, bnVarV), true, dVar, hVar));
                    bsVarC = bnVarV.c();
                    i10 = i11;
                    break;
                }
                i10 = i11;
            }
            if (bsVarC != null && bsVarC.f21077e && i10 < bdVarA2.m()) {
                bn bnVarV2 = bdVarA2.v(i10);
                if (com.google.android.libraries.navigation.internal.cs.as.c(bnVarV2)) {
                    emVar.h(new com.google.android.libraries.navigation.internal.cs.as(bdVarA2, bgVarB, bnVarV2, rect, com.google.android.libraries.navigation.internal.tw.a.c(gVar, bnVarV2), false, dVar, hVar));
                }
            }
            this.f20826n = emVar.g();
        }
        this.f20828p = null;
        this.f20829q = null;
        if (!z13 || bnVar == null) {
            this.f20817e = null;
        } else {
            mf mfVarT = dVar.T();
            boolean z15 = mfVarT != null ? mfVarT.J : false;
            com.google.android.libraries.navigation.internal.nu.y yVarS = eVar.S();
            int i12 = u.f20862f;
            if (z15 && bnVar.M == null) {
                uVar = null;
            } else {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        av avVar3 = (av) it.next();
                        if (avVar3.d()) {
                            bg bgVarB2 = avVar3.b();
                            int iA2 = bgVarB2.a(bnVar);
                            if (iA2 == i9) {
                                break;
                            }
                            com.google.android.libraries.geo.mapcore.api.model.z zVarJ = bgVarB2.d().j(iA2);
                            com.google.android.libraries.geo.mapcore.api.model.d dVar2 = new com.google.android.libraries.geo.mapcore.api.model.d(com.google.android.libraries.geo.mapcore.api.model.ap.h(zVarJ, (int) (zVarJ.e() * 18.0d)));
                            int iE = bgVarB2.d().e();
                            long[] jArr = new long[iE];
                            for (int i13 = 0; i13 < iE; i13++) {
                                jArr[i13] = i13;
                            }
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            dVar2.b(bgVarB2.d(), jArr, arrayList, arrayList2);
                            if (!arrayList.isEmpty()) {
                                if (arrayList.size() == 1) {
                                    akVar = (com.google.android.libraries.geo.mapcore.api.model.ak) arrayList.get(0);
                                    break;
                                }
                                int i14 = 0;
                                loop4: while (true) {
                                    if (i14 < arrayList2.size()) {
                                        long[] jArr2 = (long[]) arrayList2.get(i14);
                                        int i15 = 0;
                                        while (true) {
                                            if (i15 >= jArr2.length) {
                                                i14++;
                                            } else {
                                                if (jArr2[i15] == iA2) {
                                                    akVar = (com.google.android.libraries.geo.mapcore.api.model.ak) arrayList.get(i14);
                                                    break;
                                                }
                                                i15++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    akVar = null;
                    break;
                }
                if (akVar == null) {
                    uVar = null;
                } else {
                    uVar = new u(yVarS, akVar.p(), z15);
                }
            }
            this.f20817e = uVar;
        }
        this.f20818f = null;
        this.f20835w = 0;
        this.J = context;
        this.f20820h = new com.google.android.libraries.navigation.internal.cs.at(eVar.V(), resources, z12);
        u uVar2 = this.f20817e;
        if (uVar2 != null) {
            uVar2.f20866a.d().at(uVar2.f20869d);
            uVar2.f20866a.d().at(uVar2.f20870e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x02c1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a() {
        int i7;
        er erVarG;
        int iIntValue;
        int i8;
        Object avVar;
        int i9;
        ba baVar;
        ax avVar2;
        synchronized (this.f20816d) {
            try {
                if (this.f20819g) {
                    com.google.android.libraries.navigation.internal.ct.e eVar = this.f20828p;
                    int i10 = 0;
                    if (eVar != null && this.f20829q != null) {
                        com.google.android.libraries.navigation.internal.nu.an anVar = eVar.f22125c;
                        com.google.android.libraries.navigation.internal.nu.an anVar2 = eVar.f22124b;
                        com.google.android.libraries.navigation.internal.nw.h hVarA = this.A.a();
                        com.google.android.libraries.navigation.internal.ct.f fVar = this.f20828p.f22123a;
                        com.google.android.libraries.geo.mapcore.api.model.z zVar = ((com.google.android.libraries.navigation.internal.ct.a) fVar).f22113a;
                        float f7 = ((com.google.android.libraries.navigation.internal.ct.a) fVar).f22114b;
                        gh ghVar = (gh) gi.f12135a.q();
                        er erVarF = com.google.android.libraries.navigation.internal.nw.h.f(zVar, 256, f7);
                        com.google.android.libraries.geo.mapcore.api.model.ak akVarL = com.google.android.libraries.geo.mapcore.api.model.ak.l(erVarF);
                        int iE = akVarL.e();
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((iE + iE) * 4);
                        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                        IntBuffer intBufferAsIntBuffer = byteBufferAllocate.asIntBuffer();
                        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = new com.google.android.libraries.geo.mapcore.api.model.z();
                        for (int i11 = 0; i11 < akVarL.e(); i11++) {
                            akVarL.t(i11, zVar2);
                            intBufferAsIntBuffer.put(zVar2.p());
                            intBufferAsIntBuffer.put(zVar2.r());
                        }
                        com.google.android.libraries.navigation.internal.adh.x xVarT = com.google.android.libraries.navigation.internal.adh.x.t(byteBufferAllocate.array());
                        if (!ghVar.f15117b.G()) {
                            ghVar.x();
                        }
                        bi biVar = ghVar.f15117b;
                        gi giVar = (gi) biVar;
                        giVar.f12137b |= 1;
                        giVar.f12138c = xVarT;
                        int i12 = ((lr) erVarF).f40144c;
                        if (!biVar.G()) {
                            ghVar.x();
                        }
                        bi biVar2 = ghVar.f15117b;
                        gi giVar2 = (gi) biVar2;
                        giVar2.f12137b |= 2;
                        giVar2.f12141f = i12;
                        if (!biVar2.G()) {
                            ghVar.x();
                        }
                        gi.d((gi) ghVar.f15117b);
                        ghVar.e(0);
                        ghVar.e(257);
                        com.google.android.libraries.navigation.internal.ace.an anVar3 = (com.google.android.libraries.navigation.internal.ace.an) com.google.android.libraries.navigation.internal.ace.ao.f11484a.q();
                        if (!anVar3.f15117b.G()) {
                            anVar3.x();
                        }
                        com.google.android.libraries.navigation.internal.ace.ao aoVar = (com.google.android.libraries.navigation.internal.ace.ao) anVar3.f15117b;
                        gi giVar3 = (gi) ghVar.v();
                        giVar3.getClass();
                        aoVar.f11487c = giVar3;
                        aoVar.f11486b |= 1;
                        if (!anVar3.f15117b.G()) {
                            anVar3.x();
                        }
                        com.google.android.libraries.navigation.internal.ace.ao aoVar2 = (com.google.android.libraries.navigation.internal.ace.ao) anVar3.f15117b;
                        aoVar2.f11486b |= 4;
                        aoVar2.f11489e = true;
                        eq eqVar = ((com.google.android.libraries.navigation.internal.ow.bb) anVar).f30392b;
                        if (eqVar != null) {
                            anVar3.E(com.google.android.libraries.navigation.internal.ace.er.f11940b, eqVar);
                        }
                        if (!anVar3.f15117b.G()) {
                            anVar3.x();
                        }
                        bi biVar3 = anVar3.f15117b;
                        com.google.android.libraries.navigation.internal.ace.ao aoVar3 = (com.google.android.libraries.navigation.internal.ace.ao) biVar3;
                        aoVar3.f11486b |= 512;
                        aoVar3.f11495k = 0;
                        if (!biVar3.G()) {
                            anVar3.x();
                        }
                        com.google.android.libraries.navigation.internal.ace.ao aoVar4 = (com.google.android.libraries.navigation.internal.ace.ao) anVar3.f15117b;
                        aoVar4.f11486b |= 1024;
                        aoVar4.f11496l = 0;
                        anVar3.E(aw.f32475b, com.google.android.libraries.navigation.internal.nw.h.b(1));
                        com.google.android.libraries.navigation.internal.nu.a aVar = hVarA.f29668a;
                        com.google.android.libraries.navigation.internal.ace.ao aoVar5 = (com.google.android.libraries.navigation.internal.ace.ao) anVar3.v();
                        jn jnVar = jn.WORLD_ENCODING_LAT_LNG_E7;
                        com.google.android.libraries.navigation.internal.nu.k kVarA = aVar.a(aoVar5, jnVar);
                        com.google.android.libraries.navigation.internal.nw.h hVarA2 = this.A.a();
                        com.google.android.libraries.geo.mapcore.api.model.z zVar3 = ((com.google.android.libraries.navigation.internal.ct.a) this.f20828p.f22123a).f22113a;
                        this.f20831s = er.r(hVarA2.c(zVar3.b(), zVar3.d(), 16, 26.0f, false, anVar2, false, true, 2), kVarA);
                        com.google.android.libraries.navigation.internal.ct.d dVar = this.f20829q;
                        if (dVar == null) {
                            avVar2 = null;
                        } else if (this.F) {
                            com.google.android.libraries.navigation.internal.ny.e eVar2 = (com.google.android.libraries.navigation.internal.ny.e) dVar.c(this.J, com.google.android.libraries.navigation.internal.nt.c.f(dVar.f22120f, dVar.f22117c.b(), new com.google.android.libraries.navigation.internal.ny.b()), dVar.f22117c.b(), dVar.f22118d.b(), dVar.f22119e.b());
                            com.google.android.libraries.navigation.internal.cz.a aVar2 = new com.google.android.libraries.navigation.internal.cz.a() { // from class: com.google.android.libraries.navigation.internal.br.b
                            };
                            com.google.android.libraries.navigation.internal.pt.r rVarA = dVar.a();
                            com.google.android.libraries.navigation.internal.pt.aj ajVarJ = com.google.android.libraries.navigation.internal.pt.ak.j();
                            ajVarJ.d(eVar2);
                            ((com.google.android.libraries.navigation.internal.pt.c) ajVarJ).f32860a = rVarA;
                            ((com.google.android.libraries.navigation.internal.pt.c) ajVarJ).f32861b = ((com.google.android.libraries.navigation.internal.ct.a) dVar.f22116b).f22113a;
                            ajVarJ.e(com.google.android.libraries.navigation.internal.ct.d.b());
                            ajVarJ.h(com.google.android.libraries.navigation.internal.pt.af.END_OF_RANGE);
                            ajVarJ.g(com.google.android.libraries.navigation.internal.ct.d.f22115a);
                            com.google.android.libraries.navigation.internal.pt.ak akVarI = ajVarJ.i();
                            com.google.android.libraries.navigation.internal.pt.al alVar = this.E;
                            com.google.android.libraries.navigation.internal.ya.ar.q(alVar);
                            com.google.android.libraries.navigation.internal.ya.ar.q(null);
                            avVar2 = new com.google.android.libraries.navigation.internal.pt.aw(alVar, akVarI, null, aVar2);
                        } else {
                            ed edVar = (ed) dVar.c(this.J, com.google.android.libraries.navigation.internal.nt.c.g(dVar.f22117c.a()), dVar.f22117c.a(), dVar.f22118d.a(), dVar.f22119e.a());
                            com.google.android.libraries.navigation.internal.nu.ag agVarT = this.A.T();
                            com.google.android.libraries.navigation.internal.ya.ar.q(edVar);
                            com.google.android.libraries.navigation.internal.ow.ab abVarL = ((di) agVarT).l(edVar, jnVar);
                            abVarL.o(new e(dVar, this.C));
                            com.google.android.libraries.navigation.internal.pt.r rVarA2 = dVar.a();
                            com.google.android.libraries.navigation.internal.pt.f fVarG = com.google.android.libraries.navigation.internal.pt.g.g();
                            fVarG.b(abVarL);
                            ((com.google.android.libraries.navigation.internal.pt.a) fVarG).f32783a = rVarA2;
                            fVarG.e(com.google.android.libraries.navigation.internal.pt.af.END_OF_RANGE);
                            fVarG.d(com.google.android.libraries.navigation.internal.ct.d.f22115a);
                            avVar2 = new com.google.android.libraries.navigation.internal.pt.av(this.A.b(), fVarG.f());
                        }
                        this.f20830r = avVar2;
                        if (!this.f20831s.isEmpty() && this.f20830r != null) {
                            er erVar = this.f20831s;
                            int i13 = ((lr) erVar).f40144c;
                            for (int i14 = 0; i14 < i13; i14++) {
                                this.A.R().e((com.google.android.libraries.navigation.internal.nu.g) erVar.get(i14));
                            }
                            ax axVar = this.f20830r;
                            com.google.android.libraries.navigation.internal.ya.ar.q(axVar);
                            axVar.f();
                        }
                    }
                    if (this.f20823k.size() != ((lr) this.f20821i).f40144c) {
                        ev evVar = new ev();
                        er erVar2 = this.f20821i;
                        int i15 = ((lr) erVar2).f40144c;
                        int i16 = 0;
                        while (i16 < i15) {
                            f fVar2 = (f) erVar2.get(i16);
                            ba baVar2 = fVar2.f20811a;
                            if (this.f20824l.containsKey(baVar2)) {
                                boolean zContains = this.I.contains(baVar2);
                                boolean z6 = baVar2.f21973d.O == com.google.android.libraries.navigation.internal.bs.bc.OFFLINE ? 1 : i10;
                                int iIntValue2 = ((Integer) this.f20824l.get(baVar2)).intValue();
                                bc bcVar = this.f20813a;
                                bc bcVar2 = bc.DISTANCE;
                                if (bcVar != bcVar2) {
                                    iIntValue = i10;
                                } else if (this.f20825m.containsKey(baVar2)) {
                                    iIntValue = ((Integer) this.f20825m.get(baVar2)).intValue();
                                } else {
                                    erVar2 = erVar2;
                                    i8 = i10;
                                }
                                int i17 = (!this.f20836x || zContains || (baVar = this.K) == null || !this.f20824l.containsKey(baVar)) ? i10 : 1;
                                boolean z7 = this.f20813a == bcVar2 ? (this.f20825m.containsKey(this.K) ? 1 : 0) & i17 : i17;
                                if (z7 != 0) {
                                    Integer num = (Integer) this.f20824l.get(this.K);
                                    com.google.android.libraries.navigation.internal.ya.ar.q(num);
                                    iIntValue2 -= num.intValue();
                                    if (this.f20813a == bcVar2) {
                                        Integer num2 = (Integer) this.f20825m.get(this.K);
                                        com.google.android.libraries.navigation.internal.ya.ar.q(num2);
                                        iIntValue -= num2.intValue();
                                    }
                                }
                                int i18 = iIntValue2;
                                int i19 = iIntValue;
                                ba baVar3 = this.K;
                                String str = baVar3 != null ? baVar3.f21973d.f20995w : null;
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                av avVar3 = null;
                                for (av avVar4 : this.G) {
                                    bd bdVarA = avVar4.a();
                                    arrayList2.addAll(bdVarA.F());
                                    au auVarE = avVar4.b().e();
                                    if (auVarE == null) {
                                        auVarE = bdVarA.C();
                                    }
                                    com.google.android.libraries.geo.mapcore.api.model.ak akVarC = auVarE.c();
                                    if (avVar4.d()) {
                                        i9 = 0;
                                        arrayList.add(0, akVarC);
                                        avVar3 = avVar4;
                                    } else {
                                        i9 = 0;
                                        arrayList.add(akVarC);
                                    }
                                    i10 = i9;
                                }
                                i8 = i10;
                                com.google.android.libraries.navigation.internal.cs.ax axVar2 = new com.google.android.libraries.navigation.internal.cs.ax(false, baVar2, arrayList, new com.google.android.libraries.navigation.internal.cs.ao(this.H, arrayList2), avVar3 != null ? new com.google.android.libraries.navigation.internal.cs.q(baVar2, avVar3) : com.google.android.libraries.navigation.internal.cs.p.f22091a);
                                if (this.F) {
                                    ba baVar4 = fVar2.f20811a;
                                    ay ayVar = this.f20822j;
                                    Context context = this.J;
                                    bb bbVar = this.f20832t;
                                    bc bcVar3 = this.f20813a;
                                    boolean z8 = this.f20837y;
                                    ba.f(this.B, fVar2.f20812b);
                                    com.google.android.libraries.navigation.internal.ny.e eVarE = ayVar.e(context, bbVar, baVar4, bcVar3, zContains, z8, i18, i19, this.f20834v, z7, this.f20836x, this.f20833u, z6, str);
                                    com.google.android.libraries.navigation.internal.cz.a aVar3 = new com.google.android.libraries.navigation.internal.cz.a() { // from class: com.google.android.libraries.navigation.internal.br.c
                                    };
                                    com.google.android.libraries.navigation.internal.pt.aj ajVarJ2 = com.google.android.libraries.navigation.internal.pt.ak.j();
                                    ajVarJ2.d(eVarE);
                                    ((com.google.android.libraries.navigation.internal.pt.c) ajVarJ2).f32860a = axVar2;
                                    ajVarJ2.h(com.google.android.libraries.navigation.internal.pt.af.ROUTE_DURATION);
                                    ajVarJ2.g(bm.f22002a);
                                    com.google.android.libraries.navigation.internal.pt.ak akVarI2 = ajVarJ2.i();
                                    com.google.android.libraries.navigation.internal.pt.al alVar2 = this.E;
                                    com.google.android.libraries.navigation.internal.ya.ar.q(alVar2);
                                    com.google.android.libraries.navigation.internal.ya.ar.q(null);
                                    avVar = new com.google.android.libraries.navigation.internal.pt.aw(alVar2, akVarI2, null, aVar3);
                                } else {
                                    ba baVar5 = fVar2.f20811a;
                                    ay ayVar2 = this.f20822j;
                                    Context context2 = this.J;
                                    bb bbVar2 = this.f20832t;
                                    bc bcVar4 = this.f20813a;
                                    boolean z9 = this.f20837y;
                                    ba.f(this.B, fVar2.f20812b);
                                    com.google.android.libraries.navigation.internal.ow.ab abVarL2 = ((di) this.A.T()).l(ayVar2.f(context2, bbVar2, baVar5, bcVar4, zContains, z9, i18, i19, this.f20834v, z7, this.f20836x, this.f20833u, z6, str), jn.WORLD_ENCODING_LAT_LNG_E7);
                                    abVarL2.o(new d(baVar5, this.C));
                                    com.google.android.libraries.navigation.internal.pt.f fVarG2 = com.google.android.libraries.navigation.internal.pt.g.g();
                                    fVarG2.b(abVarL2);
                                    ((com.google.android.libraries.navigation.internal.pt.a) fVarG2).f32783a = axVar2;
                                    fVarG2.e(com.google.android.libraries.navigation.internal.pt.af.ROUTE_DURATION);
                                    fVarG2.d(bm.f22002a);
                                    avVar = new com.google.android.libraries.navigation.internal.pt.av(this.A.b(), fVarG2.f());
                                }
                                evVar.e(avVar, Boolean.valueOf(zContains));
                            } else {
                                erVar2 = erVar2;
                                i8 = i10;
                            }
                            i16++;
                            i10 = i8;
                            erVar2 = erVar2;
                        }
                        i7 = i10;
                        this.f20823k = evVar.d();
                        synchronized (this.f20816d) {
                            try {
                                bb bbVar3 = this.f20832t;
                                if (bbVar3 != bb.SHOW_NONE) {
                                    if (bbVar3 == bb.SHOW_ALTERNATES_ONLY || bbVar3 == bb.SHOW_ALTERNATES_AND_LOW_PRIORITY) {
                                        nj njVarListIterator = this.f20823k.entrySet().listIterator();
                                        while (njVarListIterator.hasNext()) {
                                            Map.Entry entry = (Map.Entry) njVarListIterator.next();
                                            boolean zBooleanValue = ((Boolean) entry.getValue()).booleanValue();
                                            ax axVar3 = (ax) entry.getKey();
                                            if (!zBooleanValue) {
                                                axVar3.f();
                                            }
                                        }
                                    } else {
                                        nj njVarListIterator2 = this.f20823k.keySet().listIterator();
                                        while (njVarListIterator2.hasNext()) {
                                            ((ax) njVarListIterator2.next()).f();
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } else {
                        i7 = 0;
                    }
                    if (this.f20827o.isEmpty() && !this.f20826n.isEmpty()) {
                        if (this.f20820h == null) {
                            erVarG = lr.f40142a;
                        } else {
                            em emVar = new em();
                            er erVar3 = this.f20826n;
                            int i20 = ((lr) erVar3).f40144c;
                            for (int i21 = i7; i21 < i20; i21++) {
                                com.google.android.libraries.navigation.internal.cs.as asVar = (com.google.android.libraries.navigation.internal.cs.as) erVar3.get(i21);
                                int i22 = !asVar.f21952d ? 1 : 0;
                                if (this.F) {
                                    com.google.android.libraries.navigation.internal.ya.ar.q(this.E);
                                    com.google.android.libraries.navigation.internal.cs.at atVar = this.f20820h;
                                    com.google.android.libraries.navigation.internal.ya.ar.q(atVar);
                                    er erVar4 = lr.f40142a;
                                    com.google.android.libraries.navigation.internal.ya.ar.q(asVar.f21915b);
                                    com.google.android.libraries.navigation.internal.nx.d dVarE = atVar.e();
                                    Object objG = atVar.g();
                                    Object objF = atVar.f(asVar.f21914a);
                                    Object obj = atVar.f21946d;
                                    com.google.android.libraries.navigation.internal.nt.c cVarF = com.google.android.libraries.navigation.internal.nt.c.f(asVar.f21915b, dVarE, new com.google.android.libraries.navigation.internal.ny.b());
                                    asVar.a(cVarF, dVarE, objG, objF, obj);
                                    int i23 = ((lr) erVar4).f40144c;
                                    for (int i24 = i7; i24 < i23; i24++) {
                                        ((com.google.android.libraries.navigation.internal.cs.ai) erVar4.get(i24)).a();
                                    }
                                    com.google.android.libraries.navigation.internal.ny.e eVarD = ((com.google.android.libraries.navigation.internal.nt.b) cVarF).d();
                                    com.google.android.libraries.navigation.internal.pt.aj ajVarJ3 = com.google.android.libraries.navigation.internal.pt.ak.j();
                                    ajVarJ3.d(eVarD);
                                    ((com.google.android.libraries.navigation.internal.pt.c) ajVarJ3).f32860a = asVar.f21953e;
                                    ajVarJ3.h(com.google.android.libraries.navigation.internal.pt.af.NAVIGATION_MANEUVER);
                                    ajVarJ3.g(com.google.android.libraries.navigation.internal.cs.at.f21954e);
                                    ajVarJ3.f(i22);
                                    emVar.h(new com.google.android.libraries.navigation.internal.pt.aw(this.E, ajVarJ3.i(), null, null));
                                } else {
                                    com.google.android.libraries.navigation.internal.cs.ar arVar = this.f20820h;
                                    com.google.android.libraries.navigation.internal.ya.ar.q(arVar);
                                    ed edVarB = asVar.b(arVar);
                                    if (edVarB != null) {
                                        com.google.android.libraries.navigation.internal.ow.ab abVarL3 = ((di) this.A.T()).l(edVarB, jn.WORLD_ENCODING_LAT_LNG_E7);
                                        abVarL3.p();
                                        com.google.android.libraries.navigation.internal.pt.f fVarG3 = com.google.android.libraries.navigation.internal.pt.g.g();
                                        fVarG3.b(abVarL3);
                                        ((com.google.android.libraries.navigation.internal.pt.a) fVarG3).f32783a = asVar.f21953e;
                                        fVarG3.e(com.google.android.libraries.navigation.internal.pt.af.NAVIGATION_MANEUVER);
                                        fVarG3.d(com.google.android.libraries.navigation.internal.cs.at.f21954e);
                                        fVarG3.c(i22);
                                        emVar.h(new com.google.android.libraries.navigation.internal.pt.av(this.A.b(), fVarG3.f()));
                                    }
                                }
                            }
                            erVarG = emVar.g();
                        }
                        this.f20827o = erVarG;
                        synchronized (this.f20816d) {
                            try {
                                nk it = this.f20827o.iterator();
                                while (it.hasNext()) {
                                    ((ax) it.next()).f();
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        synchronized (this.f20816d) {
            try {
                nk it = this.f20827o.iterator();
                while (it.hasNext()) {
                    ((ax) it.next()).c();
                }
                this.f20827o = lr.f40142a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        ax axVar;
        synchronized (this.f20816d) {
            try {
                if (!this.f20831s.isEmpty() && (axVar = this.f20830r) != null) {
                    axVar.c();
                    nk it = this.f20831s.iterator();
                    while (it.hasNext()) {
                        com.google.android.libraries.navigation.internal.nu.g gVar = (com.google.android.libraries.navigation.internal.nu.g) it.next();
                        this.A.R().d(gVar);
                        this.A.R().c(gVar);
                    }
                }
                this.f20830r = null;
                this.f20831s = lr.f40142a;
                nj njVarListIterator = this.f20823k.keySet().listIterator();
                while (njVarListIterator.hasNext()) {
                    ((ax) njVarListIterator.next()).c();
                }
                this.f20823k = lw.f40155b;
                b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(bb bbVar) {
        this.f20832t = bbVar;
        synchronized (this.f20816d) {
            c();
            a();
        }
    }

    public final void e(boolean z6) {
        if (this.f20814b || this.f20834v == z6) {
            return;
        }
        this.f20834v = z6;
        synchronized (this.f20816d) {
            try {
                c();
                com.google.android.libraries.navigation.internal.cs.at atVar = this.f20820h;
                if (atVar != null) {
                    atVar.h();
                    this.f20820h = null;
                }
                this.f20820h = new com.google.android.libraries.navigation.internal.cs.at(this.A.V(), this.B, this.f20838z);
                a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(bh bhVar) {
        if (this.f20814b) {
            return;
        }
        synchronized (this.f20816d) {
            try {
                er erVar = this.f20821i;
                int i7 = ((lr) erVar).f40144c;
                int i8 = 0;
                boolean z6 = false;
                for (int i9 = 0; i9 < i7; i9++) {
                    ba baVar = ((f) erVar.get(i9)).f20811a;
                    Double d7 = (Double) bhVar.f21001a.get(baVar.f21973d.W);
                    if (d7 != null && d7.doubleValue() < 2.147483647E9d && d7.doubleValue() > -2.147483648E9d) {
                        if (this.f20824l.containsKey(baVar)) {
                            Integer num = (Integer) this.f20824l.get(baVar);
                            int iIntValue = d7.intValue();
                            Integer numValueOf = Integer.valueOf(iIntValue);
                            if (!numValueOf.equals(num)) {
                                int iIntValue2 = num.intValue();
                                com.google.android.libraries.navigation.internal.ye.j jVar = com.google.android.libraries.navigation.internal.hw.t.f26119a;
                                com.google.android.libraries.navigation.internal.hw.q qVar = new com.google.android.libraries.navigation.internal.hw.q(iIntValue2, 2);
                                com.google.android.libraries.navigation.internal.hw.q qVar2 = new com.google.android.libraries.navigation.internal.hw.q(iIntValue, 2);
                                int i10 = qVar.f26112a;
                                if (i10 == qVar2.f26112a) {
                                    if (i10 > 0) {
                                        if (qVar.f26113b != qVar2.f26113b) {
                                        }
                                    } else if (qVar.f26113b != qVar2.f26113b || qVar.f26114c != qVar2.f26114c) {
                                    }
                                }
                                this.f20824l.put(baVar, numValueOf);
                                z6 = true;
                            }
                        } else {
                            z6 = true;
                        }
                    }
                }
                er erVar2 = this.f20821i;
                int i11 = ((lr) erVar2).f40144c;
                int i12 = 0;
                while (true) {
                    if (i12 < i11) {
                        ba baVar2 = ((f) erVar2.get(i12)).f20811a;
                        Double d8 = bhVar.d(baVar2.f21973d.W);
                        if (d8 != null) {
                            if (this.f20825m.containsKey(baVar2)) {
                                if (Math.abs(((Integer) this.f20825m.get(baVar2)).intValue() - ((int) d8.doubleValue())) > (this.f20832t == bb.SHOW_ALL ? 100 : 500)) {
                                }
                            }
                            er erVar3 = this.f20821i;
                            int i13 = ((lr) erVar3).f40144c;
                            while (i8 < i13) {
                                ba baVar3 = ((f) erVar3.get(i8)).f20811a;
                                Double d9 = bhVar.d(baVar3.f21973d.W);
                                if (d9 != null) {
                                    this.f20825m.put(baVar3, Integer.valueOf((int) d9.doubleValue()));
                                }
                                i8++;
                            }
                            i8 = 1;
                        }
                        i12++;
                    }
                    if ((z6 && this.f20813a == bc.TIME) || (i8 != 0 && this.f20813a == bc.DISTANCE)) {
                        c();
                        a();
                    }
                    final t tVar = this.f20815c;
                    if (tVar != null && bhVar != null && bhVar.c(tVar.f20851a.W) != null) {
                        Double dC = bhVar.c(tVar.f20851a.W);
                        com.google.android.libraries.navigation.internal.ya.ar.q(dC);
                        tVar.f20853c = dC.doubleValue();
                        tVar.f20852b.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.br.q
                            @Override // java.lang.Runnable
                            public final void run() {
                                while (true) {
                                    t tVar2 = tVar;
                                    if (tVar2.f20855e.isEmpty()) {
                                        return;
                                    }
                                    com.google.android.libraries.navigation.internal.cu.a aVar = (com.google.android.libraries.navigation.internal.cu.a) tVar2.f20855e.peek();
                                    com.google.android.libraries.navigation.internal.ya.ar.q(aVar);
                                    if (aVar.f22127b - 20.0d > tVar2.f20853c) {
                                        return;
                                    }
                                    t.b((com.google.android.libraries.navigation.internal.cu.a) tVar2.f20855e.remove());
                                    if (tVar2.e() && tVar2.d()) {
                                        ((com.google.android.libraries.navigation.internal.cu.a) tVar2.f20855e.getLast()).f22126a.c();
                                    }
                                }
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        return com.google.android.libraries.navigation.internal.ya.al.b(this).toString();
    }
}
