package com.google.android.libraries.navigation.internal.ea;

import android.content.res.Resources;
import com.google.android.libraries.navigation.internal.oq.af;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.bp;
import com.google.android.libraries.navigation.internal.yc.ml;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class ad implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f23505a = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f23506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f23507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile String f23508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f23509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f23510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final o f23511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ba.c f23512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile boolean f23513i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Set f23514j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final m f23515k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final m f23516l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final m f23517m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final k f23518n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final m f23519o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final m f23520p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final m f23521q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final h f23522r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final h f23523s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final ac f23524t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile long f23525u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile boolean f23526v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final float f23527w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final float f23528x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private volatile boolean f23529y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final float[] f23530z;

    public ad(Resources resources, o oVar, boolean z6, String str, boolean z7, com.google.android.libraries.navigation.internal.ba.c cVar, com.google.android.libraries.navigation.internal.oq.s sVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.abd.m mVar, Executor executor) {
        ac acVar = new ac();
        this.f23524t = acVar;
        this.f23506b = false;
        this.f23525u = 0L;
        this.f23526v = false;
        this.f23507c = false;
        this.f23529y = true;
        this.f23530z = new float[8];
        this.f23511g = oVar;
        this.f23509e = z6;
        this.f23508d = str;
        this.f23506b = z7;
        m mVarC = oVar.c(n.CHEVRON);
        this.f23515k = mVarC;
        m mVarC2 = oVar.c(n.BEARINGLESS_CHEVRON);
        this.f23516l = mVarC2;
        m mVarC3 = oVar.c(n.CHEVRON_DISC);
        this.f23517m = mVarC3;
        this.f23527w = g(mVarC, mVarC3, resources);
        if (!mVar.f10373m || eVar == null || sVar == null) {
            this.f23518n = null;
        } else {
            k kVarG = oVar.f23573b.g("Custom chevron picker", 4);
            this.f23518n = kVarG;
            kVarG.d(af.INSTANCE, sVar, eVar);
        }
        if (eVar != null && sVar != null) {
            af afVar = af.INSTANCE;
            mVarC.d(afVar, sVar, eVar);
            mVarC2.d(afVar, sVar, eVar);
            mVarC3.d(afVar, sVar, eVar);
        }
        this.f23512h = cVar;
        h hVarA = oVar.a();
        this.f23522r = hVarA;
        hVarA.d(acVar);
        m mVarC4 = oVar.c(n.DIM_CHEVRON);
        this.f23519o = mVarC4;
        m mVarC5 = oVar.c(n.DIM_BEARINGLESS_CHEVRON);
        this.f23520p = mVarC5;
        m mVarC6 = oVar.c(n.DIM_CHEVRON_DISC);
        this.f23521q = mVarC6;
        h hVarB = oVar.b();
        this.f23523s = hVarB;
        hVarB.d(acVar);
        this.f23528x = g(mVarC4, mVarC6, resources);
        HashSet hashSetE = ml.e(mVarC, mVarC2, null, null, null, mVarC3, null, this.f23518n, hVarA, hVarB, mVarC4, mVarC5, mVarC6);
        hashSetE.removeAll(Collections.singleton(null));
        this.f23514j = hashSetE;
    }

    private static float g(k kVar, k kVar2, Resources resources) {
        float f7 = kVar2.f23557d;
        return resources.getDisplayMetrics() != null ? (resources.getDisplayMetrics().density * 92.0f) / f7 : 92.0f / f7;
    }

    private static void h(d dVar, boolean z6) {
        dVar.b(z6);
    }

    private static void i(k kVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, float f7, boolean z6, float f8) {
        kVar.c(zVar, Float.valueOf(f8), z6 ? Float.valueOf(-f7) : null, null);
    }

    private final void j(h hVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, float f7, com.google.android.libraries.navigation.internal.oj.t tVar) {
        float fE = com.google.android.libraries.navigation.internal.oj.j.e(tVar, zVar) * ((float) Math.cos(Math.toRadians(tVar.u().f30063l)));
        hVar.b(this.f23529y);
        com.google.android.libraries.navigation.internal.oj.j.o(tVar, zVar, this.f23530z);
        float[] fArr = this.f23530z;
        boolean z6 = false;
        com.google.android.libraries.navigation.internal.oj.j.q(tVar, fArr[0], fArr[1] + (f7 * fE), this.f23524t.f23504a, fArr);
        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = this.f23524t.f23504a;
        if (!hVar.f23548d) {
            hVar.f23546b = zVar2;
            hVar.f23548d = true;
            z6 = true;
        }
        com.google.android.libraries.navigation.internal.ny.e eVar = hVar.f23545a;
        boolean z7 = eVar instanceof com.google.android.libraries.navigation.internal.nt.d;
        if (eVar == null || !hVar.f23547c) {
            return;
        }
        if (z6 || !z7) {
            eVar.e(zVar2.t(), com.google.android.libraries.navigation.internal.ace.b.BOTTOM);
        }
    }

    private final void k(com.google.android.libraries.geo.mapcore.api.model.z zVar, float f7, com.google.android.libraries.navigation.internal.oj.t tVar) {
        String str = this.f23508d;
        boolean z6 = this.f23509e;
        boolean z7 = !z6 && this.f23506b;
        h hVar = this.f23523s;
        boolean z8 = (z6 || z7 || str == null || str.equalsIgnoreCase("unknown road")) ? false : true;
        if (z7) {
            ar.q(hVar);
            h(this.f23522r, false);
            j(hVar, zVar, f7, tVar);
            this.f23510f = null;
            return;
        }
        if (!z8) {
            h(this.f23522r, false);
            h(hVar, false);
            this.f23510f = null;
            return;
        }
        ar.q(str);
        h(hVar, false);
        if (str.equals(this.f23510f)) {
            j(this.f23522r, zVar, f7, tVar);
            return;
        }
        String strConcat = str.length() <= 26 ? str : String.valueOf(bp.b(str, 23)).concat("...");
        try {
            o oVar = this.f23511g;
            ar.q(strConcat);
            oVar.f(strConcat, this.f23522r);
            this.f23510f = str;
            j(this.f23522r, zVar, f7, tVar);
        } catch (NullPointerException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 404)).p("Failed to load background image drawable for current road name callout.");
            h(this.f23522r, false);
            this.f23510f = null;
        } catch (OutOfMemoryError unused2) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 403)).p("Could not allocate memory for current road name callout.");
            h(this.f23522r, false);
            this.f23510f = null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ea.i
    public final void a() {
        Iterator it = this.f23514j.iterator();
        while (it.hasNext()) {
            ((d) it.next()).b(false);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ea.i
    public final void b(boolean z6) {
        this.f23529y = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.ea.i
    public final void c(com.google.android.libraries.navigation.internal.ec.e eVar, com.google.android.libraries.navigation.internal.oj.t tVar) {
        if (!eVar.f()) {
            Iterator it = this.f23514j.iterator();
            while (it.hasNext()) {
                ((d) it.next()).b(false);
            }
            return;
        }
        com.google.android.libraries.geo.mapcore.api.model.z zVar = eVar.f23678a;
        ar.q(zVar);
        float f7 = this.f23527w;
        float f8 = this.f23515k.f23557d;
        float f9 = eVar.f23690m * this.f23505a;
        k kVar = this.f23518n;
        if (kVar != null) {
            kVar.b(false);
        }
        float fB = f7 * ae.b(f8, f9);
        m mVar = this.f23519o;
        float f10 = this.f23528x;
        float f11 = mVar.f23557d;
        float f12 = eVar.f23690m * this.f23505a;
        boolean z6 = eVar.f23680c;
        float fB2 = f10 * ae.b(f11, f12);
        if (z6) {
            if (this.f23506b) {
                i(this.f23519o, zVar, eVar.f23679b, eVar.f23680c, fB2);
                h(this.f23515k, false);
                h(this.f23516l, false);
                h(this.f23519o, this.f23529y);
                h(this.f23520p, false);
            } else {
                i(this.f23515k, zVar, eVar.f23679b, eVar.f23680c, fB);
                h(this.f23515k, this.f23529y);
                h(this.f23516l, false);
                h(this.f23519o, false);
                h(this.f23520p, false);
            }
        } else if (this.f23506b) {
            i(this.f23520p, zVar, 0.0f, false, fB2);
            h(this.f23515k, false);
            h(this.f23516l, false);
            h(this.f23519o, false);
            h(this.f23520p, this.f23529y);
        } else {
            i(this.f23516l, zVar, 0.0f, false, fB);
            h(this.f23515k, false);
            h(this.f23516l, this.f23529y);
            h(this.f23519o, false);
            h(this.f23520p, false);
        }
        if (this.f23506b) {
            h(this.f23517m, false);
            h(this.f23521q, this.f23529y);
        } else {
            h(this.f23517m, this.f23529y);
            h(this.f23521q, false);
        }
        float f13 = -tVar.u().f30064m;
        m mVar2 = this.f23517m;
        Float fValueOf = Float.valueOf(f13);
        mVar2.c(zVar, Float.valueOf(eVar.f23691n * fB), fValueOf, null);
        this.f23521q.c(zVar, Float.valueOf(eVar.f23691n * fB), fValueOf, null);
        k(zVar, fB, tVar);
    }

    public final void d() {
        Iterator it = this.f23514j.iterator();
        while (it.hasNext()) {
            ((d) it.next()).a();
        }
    }

    public final void e() {
        this.f23526v = true;
    }

    public final void f(p pVar) {
        o oVar = this.f23511g;
        oVar.f23572a = pVar;
        oVar.e(this.f23515k);
        this.f23511g.e(this.f23516l);
        this.f23511g.e(this.f23517m);
        this.f23511g.e(this.f23519o);
        this.f23511g.e(this.f23521q);
        this.f23511g.d(this.f23523s);
        this.f23510f = null;
    }
}
