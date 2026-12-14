package com.google.android.libraries.navigation.internal.to;

import com.google.android.libraries.navigation.internal.bp.au;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.oq.ad;
import com.google.android.libraries.navigation.internal.oq.ag;
import com.google.android.libraries.navigation.internal.oq.ah;
import com.google.android.libraries.navigation.internal.wf.bh;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements com.google.android.libraries.navigation.internal.oq.q, com.google.android.libraries.navigation.internal.oq.p, com.google.android.libraries.navigation.internal.oq.n, com.google.android.libraries.navigation.internal.oq.o, com.google.android.libraries.navigation.internal.or.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f36692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oq.s f36693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f36694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f36695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.np.n f36696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Optional f36697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.libraries.geo.mapcore.api.model.z f36698g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Float f36699h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Float f36700i = null;

    public j(b bVar, com.google.android.libraries.navigation.internal.np.n nVar, Optional optional, com.google.android.libraries.navigation.internal.oq.s sVar, Executor executor, i iVar) {
        this.f36692a = bVar;
        this.f36696e = nVar;
        this.f36697f = optional;
        this.f36693b = sVar;
        this.f36694c = executor;
        this.f36695d = iVar;
    }

    public static boolean d(b bVar) {
        return bVar != null && ((bh) bVar).f38308a;
    }

    @Override // com.google.android.libraries.navigation.internal.oq.p
    public final void aD(com.google.android.libraries.navigation.internal.oq.ac acVar) {
        if (d(this.f36692a)) {
            com.google.android.libraries.navigation.internal.np.n nVar = this.f36696e;
            Optional optional = this.f36697f;
            com.google.android.libraries.navigation.internal.oj.t tVarC = nVar.c();
            com.google.android.libraries.navigation.internal.ol.d dVar = (com.google.android.libraries.navigation.internal.ol.d) optional.map(new Function() { // from class: com.google.android.libraries.navigation.internal.to.h
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return com.google.android.libraries.navigation.internal.ol.d.c(((com.google.android.libraries.navigation.internal.qo.a) obj).a());
                }
            }).orElse(tVarC.u());
            if (acVar.f30150a == com.google.android.libraries.navigation.internal.ov.o.FIRST_FINGER_DOWN) {
                this.f36698g = dVar.f30061j;
                this.f36699h = Float.valueOf(dVar.f30064m);
                this.f36700i = Float.valueOf(dVar.f30063l);
                return;
            }
            if (acVar.a()) {
                com.google.android.libraries.geo.mapcore.api.model.z zVar = this.f36698g;
                Float f7 = this.f36699h;
                Float f8 = this.f36700i;
                if (zVar != null && f7 != null) {
                    i iVar = this.f36695d;
                    Optional optional2 = this.f36697f;
                    float fFloatValue = f7.floatValue();
                    com.google.android.libraries.navigation.internal.ol.d dVar2 = (com.google.android.libraries.navigation.internal.ol.d) optional2.map(new Function() { // from class: com.google.android.libraries.navigation.internal.to.e
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return com.google.android.libraries.navigation.internal.ol.d.c(((com.google.android.libraries.navigation.internal.qo.a) obj).a());
                        }
                    }).orElse(tVarC.u());
                    float fAbs = Math.abs(com.google.android.libraries.navigation.internal.hp.l.e(dVar2.f30064m - fFloatValue));
                    float fH = zVar.h(dVar2.f30061j);
                    float fC = (fH / com.google.android.libraries.navigation.internal.oj.j.c(tVarC)) / ((Float) optional2.map(new Function() { // from class: com.google.android.libraries.navigation.internal.to.f
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return ((com.google.android.libraries.navigation.internal.qo.a) obj).b();
                        }
                    }).map(new Function() { // from class: com.google.android.libraries.navigation.internal.to.g
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return Float.valueOf(((com.google.android.libraries.navigation.internal.qo.c) obj).b());
                        }
                    }).orElse(Float.valueOf(tVarC.l()))).floatValue();
                    boolean z6 = false;
                    if (fC < 40.0f && fAbs < 25.0f) {
                        z6 = true;
                    }
                    p pVar = ((o) iVar).f36705a;
                    com.google.android.libraries.navigation.internal.tp.a aVar = pVar.f36715j;
                    if (aVar != null) {
                        com.google.android.libraries.navigation.internal.ti.g gVar = aVar.f23976c.f36630a;
                        com.google.android.libraries.navigation.internal.ti.g gVar2 = com.google.android.libraries.navigation.internal.ti.g.FREE_MOVEMENT;
                        if (gVar == gVar2 || gVar == com.google.android.libraries.navigation.internal.ti.g.INSPECT_POINT_ON_ROUTE) {
                            if (gVar != gVar2) {
                                pVar.f36732m.b();
                            }
                        } else if (z6) {
                            pVar.f36706a.r();
                        } else {
                            pVar.f36732m.b();
                        }
                    }
                    this.f36698g = null;
                    this.f36699h = null;
                    this.f36700i = null;
                }
                float f9 = dVar.f30063l;
                if (f8 != null) {
                    Float fValueOf = Float.valueOf(f9);
                    if (f8.equals(fValueOf)) {
                        return;
                    }
                    p pVar2 = ((o) this.f36695d).f36705a;
                    if (pVar2.f36715j != null) {
                        pVar2.f36732m.l(fValueOf);
                        pVar2.f36706a.z();
                        com.google.android.libraries.navigation.internal.ti.g gVar3 = pVar2.f36715j.f23976c.f36630a;
                        if (gVar3 == com.google.android.libraries.navigation.internal.ti.g.FOLLOWING || gVar3 == com.google.android.libraries.navigation.internal.ti.g.INSPECT_POINT_ON_ROUTE || gVar3 == com.google.android.libraries.navigation.internal.ti.g.FREE_MOVEMENT) {
                            return;
                        }
                        pVar2.f36732m.b();
                    }
                }
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.oq.o
    public final void b(com.google.android.libraries.navigation.internal.oq.x xVar) {
        if (d(this.f36692a)) {
            p pVar = ((o) this.f36695d).f36705a;
            if (pVar.f36707b.f29384u.i()) {
                return;
            }
            com.google.android.libraries.navigation.internal.on.b bVar = xVar.f30172a;
            if (bVar instanceof com.google.android.libraries.navigation.internal.on.d) {
                pVar.f36709d.a(new com.google.android.libraries.navigation.internal.rw.p(((com.google.android.libraries.navigation.internal.on.d) bVar).f30112a));
            } else if (bVar instanceof com.google.android.libraries.navigation.internal.on.a) {
                throw null;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.oq.q
    public final void c(ad adVar) {
        ap.UI_THREAD.f();
        if (d(this.f36692a)) {
            i iVar = this.f36695d;
            float f7 = adVar.f30151a;
            p pVar = ((o) iVar).f36705a;
            com.google.android.libraries.navigation.internal.tp.a aVar = pVar.f36715j;
            if (aVar != null) {
                com.google.android.libraries.navigation.internal.ti.g gVar = aVar.f23976c.f36630a;
                if (gVar != com.google.android.libraries.navigation.internal.ti.g.FOLLOWING && gVar != com.google.android.libraries.navigation.internal.ti.g.INSPECT_POINT_ON_ROUTE && gVar != com.google.android.libraries.navigation.internal.ti.g.FREE_MOVEMENT) {
                    pVar.f36706a.D();
                    pVar.f36732m.b();
                }
                t tVar = pVar.f36732m;
                Float fValueOf = Float.valueOf(f7);
                tVar.m(fValueOf);
                pVar.f36706a.q(fValueOf);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // com.google.android.libraries.navigation.internal.oq.n
    public final void i(com.google.android.libraries.navigation.internal.oq.w wVar) {
        com.google.android.libraries.navigation.internal.tp.a aVar;
        com.google.android.libraries.navigation.internal.tp.a aVar2;
        com.google.android.libraries.navigation.internal.sn.h hVar;
        com.google.android.libraries.navigation.internal.np.p pVar;
        cg cgVar = null;
        if (!(wVar instanceof ah)) {
            if (wVar instanceof ag) {
                if (d(this.f36692a)) {
                    p pVar2 = ((o) this.f36695d).f36705a;
                    if (((com.google.android.libraries.navigation.internal.abd.m) pVar2.f36717l.a()).f10373m) {
                        pVar2.f36709d.a(new com.google.android.libraries.navigation.internal.sb.d());
                        return;
                    }
                    return;
                }
                return;
            }
            if (wVar instanceof com.google.android.libraries.navigation.internal.oq.z) {
                com.google.android.libraries.navigation.internal.oq.z zVar = (com.google.android.libraries.navigation.internal.oq.z) wVar;
                if (d(this.f36692a)) {
                    p pVar3 = ((o) this.f36695d).f36705a;
                    if (pVar3.ay().c() && (aVar = pVar3.f36715j) != null && aVar.c()) {
                        com.google.android.libraries.navigation.internal.sn.s sVar = pVar3.f36715j.f23975b;
                        if (sVar == null || sVar.d()) {
                            com.google.android.libraries.navigation.internal.sn.h hVar2 = pVar3.f36715j.f36738h;
                            bd bdVar = hVar2 != null ? hVar2.c().f34054b : null;
                            bd bdVar2 = (bd) zVar.a(bd.class);
                            if (bdVar2 == null || bdVar2.equals(bdVar)) {
                                return;
                            }
                            pVar3.f36708c.c(bdVar2.W);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        ah ahVar = (ah) wVar;
        if (d(this.f36692a)) {
            p pVar4 = ((o) this.f36695d).f36705a;
            if (pVar4.f36707b.f29384u.i() || (aVar2 = pVar4.f36715j) == null || (hVar = aVar2.f36738h) == null || !hVar.d() || (pVar = (com.google.android.libraries.navigation.internal.np.p) ahVar.a(com.google.android.libraries.navigation.internal.np.p.class)) == null) {
                return;
            }
            er erVarF = hVar.c().f34054b.F();
            int size = erVarF.size();
            int i7 = 0;
            while (i7 < size) {
                cg cgVar2 = (cg) erVarF.get(i7);
                i7++;
                if (com.google.android.libraries.geo.mapcore.api.model.r.e(pVar.e(), cgVar2.n())) {
                    cgVar = cgVar2;
                    break;
                }
            }
            if (cgVar != null) {
                com.google.android.libraries.navigation.internal.bc.e eVar = pVar4.f36713h;
                ap.UI_THREAD.f();
                com.google.android.libraries.navigation.internal.bp.n nVar = (com.google.android.libraries.navigation.internal.bp.n) eVar;
                com.google.android.libraries.navigation.internal.bp.m mVar = new com.google.android.libraries.navigation.internal.bp.m(nVar, cgVar);
                synchronized (nVar.f20696i) {
                    try {
                        au auVar = ((com.google.android.libraries.navigation.internal.bp.n) eVar).f20697j;
                        if (auVar != null) {
                            auVar.c(cgVar, mVar, ((com.google.android.libraries.navigation.internal.bp.n) eVar).f20693f.c());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                pVar4.f36710e.c().b(com.google.android.libraries.navigation.internal.ju.ab.c(com.google.android.libraries.navigation.internal.adz.i.f15876g));
            }
        }
    }
}
