package com.google.android.libraries.navigation.internal.pf;

import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.renderer.LabelRenderer;
import com.google.android.libraries.geo.mapcore.renderer.LayeredLabelRenderer;
import com.google.android.libraries.navigation.internal.afc.ge;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.kq;
import com.google.android.libraries.navigation.internal.yc.nj;
import com.google.android.libraries.navigation.internal.yc.nk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class cz implements com.google.android.libraries.geo.mapcore.renderer.cv {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Comparator f31681e = new cx();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f31682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f31683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nh.p f31684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nh.p f31685d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final co f31686f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.oj.t f31689i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.renderer.ax f31690j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f31692l;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.b f31697q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final bb f31698r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.my.a f31699s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ow.dh f31701u;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f31687g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Set f31688h = new HashSet();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set f31693m = new HashSet();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ArrayList f31694n = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Set f31695o = new HashSet();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Set f31696p = new HashSet();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final List f31700t = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final cu f31691k = new cu();

    public cz(com.google.android.libraries.navigation.internal.kc.b bVar, com.google.android.libraries.navigation.internal.oj.t tVar, com.google.android.libraries.geo.mapcore.renderer.ax axVar, com.google.android.libraries.navigation.internal.ow.dh dhVar, bb bbVar, co coVar, com.google.android.libraries.navigation.internal.my.a aVar, com.google.android.libraries.navigation.internal.nh.p pVar, com.google.android.libraries.navigation.internal.nh.p pVar2) {
        this.f31689i = tVar;
        this.f31690j = axVar;
        this.f31697q = bVar;
        this.f31701u = dhVar;
        this.f31698r = bbVar;
        this.f31686f = coVar;
        this.f31699s = aVar;
        this.f31684c = pVar;
        this.f31685d = pVar2;
    }

    private final synchronized void h() {
        try {
            long jA = this.f31699s.a();
            List list = this.f31687g;
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                cy cyVar = (cy) list.get(i7);
                ai aiVar = cyVar.f31680c;
                ai aiVar2 = cyVar.f31679b;
                int i8 = cyVar.f31678a;
                int i9 = 2;
                if (i8 == 1) {
                    if (!this.f31693m.contains(aiVar2)) {
                        aiVar2.C(8);
                        this.f31693m.add(aiVar2);
                    }
                    aiVar2.K(jA, 2);
                } else if (i8 != 2) {
                    if (aiVar != null && this.f31693m.contains(aiVar)) {
                        this.f31693m.remove(aiVar);
                        aiVar.D(8);
                    }
                    if (!this.f31693m.contains(aiVar2)) {
                        aiVar2.C(8);
                        this.f31693m.add(aiVar2);
                    }
                    if (!aiVar2.p()) {
                        i9 = 4;
                    }
                    aiVar2.K(jA, i9);
                } else if (this.f31693m.contains(aiVar2)) {
                    aiVar2.K(jA, 3);
                }
            }
            Iterator it = this.f31688h.iterator();
            while (it.hasNext()) {
                ((ai) it.next()).D(16);
            }
            this.f31688h.clear();
            list.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void a(ai aiVar) {
        try {
            com.google.android.libraries.navigation.internal.nh.p pVar = this.f31684c;
            Boolean bool = Boolean.FALSE;
            pVar.c(bool);
            this.f31685d.c(bool);
            if (!this.f31688h.contains(aiVar)) {
                aiVar.C(16);
                this.f31688h.add(aiVar);
            }
            this.f31687g.add(new cy(1, aiVar));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        try {
            Iterator it = this.f31688h.iterator();
            while (it.hasNext()) {
                ((ai) it.next()).D(16);
            }
            Iterator it2 = this.f31693m.iterator();
            while (it2.hasNext()) {
                ((ai) it2.next()).D(8);
            }
            this.f31687g.clear();
            this.f31688h.clear();
            this.f31693m.clear();
            this.f31686f.c();
            this.f31692l = true;
            com.google.android.libraries.navigation.internal.nh.p pVar = this.f31684c;
            Boolean bool = Boolean.TRUE;
            pVar.c(bool);
            this.f31685d.c(bool);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(ai aiVar) {
        try {
            com.google.android.libraries.navigation.internal.nh.p pVar = this.f31684c;
            Boolean bool = Boolean.FALSE;
            pVar.c(bool);
            this.f31685d.c(bool);
            if (!this.f31688h.contains(aiVar)) {
                aiVar.C(16);
                this.f31688h.add(aiVar);
            }
            this.f31687g.add(new cy(2, aiVar));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d(ai aiVar, ai aiVar2) {
        try {
            com.google.android.libraries.navigation.internal.nh.p pVar = this.f31684c;
            Boolean bool = Boolean.FALSE;
            pVar.c(bool);
            this.f31685d.c(bool);
            if (aiVar.A().W() == aiVar2.A().W()) {
                aiVar2.o(aiVar);
                if (aiVar2.p()) {
                    aiVar2.k();
                }
            }
            if (!this.f31688h.contains(aiVar)) {
                aiVar.C(16);
                this.f31688h.add(aiVar);
            }
            if (!this.f31688h.contains(aiVar2)) {
                aiVar2.C(16);
                this.f31688h.add(aiVar2);
            }
            this.f31687g.add(new cy(aiVar2, aiVar));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void e() {
        this.f31690j.o();
    }

    /* JADX WARN: Code duplicated, block: B:203:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:214:0x05f6 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v23, types: [com.google.android.libraries.navigation.internal.nu.o, com.google.android.libraries.navigation.internal.nu.t, java.lang.Object] */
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
    @Override // com.google.android.libraries.geo.mapcore.renderer.cv
    public final void f(LabelRenderer labelRenderer, int i7, int i8) throws Throwable {
        com.google.android.libraries.navigation.internal.yc.er erVarO;
        Map map;
        com.google.android.libraries.navigation.internal.nk.d dVar;
        Throwable th;
        cj cjVar;
        fu fuVarN;
        float[] fArr;
        com.google.android.libraries.navigation.internal.afa.be beVar;
        boolean z6;
        boolean z7;
        int i9;
        ai aiVar;
        boolean z8;
        int i10;
        boolean z9;
        boolean z10;
        int i11;
        Set setD;
        float[] fArr2;
        LabelRenderer labelRenderer2 = labelRenderer;
        ((com.google.android.libraries.navigation.internal.kd.u) this.f31697q.a(com.google.android.libraries.navigation.internal.kd.q.f27552e)).b();
        labelRenderer2.f4459c = i7;
        labelRenderer2.f4460d = i8;
        labelRenderer2.f4458b.c();
        LayeredLabelRenderer layeredLabelRenderer = labelRenderer2.f4457a;
        if (layeredLabelRenderer != null) {
            layeredLabelRenderer.f4469d.c();
        }
        if (!this.f31700t.isEmpty()) {
            Iterator it = this.f31700t.iterator();
            while (it.hasNext()) {
                this.f31690j.m((com.google.android.libraries.geo.mapcore.renderer.by) it.next());
            }
            this.f31700t.clear();
        }
        this.f31682a = true;
        h();
        co coVar = this.f31686f;
        synchronized (coVar.f31642c) {
            try {
                if (!coVar.f31642c.isEmpty()) {
                    ((com.google.android.libraries.navigation.internal.kb.j) coVar.f31640a.a(com.google.android.libraries.navigation.internal.kd.q.aB)).b(coVar.f31642c.size());
                }
                erVarO = com.google.android.libraries.navigation.internal.yc.er.o(coVar.f31642c);
                coVar.f31642c.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (coVar) {
            try {
                nk it2 = erVarO.iterator();
                while (it2.hasNext()) {
                    cm cmVar = (cm) it2.next();
                    int i12 = cmVar.f31639g;
                    int i13 = i12 - 1;
                    if (i12 == 0) {
                        throw null;
                    }
                    switch (i13) {
                        case 0:
                            if (cmVar.a()) {
                                com.google.android.libraries.navigation.internal.afa.be beVar2 = coVar.f31644e;
                                int i14 = cmVar.f31633a;
                                com.google.android.libraries.navigation.internal.nu.d dVar2 = new com.google.android.libraries.navigation.internal.nu.d();
                                dVar2.d(cmVar.f31634b.U());
                                dVar2.f29494a = cmVar.f31634b.n();
                                dVar2.c(!cmVar.f31634b.ah());
                                dVar2.b(cmVar.f31635c);
                                dVar2.e(1);
                                dVar2.f29495b = com.google.android.libraries.navigation.internal.ya.an.h(cmVar.f31637e);
                                dVar2.f29496c = com.google.android.libraries.navigation.internal.ya.an.h(cmVar.f31638f);
                                beVar2.a(i14, dVar2.a());
                            } else {
                                coVar.d(cmVar);
                            }
                            break;
                        case 1:
                            if (cmVar.a()) {
                                com.google.android.libraries.navigation.internal.afa.be beVar3 = coVar.f31644e;
                                int i15 = cmVar.f31633a;
                                com.google.android.libraries.navigation.internal.nu.d dVar3 = new com.google.android.libraries.navigation.internal.nu.d();
                                dVar3.d(cmVar.f31634b.U());
                                dVar3.f29494a = cmVar.f31634b.n();
                                dVar3.c(!cmVar.f31634b.ah());
                                dVar3.b(cmVar.f31635c);
                                dVar3.e(2);
                                dVar3.f29495b = com.google.android.libraries.navigation.internal.ya.an.h(cmVar.f31637e);
                                dVar3.f29496c = com.google.android.libraries.navigation.internal.ya.an.h(cmVar.f31638f);
                                beVar3.a(i15, dVar3.a());
                            } else {
                                coVar.d(cmVar);
                            }
                            break;
                        case 2:
                            if (cmVar.a()) {
                                com.google.android.libraries.navigation.internal.afa.be beVar4 = coVar.f31644e;
                                int i16 = cmVar.f31633a;
                                com.google.android.libraries.navigation.internal.nu.d dVar4 = new com.google.android.libraries.navigation.internal.nu.d();
                                dVar4.d(cmVar.f31634b.U());
                                dVar4.f29494a = cmVar.f31634b.n();
                                dVar4.c(!cmVar.f31634b.ah());
                                dVar4.b(cmVar.f31635c);
                                dVar4.e(3);
                                dVar4.f29495b = com.google.android.libraries.navigation.internal.ya.an.h(cmVar.f31637e);
                                dVar4.f29496c = com.google.android.libraries.navigation.internal.ya.an.h(cmVar.f31638f);
                                beVar4.a(i16, dVar4.a());
                            } else {
                                coVar.d(cmVar);
                            }
                            break;
                        case 3:
                            if (cmVar.a()) {
                                com.google.android.libraries.navigation.internal.afa.be beVar5 = coVar.f31644e;
                                int i17 = cmVar.f31633a;
                                com.google.android.libraries.navigation.internal.nu.d dVar5 = new com.google.android.libraries.navigation.internal.nu.d();
                                dVar5.d(cmVar.f31634b.U());
                                dVar5.f29494a = cmVar.f31634b.n();
                                dVar5.c(!cmVar.f31634b.ah());
                                dVar5.b(cmVar.f31635c);
                                dVar5.e(4);
                                dVar5.f29495b = com.google.android.libraries.navigation.internal.ya.an.h(cmVar.f31637e);
                                dVar5.f29496c = com.google.android.libraries.navigation.internal.ya.an.h(cmVar.f31638f);
                                beVar5.a(i17, dVar5.a());
                            } else {
                                coVar.d(cmVar);
                            }
                            break;
                        case 4:
                            if (cmVar.a()) {
                                Map map2 = coVar.f31645f;
                                com.google.android.libraries.navigation.internal.ace.ed edVarN = cmVar.f31634b.n();
                                com.google.android.libraries.navigation.internal.nu.d dVar6 = new com.google.android.libraries.navigation.internal.nu.d();
                                dVar6.d(cmVar.f31634b.U());
                                dVar6.f29494a = cmVar.f31634b.n();
                                dVar6.c(!cmVar.f31634b.ah());
                                dVar6.b(cmVar.f31635c);
                                dVar6.e(5);
                                map2.put(edVarN, dVar6.a());
                            }
                            break;
                        case 5:
                            if (cmVar.a()) {
                                Map map3 = coVar.f31645f;
                                com.google.android.libraries.navigation.internal.ace.ed edVarN2 = cmVar.f31634b.n();
                                com.google.android.libraries.navigation.internal.nu.d dVar7 = new com.google.android.libraries.navigation.internal.nu.d();
                                dVar7.d(cmVar.f31634b.U());
                                dVar7.f29494a = cmVar.f31634b.n();
                                dVar7.c(!cmVar.f31634b.ah());
                                dVar7.b(cmVar.f31635c);
                                dVar7.e(6);
                                map3.put(edVarN2, dVar7.a());
                            }
                            break;
                        case 6:
                            coVar.f31644e.b(cmVar.f31633a);
                            if (coVar.f31646g.containsKey(Integer.valueOf(cmVar.f31633a))) {
                                coVar.f31646g.remove(Integer.valueOf(cmVar.f31633a));
                            }
                            break;
                    }
                    cmVar.b();
                    coVar.f31641b.g(cmVar);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        long jA = this.f31699s.a();
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("LabelingBehavior.commit - animate pois");
        try {
            com.google.android.libraries.navigation.internal.ow.dh dhVar = this.f31701u;
            dhVar.f30578b.clear();
            if (dhVar.f30577a.isEmpty()) {
                map = dhVar.f30578b;
            } else {
                dhVar.f30579c.clear();
                synchronized (dhVar.f30577a) {
                    dhVar.f30579c.putAll(dhVar.f30577a);
                }
                for (Map.Entry entry : dhVar.f30579c.entrySet()) {
                    dhVar.f30578b.put((com.google.android.libraries.navigation.internal.nu.t) entry.getKey(), ((com.google.android.libraries.navigation.internal.s.c) entry.getValue()).a((com.google.android.libraries.navigation.internal.nu.t) entry.getKey()));
                }
                map = dhVar.f30578b;
            }
            HashMap map4 = new HashMap();
            ba baVar = new ba();
            bi biVar = new bi();
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar = new com.google.android.libraries.geo.mapcore.api.model.bg();
            float[] fArr3 = new float[8];
            com.google.android.libraries.navigation.internal.afa.be beVar6 = new com.google.android.libraries.navigation.internal.afa.be();
            if (dVarB != null) {
                Trace.endSection();
            }
            com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("render animating-in & animated-in labels");
            try {
                Iterator it3 = this.f31693m.iterator();
                while (it3.hasNext()) {
                    try {
                        ((ai) it3.next()).i(this.f31691k, this.f31689i);
                    } catch (Throwable th4) {
                        th = th4;
                        dVar = dVarB2;
                    }
                }
                this.f31694n.clear();
                this.f31694n.ensureCapacity(this.f31693m.size());
                this.f31694n.addAll(this.f31693m);
                Collections.sort(this.f31694n, f31681e);
                Iterator it4 = this.f31694n.iterator();
                boolean zS = true;
                boolean z11 = false;
                while (it4.hasNext()) {
                    ai aiVar2 = (ai) it4.next();
                    it4 = it4;
                    int iJ = aiVar2.J(jA);
                    jA = jA;
                    if (iJ == 5) {
                        this.f31693m.remove(aiVar2);
                        aiVar2.D(8);
                        dVar = dVarB2;
                        fArr = fArr3;
                        beVar = beVar6;
                        z6 = zS;
                        z7 = z11;
                    } else {
                        ax axVar = aiVar2 instanceof ax ? (ax) aiVar2 : null;
                        if (axVar == null) {
                            i9 = iJ;
                            dVar = dVarB2;
                            fArr = fArr3;
                            aiVar = aiVar2;
                            beVar = beVar6;
                            z6 = zS;
                            z7 = z11;
                        } else {
                            ?? r6 = axVar.f31432u;
                            if (r6 != 0) {
                                beVar = beVar6;
                                bb bbVar = this.f31698r;
                                dVar = dVarB2;
                                synchronized (((com.google.android.libraries.navigation.internal.ow.dg) bbVar).f30573a) {
                                    z6 = zS;
                                    setD = ((com.google.android.libraries.navigation.internal.ow.dg) bbVar).f30573a.D(r6);
                                }
                                if (setD.isEmpty()) {
                                    i11 = iJ;
                                    fArr2 = fArr3;
                                    aiVar = aiVar2;
                                    z7 = z11;
                                } else {
                                    synchronized (bbVar) {
                                        try {
                                            Iterator it5 = setD.iterator();
                                            while (it5.hasNext()) {
                                                com.google.android.libraries.navigation.internal.ow.df dfVar = (com.google.android.libraries.navigation.internal.ow.df) it5.next();
                                                Iterator it6 = it5;
                                                boolean z12 = z11;
                                                ai aiVar3 = aiVar2;
                                                int i18 = iJ;
                                                float[] fArr4 = fArr3;
                                                ba baVar2 = (ba) ((com.google.android.libraries.navigation.internal.ow.dg) bbVar).f30575c.put(dfVar.f30569a, new ba(dfVar.f30570b, dfVar.f30571c, dfVar.f30572d));
                                                if (baVar2 != null) {
                                                    kq kqVar = ((com.google.android.libraries.navigation.internal.ow.dg) bbVar).f30576d;
                                                    com.google.android.libraries.navigation.internal.nu.t tVar = baVar2.f31476c;
                                                    com.google.android.libraries.navigation.internal.ya.ar.q(tVar);
                                                    kqVar.remove(tVar);
                                                }
                                                ((com.google.android.libraries.navigation.internal.ow.dg) bbVar).f30576d.add(dfVar.f30570b);
                                                it5 = it6;
                                                z11 = z12;
                                                aiVar2 = aiVar3;
                                                iJ = i18;
                                                fArr3 = fArr4;
                                            }
                                            i11 = iJ;
                                            fArr2 = fArr3;
                                            aiVar = aiVar2;
                                            z7 = z11;
                                        } catch (Throwable th5) {
                                            throw th5;
                                        }
                                    }
                                }
                                if (this.f31698r.c(r6)) {
                                    map4.put(r6, axVar);
                                }
                                com.google.android.libraries.navigation.internal.nu.ba baVar3 = (com.google.android.libraries.navigation.internal.nu.ba) map.get(r6);
                                boolean zContains = this.f31695o.contains(r6);
                                if (baVar3 != null) {
                                    this.f31696p.add(r6);
                                    axVar.l(baVar3, !zContains);
                                    i9 = i11;
                                    fArr = fArr2;
                                } else {
                                    if (zContains) {
                                        com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("clearTransformation");
                                        try {
                                            synchronized (axVar.f31427p) {
                                                try {
                                                    axVar.f31433v = false;
                                                } catch (Throwable th6) {
                                                    throw th6;
                                                }
                                            }
                                            if (dVarB3 != null) {
                                                Trace.endSection();
                                            }
                                        } catch (Throwable th7) {
                                            if (dVarB3 == null) {
                                                throw th7;
                                            }
                                            try {
                                                Trace.endSection();
                                                throw th7;
                                            } catch (Throwable th8) {
                                                th7.addSuppressed(th8);
                                                throw th7;
                                            }
                                        }
                                    }
                                    if (this.f31698r.b(r6, baVar)) {
                                        com.google.android.libraries.navigation.internal.nu.t tVar2 = baVar.f31476c;
                                        com.google.android.libraries.navigation.internal.ya.ar.q(tVar2);
                                        ax axVar2 = (ax) map4.get(tVar2);
                                        if (axVar2 != null && axVar2.t(biVar)) {
                                            com.google.android.libraries.navigation.internal.oj.t tVar3 = this.f31689i;
                                            float f7 = baVar.f31474a;
                                            float f8 = baVar.f31475b;
                                            int i19 = biVar.f31512g;
                                            int i20 = i19 - 1;
                                            if (i19 == 0) {
                                                throw null;
                                            }
                                            if (i20 == 1) {
                                                com.google.android.libraries.geo.mapcore.api.model.z zVar = bi.f31506a;
                                                com.google.android.libraries.geo.mapcore.api.model.z zVar2 = biVar.f31508c;
                                                float f9 = zVar2.f3783a;
                                                com.google.android.libraries.geo.mapcore.api.model.bg bgVar2 = biVar.f31510e;
                                                float f10 = f9 + (bgVar2.f3713b * f7);
                                                com.google.android.libraries.geo.mapcore.api.model.bg bgVar3 = biVar.f31511f;
                                                zVar.J((int) (f10 + (bgVar3.f3713b * f8)), (int) (zVar2.f3784b + (bgVar2.f3714c * f7) + (bgVar3.f3714c * f8)));
                                                if (!com.google.android.libraries.navigation.internal.oj.j.n(tVar3, zVar, bgVar, bi.f31507b)) {
                                                    fArr = fArr2;
                                                }
                                                labelRenderer2 = labelRenderer;
                                                fArr3 = fArr;
                                                beVar6 = beVar;
                                                dVarB2 = dVar;
                                                zS = z6;
                                                z11 = z7;
                                            } else if (i20 == 2) {
                                                bgVar.q(biVar.f31509d);
                                                com.google.android.libraries.geo.mapcore.api.model.bg bgVar4 = biVar.f31510e;
                                                bgVar.i(bgVar4.f3713b * f7, bgVar4.f3714c * f7);
                                                com.google.android.libraries.geo.mapcore.api.model.bg bgVar5 = biVar.f31511f;
                                                bgVar.i(bgVar5.f3713b * f8, bgVar5.f3714c * f8);
                                            }
                                            fArr = fArr2;
                                            com.google.android.libraries.geo.mapcore.api.model.z zVarJ = com.google.android.libraries.navigation.internal.oj.j.j(this.f31689i, bgVar.f3713b, bgVar.f3714c, fArr);
                                            if (zVarJ != null) {
                                                com.google.android.libraries.navigation.internal.nu.av avVar = (com.google.android.libraries.navigation.internal.nu.av) com.google.android.libraries.navigation.internal.nu.ba.f29482a.q();
                                                com.google.android.libraries.navigation.internal.aba.c cVar = (com.google.android.libraries.navigation.internal.aba.c) com.google.android.libraries.navigation.internal.aba.d.f8428a.q();
                                                double dB = zVarJ.b();
                                                if (!cVar.f15117b.G()) {
                                                    cVar.x();
                                                }
                                                com.google.android.libraries.navigation.internal.aba.d dVar8 = (com.google.android.libraries.navigation.internal.aba.d) cVar.f15117b;
                                                dVar8.f8430b |= 2;
                                                dVar8.f8432d = dB;
                                                double d7 = zVarJ.d();
                                                if (!cVar.f15117b.G()) {
                                                    cVar.x();
                                                }
                                                com.google.android.libraries.navigation.internal.aba.d dVar9 = (com.google.android.libraries.navigation.internal.aba.d) cVar.f15117b;
                                                dVar9.f8430b |= 1;
                                                dVar9.f8431c = d7;
                                                if (!avVar.f15117b.G()) {
                                                    avVar.x();
                                                }
                                                com.google.android.libraries.navigation.internal.nu.ba baVar4 = (com.google.android.libraries.navigation.internal.nu.ba) avVar.f15117b;
                                                com.google.android.libraries.navigation.internal.aba.d dVar10 = (com.google.android.libraries.navigation.internal.aba.d) cVar.v();
                                                dVar10.getClass();
                                                baVar4.f29485c = dVar10;
                                                z9 = true;
                                                baVar4.f29484b |= 1;
                                                com.google.android.libraries.navigation.internal.nu.ba baVar5 = (com.google.android.libraries.navigation.internal.nu.ba) avVar.v();
                                                z8 = false;
                                                axVar.l(baVar5, false);
                                                axVar.i(this.f31691k, this.f31689i);
                                                i9 = i11;
                                            } else {
                                                labelRenderer2 = labelRenderer;
                                                fArr3 = fArr;
                                                beVar6 = beVar;
                                                dVarB2 = dVar;
                                                zS = z6;
                                                z11 = z7;
                                            }
                                        }
                                        fArr = fArr2;
                                    } else {
                                        fArr = fArr2;
                                    }
                                    i10 = 2;
                                    if (i9 != i10 || i9 == 3) {
                                        z10 = z9;
                                    } else {
                                        if (i9 == 4) {
                                            try {
                                                aiVar = aiVar;
                                                if (aiVar.v(4) > 0) {
                                                    z10 = z9;
                                                }
                                            } catch (Throwable th9) {
                                                th = th9;
                                            }
                                        } else {
                                            aiVar = aiVar;
                                        }
                                        z10 = z8;
                                    }
                                    z11 = z7 | z10;
                                    zS = z6 & aiVar.s(this.f31691k, this.f31689i, labelRenderer);
                                    labelRenderer2 = labelRenderer;
                                    fArr3 = fArr;
                                    beVar6 = beVar;
                                    dVarB2 = dVar;
                                }
                                th = th9;
                                th = th;
                                if (dVar == null) {
                                    throw th;
                                }
                                try {
                                    Trace.endSection();
                                    throw th;
                                } catch (Throwable th10) {
                                    th.addSuppressed(th10);
                                    throw th;
                                }
                            }
                            i11 = iJ;
                            dVar = dVarB2;
                            fArr = fArr3;
                            aiVar = aiVar2;
                            beVar = beVar6;
                            z6 = zS;
                            z7 = z11;
                            z8 = false;
                            z9 = true;
                            i9 = i11;
                            i10 = 2;
                            if (i9 != i10) {
                            }
                            z10 = z9;
                            z11 = z7 | z10;
                            zS = z6 & aiVar.s(this.f31691k, this.f31689i, labelRenderer);
                            labelRenderer2 = labelRenderer;
                            fArr3 = fArr;
                            beVar6 = beVar;
                            dVarB2 = dVar;
                        }
                        z8 = false;
                        i10 = 2;
                        z9 = true;
                        if (i9 != i10) {
                        }
                        z10 = z9;
                        z11 = z7 | z10;
                        zS = z6 & aiVar.s(this.f31691k, this.f31689i, labelRenderer);
                        labelRenderer2 = labelRenderer;
                        fArr3 = fArr;
                        beVar6 = beVar;
                        dVarB2 = dVar;
                    }
                    labelRenderer2 = labelRenderer;
                    fArr3 = fArr;
                    beVar6 = beVar;
                    dVarB2 = dVar;
                    zS = z6;
                    z11 = z7;
                }
                LabelRenderer labelRenderer3 = labelRenderer2;
                com.google.android.libraries.navigation.internal.afa.be beVar7 = beVar6;
                boolean z13 = zS;
                boolean z14 = z11;
                if (dVarB2 != null) {
                    Trace.endSection();
                }
                Set set = this.f31695o;
                this.f31695o = this.f31696p;
                this.f31696p = set;
                set.clear();
                synchronized (this) {
                    try {
                        this.f31692l = z13 && !z14;
                        this.f31684c.c(Boolean.valueOf(z13));
                        this.f31685d.c(Boolean.valueOf(this.f31692l));
                        if (!z13 || z14 || !this.f31695o.isEmpty()) {
                            com.google.android.libraries.navigation.internal.nk.d dVarB4 = com.google.android.libraries.navigation.internal.nk.e.b("EntityRenderer.requestRender");
                            try {
                                this.f31690j.o();
                                if (dVarB4 != null) {
                                    Trace.endSection();
                                }
                            } catch (Throwable th11) {
                                if (dVarB4 == null) {
                                    throw th11;
                                }
                                try {
                                    Trace.endSection();
                                    throw th11;
                                } catch (Throwable th12) {
                                    th11.addSuppressed(th12);
                                    throw th11;
                                }
                            }
                        }
                    } catch (Throwable th13) {
                        throw th13;
                    }
                }
                labelRenderer3.f4458b.d();
                LayeredLabelRenderer layeredLabelRenderer2 = labelRenderer3.f4457a;
                if (layeredLabelRenderer2 != null) {
                    layeredLabelRenderer2.f4469d.d();
                }
                co coVar2 = this.f31686f;
                com.google.android.libraries.navigation.internal.nk.d dVarB5 = com.google.android.libraries.navigation.internal.nk.e.b("LabelSnapshotManager.commit");
                try {
                    synchronized (coVar2) {
                        try {
                            HashMap map5 = new HashMap();
                            map5.putAll(coVar2.f31645f);
                            ge geVarListIterator = coVar2.f31644e.l().listIterator();
                            while (geVarListIterator.hasNext()) {
                                com.google.android.libraries.navigation.internal.afa.ba next = ((com.google.android.libraries.navigation.internal.afa.aw) geVarListIterator).next();
                                int iA = next.a();
                                com.google.android.libraries.navigation.internal.nu.am amVar = (com.google.android.libraries.navigation.internal.nu.am) next.getValue();
                                com.google.android.libraries.navigation.internal.afa.be beVar8 = beVar7;
                                if (beVar8.c(iA)) {
                                    com.google.android.libraries.navigation.internal.p.c cVar2 = (com.google.android.libraries.navigation.internal.p.c) beVar8.p(iA);
                                    com.google.android.libraries.navigation.internal.nu.al alVarB = amVar.b();
                                    ((com.google.android.libraries.navigation.internal.nu.d) alVarB).f29497d = com.google.android.libraries.navigation.internal.ya.an.i(cVar2);
                                    com.google.android.libraries.navigation.internal.nu.am amVarA = alVarB.a();
                                    map5.put(((com.google.android.libraries.navigation.internal.nu.e) amVarA).f29503a, amVarA);
                                } else {
                                    map5.put(amVar.f(), amVar);
                                }
                                beVar7 = beVar8;
                            }
                            Map mapUnmodifiableMap = Collections.unmodifiableMap(map5);
                            int i21 = coVar2.f31647h.get();
                            co.a(coVar2.f31648i);
                            com.google.android.libraries.navigation.internal.yc.er.o(coVar2.f31646g.values());
                            cjVar = new cj(mapUnmodifiableMap, i21);
                        } catch (Throwable th14) {
                            throw th14;
                        }
                    }
                    Iterator it7 = coVar2.f31643d.iterator();
                    while (it7.hasNext()) {
                        ((com.google.android.libraries.navigation.internal.nu.ak) it7.next()).a(cjVar);
                    }
                    if (dVarB5 != null) {
                        Trace.endSection();
                    }
                    bb bbVar2 = this.f31698r;
                    synchronized (bbVar2) {
                        fuVarN = fu.n(((com.google.android.libraries.navigation.internal.ow.dg) bbVar2).f30574b);
                        ((com.google.android.libraries.navigation.internal.ow.dg) bbVar2).f30574b.clear();
                    }
                    synchronized (((com.google.android.libraries.navigation.internal.ow.dg) bbVar2).f30573a) {
                        try {
                            nj njVarListIterator = fuVarN.listIterator();
                            while (njVarListIterator.hasNext()) {
                                ((com.google.android.libraries.navigation.internal.ow.dg) bbVar2).f30573a.D((com.google.android.libraries.navigation.internal.nu.t) njVarListIterator.next());
                            }
                        } catch (Throwable th15) {
                            throw th15;
                        }
                    }
                    com.google.android.libraries.navigation.internal.kc.b bVar = this.f31697q;
                    com.google.android.libraries.navigation.internal.kd.v vVar = com.google.android.libraries.navigation.internal.kd.q.f27552e;
                    ((com.google.android.libraries.navigation.internal.kd.u) bVar.a(vVar)).c();
                    ((com.google.android.libraries.navigation.internal.kd.u) this.f31697q.a(vVar)).a();
                } catch (Throwable th16) {
                    if (dVarB5 == null) {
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
                th = th18;
                dVar = dVarB2;
            }
        } catch (Throwable th19) {
            if (dVarB == null) {
                throw th19;
            }
            try {
                Trace.endSection();
                throw th19;
            } catch (Throwable th20) {
                th19.addSuppressed(th20);
                throw th19;
            }
        }
    }

    public final synchronized boolean g() {
        return this.f31692l;
    }
}
