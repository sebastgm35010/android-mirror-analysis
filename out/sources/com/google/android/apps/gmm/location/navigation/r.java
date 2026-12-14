package com.google.android.apps.gmm.location.navigation;

import android.hardware.GeomagneticField;
import com.google.android.apps.gmm.jni.util.NativeHelper;
import com.google.android.libraries.navigation.internal.afc.cu;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f2684b = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.apps.gmm.location.navigation.r");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    bf f2685a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.d f2686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f2687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f2688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.b f2689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.a f2690g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f2692i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f2693j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f2694k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final cu f2695l = new cu();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final InertialsMonitorJni f2691h = new InertialsMonitorJni();

    public r(com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.ir.b bVar2, com.google.android.libraries.navigation.internal.kc.a aVar, com.google.android.libraries.navigation.internal.gk.d dVar) {
        this.f2687d = bVar;
        this.f2688e = eVar;
        this.f2689f = bVar2;
        this.f2690g = aVar;
        this.f2686c = dVar;
    }

    final com.google.android.libraries.navigation.internal.df.a a(byte[] bArr) {
        if (bArr != null) {
            try {
                com.google.android.libraries.navigation.internal.adh.bi biVarV = com.google.android.libraries.navigation.internal.adh.bi.v(com.google.android.libraries.navigation.internal.abt.z.f11114a, bArr, 0, bArr.length, com.google.android.libraries.navigation.internal.adh.ar.b());
                com.google.android.libraries.navigation.internal.adh.bi.I(biVarV);
                com.google.android.libraries.navigation.internal.abt.z zVar = (com.google.android.libraries.navigation.internal.abt.z) biVarV;
                bf bfVar = this.f2685a;
                if (bfVar != null && (zVar.f11116b & 2) != 0) {
                    com.google.android.libraries.navigation.internal.abt.ay ayVar = zVar.f11120f;
                    if (ayVar == null) {
                        ayVar = com.google.android.libraries.navigation.internal.abt.ay.f10952a;
                    }
                    Iterator it = ayVar.f10954b.iterator();
                    while (it.hasNext()) {
                        bfVar.b((com.google.android.libraries.navigation.internal.abt.aw) it.next());
                    }
                }
                v.c(this.f2690g, zVar.f11118d);
                v.d(this.f2688e, zVar.f11119e, this.f2695l, this.f2687d.c());
                if ((zVar.f11116b & 1) != 0) {
                    com.google.android.libraries.navigation.internal.abt.h hVar = zVar.f11117c;
                    if (hVar == null) {
                        hVar = com.google.android.libraries.navigation.internal.abt.h.f11069a;
                    }
                    int i7 = hVar.f11071b;
                    if ((i7 & 1) != 0 && (i7 & 2) != 0 && (i7 & 4) != 0 && (i7 & 8) != 0 && (i7 & 16) != 0) {
                        com.google.android.libraries.navigation.internal.di.d dVar = (com.google.android.libraries.navigation.internal.di.d) com.google.android.libraries.navigation.internal.di.g.f22651a.q();
                        long j7 = hVar.f11072c;
                        if (!dVar.f15117b.G()) {
                            dVar.x();
                        }
                        com.google.android.libraries.navigation.internal.adh.bi biVar = dVar.f15117b;
                        com.google.android.libraries.navigation.internal.di.g gVar = (com.google.android.libraries.navigation.internal.di.g) biVar;
                        gVar.f22653b |= 1;
                        gVar.f22654c = j7;
                        float f7 = hVar.f11073d;
                        if (!biVar.G()) {
                            dVar.x();
                        }
                        com.google.android.libraries.navigation.internal.adh.bi biVar2 = dVar.f15117b;
                        com.google.android.libraries.navigation.internal.di.g gVar2 = (com.google.android.libraries.navigation.internal.di.g) biVar2;
                        gVar2.f22653b |= 2;
                        gVar2.f22655d = f7;
                        float f8 = hVar.f11074e;
                        if (!biVar2.G()) {
                            dVar.x();
                        }
                        com.google.android.libraries.navigation.internal.adh.bi biVar3 = dVar.f15117b;
                        com.google.android.libraries.navigation.internal.di.g gVar3 = (com.google.android.libraries.navigation.internal.di.g) biVar3;
                        gVar3.f22653b |= 4;
                        gVar3.f22656e = f8;
                        float f9 = hVar.f11075f;
                        if (!biVar3.G()) {
                            dVar.x();
                        }
                        com.google.android.libraries.navigation.internal.adh.bi biVar4 = dVar.f15117b;
                        com.google.android.libraries.navigation.internal.di.g gVar4 = (com.google.android.libraries.navigation.internal.di.g) biVar4;
                        gVar4.f22653b |= 8;
                        gVar4.f22657f = f9;
                        boolean z6 = hVar.f11076g;
                        if (!biVar4.G()) {
                            dVar.x();
                        }
                        com.google.android.libraries.navigation.internal.adh.bi biVar5 = dVar.f15117b;
                        com.google.android.libraries.navigation.internal.di.g gVar5 = (com.google.android.libraries.navigation.internal.di.g) biVar5;
                        gVar5.f22653b |= 16;
                        gVar5.f22658g = z6;
                        int i8 = com.google.android.libraries.navigation.internal.di.f.f22648c;
                        if (!biVar5.G()) {
                            dVar.x();
                        }
                        com.google.android.libraries.navigation.internal.di.g gVar6 = (com.google.android.libraries.navigation.internal.di.g) dVar.f15117b;
                        int i9 = i8 - 1;
                        if (i8 == 0) {
                            throw null;
                        }
                        gVar6.f22660i = i9;
                        gVar6.f22653b |= 64;
                        if ((hVar.f11071b & 32) != 0) {
                            com.google.android.libraries.navigation.internal.abt.bk bkVar = hVar.f11077h;
                            if (bkVar == null) {
                                bkVar = com.google.android.libraries.navigation.internal.abt.bk.f10986a;
                            }
                            com.google.android.libraries.navigation.internal.aed.c cVar = (com.google.android.libraries.navigation.internal.aed.c) com.google.android.libraries.navigation.internal.aed.d.f16064a.q();
                            double d7 = bkVar.f10988b;
                            if (!cVar.f15117b.G()) {
                                cVar.x();
                            }
                            com.google.android.libraries.navigation.internal.adh.bi biVar6 = cVar.f15117b;
                            ((com.google.android.libraries.navigation.internal.aed.d) biVar6).f16066b = d7;
                            double d8 = bkVar.f10989c;
                            if (!biVar6.G()) {
                                cVar.x();
                            }
                            com.google.android.libraries.navigation.internal.adh.bi biVar7 = cVar.f15117b;
                            ((com.google.android.libraries.navigation.internal.aed.d) biVar7).f16067c = d8;
                            double d9 = bkVar.f10990d;
                            if (!biVar7.G()) {
                                cVar.x();
                            }
                            com.google.android.libraries.navigation.internal.adh.bi biVar8 = cVar.f15117b;
                            ((com.google.android.libraries.navigation.internal.aed.d) biVar8).f16068d = d9;
                            double d10 = bkVar.f10991e;
                            if (!biVar8.G()) {
                                cVar.x();
                            }
                            ((com.google.android.libraries.navigation.internal.aed.d) cVar.f15117b).f16069e = d10;
                            com.google.android.libraries.navigation.internal.aed.d dVar2 = (com.google.android.libraries.navigation.internal.aed.d) cVar.v();
                            if (!dVar.f15117b.G()) {
                                dVar.x();
                            }
                            com.google.android.libraries.navigation.internal.di.g gVar7 = (com.google.android.libraries.navigation.internal.di.g) dVar.f15117b;
                            dVar2.getClass();
                            gVar7.f22659h = dVar2;
                            gVar7.f22653b |= 32;
                        }
                        return new com.google.android.libraries.navigation.internal.df.a((com.google.android.libraries.navigation.internal.di.g) dVar.v());
                    }
                }
            } catch (com.google.android.libraries.navigation.internal.adh.cc e7) {
                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f2684b.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 201)).p("Failed to parse InertialsMonitorResultProto.");
                return null;
            }
        }
        return null;
    }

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
    public final void b(com.google.android.libraries.navigation.internal.di.n nVar) {
        com.google.android.libraries.navigation.internal.io.ap apVar = com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER;
        apVar.f();
        if (nVar.e().f22728b && nVar.a() - this.f2693j > 300000) {
            GeomagneticField geomagneticField = new GeomagneticField((float) nVar.f22679b, (float) nVar.f22680c, 0.0f, this.f2687d.b());
            this.f2693j = nVar.a();
            this.f2692i = geomagneticField.getHorizontalStrength() / 1000.0f;
        }
        long jC = this.f2687d.c();
        float f7 = this.f2692i;
        apVar.f();
        com.google.android.libraries.navigation.internal.df.a aVarA = null;
        byte[] bArrNativeOnLocation = null;
        if (this.f2691h.b()) {
            com.google.android.libraries.geo.mapcore.api.model.z zVarH = nVar.h();
            String str = (String) com.google.android.libraries.navigation.internal.ya.al.c(nVar.f22678a, "unknown");
            InertialsMonitorJni inertialsMonitorJni = this.f2691h;
            long jA = nVar.a();
            int i7 = zVarH.f3783a;
            int i8 = zVarH.f3784b;
            float f8 = nVar.i() ? nVar.f22681d : Float.NaN;
            float f9 = nVar.n() ? nVar.f22686i : Float.NaN;
            float f10 = nVar.o() ? nVar.f22687j : Float.NaN;
            float f11 = nVar.j() ? nVar.f22684g : Float.NaN;
            float f12 = nVar.k() ? nVar.f22685h : Float.NaN;
            if (inertialsMonitorJni.b()) {
                bArrNativeOnLocation = inertialsMonitorJni.nativeOnLocation(inertialsMonitorJni.f2429c, jC, jA, str, i7, i8, f8, f9, f10, f11, f12, f7);
            } else {
                ((com.google.android.libraries.navigation.internal.ye.h) InertialsMonitorJni.f2427a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 210)).p("InertialsMonitorJni called onLocation() when stopped");
            }
            aVarA = a(bArrNativeOnLocation);
        }
        if (aVarA != null) {
            this.f2688e.a(aVarA);
        }
    }

    public final void c(com.google.android.libraries.navigation.internal.p002do.p pVar) {
        byte[] bArrNativeOnWheelSpeed;
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        if (this.f2691h.b()) {
            InertialsMonitorJni inertialsMonitorJni = this.f2691h;
            long j7 = pVar.f23094a;
            if (inertialsMonitorJni.b()) {
                bArrNativeOnWheelSpeed = inertialsMonitorJni.nativeOnWheelSpeed(inertialsMonitorJni.f2429c, 0L, 0.0f);
            } else {
                ((com.google.android.libraries.navigation.internal.ye.h) InertialsMonitorJni.f2427a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 211)).p("InertialsMonitorJni called onWheelSpeed() when stopped");
                bArrNativeOnWheelSpeed = null;
            }
            a(bArrNativeOnWheelSpeed);
        }
    }

    public final void d(com.google.android.libraries.navigation.internal.di.p pVar) {
        com.google.android.libraries.navigation.internal.di.o oVarD = pVar.d();
        if (oVarD == null) {
            return;
        }
        InertialsMonitorJni inertialsMonitorJni = this.f2691h;
        long jK = oVarD.k();
        double d7 = oVarD.t() ? oVarD.f22707e : Double.NaN;
        double dI = oVarD.B() ? oVarD.i() : Double.POSITIVE_INFINITY;
        boolean z6 = oVarD.o().f22604h;
        boolean z7 = !oVarD.o().c();
        if (!inertialsMonitorJni.b()) {
            ((com.google.android.libraries.navigation.internal.ye.h) InertialsMonitorJni.f2427a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 205)).p("InertialsMonitorJni called onSnappedLocation() when stopped");
        } else {
            inertialsMonitorJni.nativeOnSnappedLocation(inertialsMonitorJni.f2429c, jK, oVarD.f22704b, oVarD.f22705c, d7, dI, z6, z7);
        }
    }

    public final void e(com.google.android.libraries.navigation.internal.p002do.ad adVar) {
        byte[] bArrNativeOnInertialsSummary;
        com.google.android.libraries.navigation.internal.df.a aVarA;
        q qVar;
        this = this;
        long jC = this.f2687d.c();
        com.google.android.libraries.navigation.internal.io.ap apVar = com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER;
        apVar.f();
        byte[] bArrNativeGetInertialState = null;
        if (this.f2691h.b()) {
            InertialsMonitorJni inertialsMonitorJni = this.f2691h;
            long j7 = adVar.f22947a;
            long j8 = adVar.f22948b;
            float f7 = adVar.f22949c;
            float f8 = adVar.f22950d;
            float f9 = adVar.f22951e;
            float f10 = adVar.f22952f;
            boolean z6 = adVar.f22953g;
            float f11 = adVar.f22954h;
            float f12 = adVar.f22955i;
            float f13 = adVar.f22956j;
            float f14 = adVar.f22957k;
            float f15 = adVar.f22958l;
            float f16 = adVar.f22959m;
            float f17 = adVar.f22962p;
            float f18 = adVar.f22960n;
            float f19 = adVar.f22961o;
            if (inertialsMonitorJni.b()) {
                bArrNativeOnInertialsSummary = inertialsMonitorJni.nativeOnInertialsSummary(inertialsMonitorJni.f2429c, jC, j7, j8, f7, f8, f9, f10, z6, f11, f12, f13, f14, f15, f16, f17, f18, f19);
            } else {
                ((com.google.android.libraries.navigation.internal.ye.h) InertialsMonitorJni.f2427a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 209)).p("InertialsMonitorJni called onInertialsSummary() when stopped");
                bArrNativeOnInertialsSummary = null;
            }
            aVarA = a(bArrNativeOnInertialsSummary);
        } else {
            jC = jC;
            aVarA = null;
        }
        if (aVarA != null) {
            this.f2688e.a(aVarA);
        }
        if (this.f2689f.e()) {
            long j9 = jC;
            if (j9 - this.f2694k > 120000) {
                this.f2694k = j9;
                com.google.android.libraries.navigation.internal.ir.b bVar = this.f2689f;
                apVar.f();
                if (this.f2691h.b()) {
                    InertialsMonitorJni inertialsMonitorJni2 = this.f2691h;
                    if (inertialsMonitorJni2.b()) {
                        bArrNativeGetInertialState = inertialsMonitorJni2.nativeGetInertialState(inertialsMonitorJni2.f2429c);
                    } else {
                        ((com.google.android.libraries.navigation.internal.ye.h) InertialsMonitorJni.f2427a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 208)).p("InertialsMonitorJni called getInertialState() when stopped");
                    }
                    byte[] bArr = bArrNativeGetInertialState;
                    if (bArr == null) {
                        qVar = q.f2682a;
                    } else {
                        try {
                            com.google.android.libraries.navigation.internal.adh.bi biVarV = com.google.android.libraries.navigation.internal.adh.bi.v(q.f2682a, bArr, 0, bArr.length, com.google.android.libraries.navigation.internal.adh.ar.b());
                            com.google.android.libraries.navigation.internal.adh.bi.I(biVarV);
                            qVar = (q) biVarV;
                        } catch (com.google.android.libraries.navigation.internal.adh.cc e7) {
                            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f2684b.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 202)).p("Failed to parse InertialState.");
                            qVar = q.f2682a;
                        }
                    }
                } else {
                    qVar = q.f2682a;
                }
                bVar.c(new com.google.android.libraries.navigation.internal.gh.y("com.google.android.apps.gmm.location.navigation.InertialState", qVar, true));
            }
        }
    }

    public final void f(q qVar) {
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        byte[] bArrM = qVar == null ? q.f2682a.m() : qVar.m();
        InertialsMonitorJni inertialsMonitorJni = this.f2691h;
        boolean z6 = this.f2686c.b().f25036a.aP;
        if (inertialsMonitorJni.b()) {
            ((com.google.android.libraries.navigation.internal.ye.h) InertialsMonitorJni.f2427a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 206)).p("InertialsMonitorJni called onStart() when started");
        } else {
            NativeHelper.b(InertialsMonitorJni.f2428b);
            inertialsMonitorJni.f2429c = InertialsMonitorJni.nativeCreateInertialsMonitor(bArrM, false, z6);
        }
        this.f2694k = this.f2687d.c();
    }

    public final void g() {
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        this.f2691h.a();
    }

    public final void h(bf bfVar) {
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        this.f2685a = bfVar;
    }

    public final void i() {
        throw null;
    }
}
