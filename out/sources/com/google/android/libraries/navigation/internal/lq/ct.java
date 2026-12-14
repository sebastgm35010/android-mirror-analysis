package com.google.android.libraries.navigation.internal.lq;

import android.os.StrictMode;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import com.google.android.gms.maps.model.MapColorScheme;
import com.google.android.libraries.navigation.internal.aaf.cx;
import com.google.android.libraries.navigation.internal.aaf.du;
import com.google.android.libraries.navigation.internal.aaf.dy;
import com.google.android.libraries.navigation.internal.aaf.eb;
import com.google.android.libraries.navigation.internal.aaf.ec;
import com.google.android.libraries.navigation.internal.aaf.ee;
import com.google.android.libraries.navigation.internal.aaf.fj;
import com.google.android.libraries.navigation.internal.aaf.fy;
import com.google.android.libraries.navigation.internal.aaf.gk;
import com.google.android.libraries.navigation.internal.aaf.hw;
import com.google.android.libraries.navigation.internal.aak.da;
import com.google.android.libraries.navigation.internal.aak.dc;
import com.google.android.libraries.navigation.internal.aak.dq;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class ct implements gk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f28468a = "ct";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ct f28469b = new ct(cs.f28467a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static final String f28470c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final cs f28471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.aak.bb f28472e;

    public ct(@NonNull cs csVar, @NonNull com.google.android.libraries.navigation.internal.aak.bb bbVar) {
        this.f28471d = csVar;
        this.f28472e = bbVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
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
    @Override // com.google.android.libraries.navigation.internal.aaf.gk
    public final ec a(String str, com.google.android.libraries.navigation.internal.aaf.be beVar, com.google.android.libraries.navigation.internal.aaf.m mVar, final String str2, @Nullable Integer num, @MapColorScheme int i7, View view, com.google.android.libraries.navigation.internal.aaf.aa aaVar, boolean z6, TextView textView, eb ebVar, com.google.android.libraries.navigation.internal.aaf.by byVar, final hw hwVar, fy fyVar, boolean z7, @Nullable com.google.android.libraries.navigation.internal.aaf.d dVar, com.google.android.libraries.navigation.internal.aaf.af afVar, boolean z8, @NonNull cx cxVar, com.google.android.libraries.navigation.internal.aaf.bl blVar) {
        byte b7;
        boolean z9;
        View viewA;
        com.google.android.libraries.navigation.internal.aal.bl blVar2;
        int iHashCode = str.hashCode();
        if (iHashCode != 76) {
            if (iHashCode == 80 && str.equals("P")) {
                b7 = 1;
            } else {
                b7 = -1;
            }
        } else if (str.equals("L")) {
            b7 = 0;
        } else {
            b7 = -1;
        }
        if (b7 == 0) {
            com.google.android.libraries.navigation.internal.aaj.l lVar = new com.google.android.libraries.navigation.internal.aaj.l(beVar, mVar.f6997a, view, aaVar, byVar, ebVar, textView, mVar.f6998b, mVar.f7002f, dVar);
            com.google.android.libraries.navigation.internal.aaj.s sVar = new com.google.android.libraries.navigation.internal.aaj.s(lVar);
            lVar.f7172i.f("");
            lVar.f7165b = sVar;
            com.google.android.libraries.navigation.internal.aaj.p pVar = new com.google.android.libraries.navigation.internal.aaj.p(lVar, lVar.f7165b, lVar.f7164a);
            com.google.android.libraries.navigation.internal.aag.d dVar2 = new com.google.android.libraries.navigation.internal.aag.d();
            lVar.f7168e = dVar2;
            dVar2.a(lVar.f7170g.f6308a, pVar, z8);
            lVar.setFocusable(true);
            lVar.setClickable(true);
            com.google.android.libraries.navigation.internal.aaf.co coVar = new com.google.android.libraries.navigation.internal.aaf.co(lVar, lVar.f7165b, lVar.f7170g);
            lVar.f7171h = coVar;
            ViewCompat.setAccessibilityDelegate(lVar, coVar);
            return lVar;
        }
        if (b7 != 1) {
            throw new IllegalArgumentException("Cannot create unsupported map renderer: ".concat(str));
        }
        com.google.android.libraries.navigation.internal.aak.bb bbVar = this.f28472e;
        Executor executorA = com.google.android.libraries.navigation.internal.aad.ah.a();
        com.google.android.libraries.navigation.internal.oe.k kVarA = bbVar.a(beVar, mVar, fyVar);
        com.google.android.libraries.navigation.internal.aal.c cVar = new com.google.android.libraries.navigation.internal.aal.c();
        com.google.android.libraries.navigation.internal.aal.z zVar = new com.google.android.libraries.navigation.internal.aal.z(afVar, cVar);
        com.google.android.libraries.navigation.internal.aal.as asVar = new com.google.android.libraries.navigation.internal.aal.as(zVar, cVar);
        if (com.google.android.libraries.navigation.internal.aeo.p.c()) {
            int i8 = beVar.f6308a.getResources().getConfiguration().uiMode & 48;
            if (i7 == 1 || (i7 == 2 && i8 == 32)) {
                z9 = true;
            } else {
                z9 = false;
            }
        } else {
            z9 = false;
        }
        ee eeVarE = bbVar.e(kVarA, asVar, str2, num, z9, z6, mVar.f7008l, beVar);
        com.google.android.libraries.navigation.internal.aad.w wVar = com.google.android.libraries.navigation.internal.aad.w.f6123a;
        StrictMode.ThreadPolicy threadPolicyB = wVar.b();
        eeVarE.i().run();
        eeVarE.c().c();
        final com.google.android.libraries.navigation.internal.nv.q qVar = (com.google.android.libraries.navigation.internal.nv.q) kVarA.bN().f();
        com.google.android.libraries.navigation.internal.nx.b bVarF = eeVarE instanceof com.google.android.libraries.navigation.internal.aak.an ? ((com.google.android.libraries.navigation.internal.aak.an) eeVarE).f() : null;
        final com.google.android.libraries.navigation.internal.no.i iVarD = eeVarE.d();
        if (qVar != null) {
            qVar.f(iVarD.hashCode(), new Runnable() { // from class: com.google.android.libraries.navigation.internal.aak.az
                @Override // java.lang.Runnable
                public final void run() {
                    if (com.google.android.libraries.navigation.internal.aeo.d.c()) {
                        String str3 = str2;
                        com.google.android.libraries.navigation.internal.nv.q qVar2 = qVar;
                        hw hwVar2 = hwVar;
                        if (qVar2.g(str3)) {
                            if (qVar2.h(str3)) {
                                hwVar2.f(com.google.android.libraries.navigation.internal.ys.bf.f40734d);
                            } else {
                                hwVar2.f(com.google.android.libraries.navigation.internal.ys.bf.f40733c);
                            }
                            hwVar2.c(com.google.android.libraries.navigation.internal.aav.b.MAP_USE_CLOUD_STYLING);
                        } else {
                            hwVar2.f(com.google.android.libraries.navigation.internal.ys.bf.f40732b);
                        }
                    }
                    iVarD.b().i();
                }
            });
        }
        if (!com.google.android.libraries.navigation.internal.aeo.m.c() || bVarF == null) {
            iVarD.m();
            viewA = iVarD.a();
        } else {
            bVarF.l();
            viewA = bVarF.f();
        }
        View view2 = viewA;
        iVarD.b().r(textView);
        if (kVarA.bN().g()) {
            ((com.google.android.libraries.navigation.internal.nv.q) kVarA.bN().c()).e(iVarD.hashCode(), new Runnable() { // from class: com.google.android.libraries.navigation.internal.aak.ba
                @Override // java.lang.Runnable
                public final void run() {
                    iVarD.l();
                }
            });
        }
        wVar.d(threadPolicyB);
        com.google.android.libraries.navigation.internal.aak.w wVar2 = new com.google.android.libraries.navigation.internal.aak.w(ebVar);
        iVarD.b().S().f(wVar2);
        if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
            blVar2 = new com.google.android.libraries.navigation.internal.aal.bl(iVarD, zVar, new com.google.android.libraries.navigation.internal.aal.be(iVarD.c(), beVar.g(), beVar.f(), beVar.b()));
        } else {
            com.google.android.libraries.navigation.internal.oj.t tVarC = iVarD.c();
            blVar2 = new com.google.android.libraries.navigation.internal.aal.bl(iVarD, zVar, new com.google.android.libraries.navigation.internal.aal.be(new com.google.android.libraries.navigation.internal.oj.t(tVarC), beVar.g(), beVar.f(), beVar.b()), new com.google.android.libraries.navigation.internal.aal.be(tVarC, beVar.g(), beVar.f(), beVar.b()));
        }
        iVarD.c().f30017d = blVar2;
        asVar.f7737d = blVar2;
        com.google.android.libraries.navigation.internal.aak.co coVar2 = com.google.android.libraries.navigation.internal.aeo.d.g() ? new com.google.android.libraries.navigation.internal.aak.co(blVar2) : new com.google.android.libraries.navigation.internal.aak.co(blVar2.c());
        asVar.F(coVar2);
        com.google.android.libraries.navigation.internal.aal.u uVar = new com.google.android.libraries.navigation.internal.aal.u(blVar2, view2, cVar);
        com.google.android.libraries.navigation.internal.aaf.bq bqVarB = bbVar.b(beVar.f6308a, kVarA.G(), kVarA.B(), uVar, iVarD, qVar != null ? ((com.google.android.libraries.navigation.internal.nv.b) qVar.a().a()).f29527a : 65.0f);
        wVar2.f(iVarD, zVar, blVar2);
        blVar2.f7811g.a();
        blVar2.f7814j = uVar;
        iVarD.A();
        dq dqVar = new dq(view2, view, aaVar.f6216f, executorA, mVar.f6998b, iVarD);
        com.google.android.libraries.navigation.internal.nu.y yVarS = iVarD.b().S();
        if (mVar.f7010n) {
            mVar.f7010n = false;
            com.google.android.libraries.navigation.internal.qd.ce ceVarH = eeVarE.h();
            for (com.google.android.libraries.geo.mapcore.api.model.aw awVar : ceVarH.f33490a.keySet()) {
                synchronized (ceVarH.e(awVar)) {
                    try {
                        com.google.android.libraries.navigation.internal.qe.k kVar = (com.google.android.libraries.navigation.internal.qe.k) ceVarH.f33490a.get(awVar);
                        if (kVar != null) {
                            kVar.F();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            ceVarH.f33492c.d();
        }
        yVarS.h(true != z7 ? 60 : 30);
        com.google.android.libraries.navigation.internal.nw.h hVar = new com.google.android.libraries.navigation.internal.nw.h(yVarS);
        da daVar = new da(beVar.b(), view2, yVarS, hVar, uVar, coVar2);
        com.google.android.libraries.navigation.internal.aaf.co coVar3 = new com.google.android.libraries.navigation.internal.aaf.co(view2, daVar, beVar);
        asVar.f7738e = coVar3;
        ViewCompat.setAccessibilityDelegate(view2, coVar3);
        iVarD.b().O().f30627a.f(daVar);
        com.google.android.libraries.navigation.internal.aak.al alVar = new com.google.android.libraries.navigation.internal.aak.al(daVar, aaVar.f6220j, com.google.android.libraries.navigation.internal.aad.z.f6127a, com.google.android.libraries.navigation.internal.aak.f.f7530a);
        alVar.f7267a.a();
        com.google.android.libraries.navigation.internal.aad.s.k(yVarS, "MapEventManagerPhoenix.phoenixGoogleMap");
        alVar.f7276j = yVarS;
        yVarS.k(com.google.android.libraries.navigation.internal.aak.y.f7649a);
        yVarS.i(alVar.f7270d);
        yVarS.j(new com.google.android.libraries.navigation.internal.aak.ak(alVar));
        fj fjVarG = bbVar.g(yVarS, beVar, alVar, hVar, uVar, eeVarE.e(), eeVarE.g());
        com.google.android.libraries.navigation.internal.oy.b bVar = iVarD.f29385v;
        com.google.android.libraries.navigation.internal.aak.af afVar2 = new com.google.android.libraries.navigation.internal.aak.af(bVar);
        cxVar.a(afVar2);
        dc dcVar = new dc(cxVar);
        bVar.d(dcVar);
        du duVarA = dy.a(mVar, beVar, com.google.android.libraries.navigation.internal.aad.x.a(str2) ? com.google.android.libraries.navigation.internal.aeg.d.BASE_MAP_CREATE_DYNAMIC : com.google.android.libraries.navigation.internal.aeg.d.PREMIUM_MAP_LOAD, hwVar);
        com.google.android.libraries.navigation.internal.aak.bc bcVar = new com.google.android.libraries.navigation.internal.aak.bc(eeVarE, str2, qVar, iVarD, bVarF, uVar, cVar, asVar, fjVarG, daVar, dqVar, alVar, wVar2, afVar2, dcVar, dVar, duVarA, bqVarB, blVar, beVar);
        if (com.google.android.libraries.navigation.internal.aeo.ab.c()) {
            return bcVar;
        }
        duVarA.f6530b.add(bcVar);
        duVarA.g(bcVar);
        return bcVar;
    }

    public ct() {
        this(cs.f28467a);
    }

    @VisibleForTesting
    public ct(@NonNull cs csVar) {
        this(csVar, com.google.android.libraries.navigation.internal.aak.bb.f7303c);
    }
}
