package com.google.android.libraries.navigation.internal.aal;

import android.graphics.Point;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.VisibleRegion;
import com.google.android.libraries.navigation.internal.aak.dn;
import com.google.android.libraries.navigation.internal.ow.gq;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class be {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f7784b = new ba();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadLocal f7785c = new bb();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal f7786d = new bc();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f7787a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aad.ak f7788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final bd f7789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private az f7790g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.aad.ak f7791h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private ac f7792i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private ac f7793j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f7794k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.oj.t f7795l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Float f7796m;

    public be(@NonNull com.google.android.libraries.navigation.internal.oj.t tVar, int i7, int i8, double d7) {
        com.google.android.libraries.navigation.internal.aad.v vVar = new com.google.android.libraries.navigation.internal.aad.v(i7, i8);
        bd bdVar = bd.f7783a;
        com.google.android.libraries.navigation.internal.aad.s.k(tVar, "gmmCamera");
        this.f7795l = tVar;
        this.f7788e = vVar;
        this.f7789f = bdVar;
        this.f7787a = d7;
        this.f7790g = az.f7776a;
        this.f7794k = false;
        synchronized (this) {
            this.f7792i = null;
        }
    }

    @NonNull
    private static CameraPosition y(@NonNull com.google.android.libraries.navigation.internal.oj.t tVar, @NonNull CameraPosition cameraPosition, double d7, double d8) {
        return com.google.android.libraries.navigation.internal.aak.f.c(com.google.android.libraries.navigation.internal.oj.j.l(tVar, com.google.android.libraries.navigation.internal.aak.f.f(cameraPosition), (float) d7, (float) d8));
    }

    @NonNull
    private final synchronized CameraPosition z(@NonNull CameraPosition cameraPosition, double d7, double d8) {
        float fSqrt;
        com.google.android.libraries.navigation.internal.ol.a aVar;
        try {
            com.google.android.libraries.geo.mapcore.api.model.z zVar = (com.google.android.libraries.geo.mapcore.api.model.z) f7784b.get();
            zVar.K(0, 0, 0);
            com.google.android.libraries.navigation.internal.nz.e eVarB = com.google.android.libraries.navigation.internal.ol.d.b(com.google.android.libraries.navigation.internal.aak.f.f(cameraPosition));
            float f7 = ((com.google.android.libraries.navigation.internal.nz.b) eVarB).f29705e;
            com.google.android.libraries.navigation.internal.oj.t tVar = this.f7795l;
            float fH = tVar.h();
            float fI = tVar.i();
            int iP = tVar.p();
            float fA = com.google.android.libraries.navigation.internal.oj.j.a(f7, fH, iP, tVar.l());
            float f8 = ((com.google.android.libraries.navigation.internal.nz.b) eVarB).f29702b;
            float f9 = ((com.google.android.libraries.navigation.internal.nz.b) eVarB).f29703c;
            com.google.android.libraries.geo.mapcore.api.model.r rVar = ((com.google.android.libraries.navigation.internal.nz.b) eVarB).f29701a;
            float f10 = fA / (fI * iP);
            float fSin = (-((float) d8)) * f10;
            com.google.android.libraries.geo.mapcore.api.model.z zVarI = com.google.android.libraries.navigation.internal.oj.j.i(f8 + 90.0f);
            com.google.android.libraries.geo.mapcore.api.model.z zVarI2 = com.google.android.libraries.navigation.internal.oj.j.i(f8);
            com.google.android.libraries.geo.mapcore.api.model.z zVarZ = com.google.android.libraries.geo.mapcore.api.model.z.z(rVar);
            if (f9 > 0.0f) {
                double dAtan2 = Math.atan2(fSin, fA);
                fSin = fA * ((float) (Math.sin(dAtan2) / Math.cos((((double) f9) * 0.017453292519943295d) + dAtan2)));
                fSqrt = ((float) Math.sqrt(((double) ((fA * fA) + (fSin * fSin))) - (((double) ((fA + fA) * fSin)) * Math.cos(((double) (f9 + 90.0f)) * 0.017453292519943295d)))) / fA;
            } else {
                fSqrt = 1.0f;
            }
            com.google.android.libraries.geo.mapcore.api.model.z.I(zVarI, (-(((float) d7) * f10)) * fSqrt, zVarI);
            com.google.android.libraries.geo.mapcore.api.model.z.I(zVarI2, -fSin, zVarI2);
            com.google.android.libraries.geo.mapcore.api.model.z.F(zVarZ.u(zVarI), zVarI2, zVar);
            aVar = new com.google.android.libraries.navigation.internal.ol.a(com.google.android.libraries.navigation.internal.aak.f.f(cameraPosition));
            aVar.e(zVar);
        } catch (Throwable th) {
            throw th;
        }
        return com.google.android.libraries.navigation.internal.aak.f.c(aVar.a());
    }

    public final synchronized double a() {
        return this.f7795l.h();
    }

    public final synchronized float b() {
        Float f7;
        try {
            f7 = this.f7796m;
        } catch (Throwable th) {
            throw th;
        }
        return f7 != null ? f7.floatValue() : this.f7795l.u().f30062k;
    }

    @NonNull
    public final synchronized CameraPosition c() {
        ac acVarN;
        acVarN = n();
        return z(f(), -acVarN.f7661a, -acVarN.f7662b);
    }

    @NonNull
    public final synchronized CameraPosition d(@NonNull CameraPosition cameraPosition, float f7, @NonNull ac acVar) {
        com.google.android.libraries.navigation.internal.oj.t tVar;
        double d7;
        double d8;
        CameraPosition cameraPositionBuild;
        tVar = new com.google.android.libraries.navigation.internal.oj.t(this.f7795l);
        double dQ = tVar.q();
        double dP = tVar.p();
        d7 = acVar.f7661a - (dQ / 2.0d);
        d8 = acVar.f7662b - (dP / 2.0d);
        CameraPosition cameraPositionY = y(tVar, cameraPosition, d7, d8);
        CameraPosition.Builder builder = CameraPosition.builder(cameraPositionY);
        builder.bearing(cameraPositionY.bearing + f7);
        cameraPositionBuild = builder.build();
        tVar.z(com.google.android.libraries.navigation.internal.aak.f.f(cameraPositionBuild));
        return y(tVar, cameraPositionBuild, -d7, -d8);
    }

    @NonNull
    public final synchronized CameraPosition e(@NonNull CameraPosition cameraPosition, float f7, @NonNull ac acVar, @NonNull c cVar) {
        com.google.android.libraries.navigation.internal.oj.t tVar;
        double dQ;
        double dP;
        CameraPosition cameraPositionBuild;
        com.google.android.libraries.navigation.internal.aad.s.k(cameraPosition, "startPosition");
        com.google.android.libraries.navigation.internal.aad.s.k(acVar, "focusPixel");
        com.google.android.libraries.navigation.internal.aad.s.k(cVar, "sanitizer");
        tVar = new com.google.android.libraries.navigation.internal.oj.t(this.f7795l);
        dQ = acVar.f7661a - (((double) tVar.q()) / 2.0d);
        dP = acVar.f7662b - (((double) tVar.p()) / 2.0d);
        float fA = cVar.a(cameraPosition.zoom + f7, cameraPosition.target, this);
        CameraPosition.Builder builder = CameraPosition.builder(y(tVar, cameraPosition, dQ, dP));
        builder.zoom(fA);
        cameraPositionBuild = builder.build();
        tVar.z(com.google.android.libraries.navigation.internal.aak.f.f(cameraPositionBuild));
        return y(tVar, cameraPositionBuild, -dQ, -dP);
    }

    @NonNull
    public final synchronized CameraPosition f() {
        return com.google.android.libraries.navigation.internal.aak.f.c(this.f7795l.u());
    }

    @NonNull
    public final synchronized CameraPosition g(@NonNull CameraPosition cameraPosition) {
        ac acVarN;
        acVarN = n();
        return z(cameraPosition, acVarN.f7661a, acVarN.f7662b);
    }

    @Nullable
    public final synchronized LatLng h(float f7, float f8, boolean z6) {
        float height;
        float f9;
        try {
            if (z6) {
                ac acVarO = o();
                f9 = (float) acVarO.f7661a;
                height = (float) acVarO.f7662b;
            } else {
                com.google.android.libraries.navigation.internal.aad.ak akVarK = k();
                float width = akVarK.getWidth();
                height = akVarK.getHeight() / 2.0f;
                f9 = width / 2.0f;
            }
            com.google.android.libraries.geo.mapcore.api.model.r rVarB = new gq(new com.google.android.libraries.navigation.internal.oj.t(this.f7795l)).b(new Point(Math.round(f9 + f7), Math.round(height + f8)));
            if (rVarB == null) {
                return null;
            }
            return com.google.android.libraries.navigation.internal.aak.f.d(rVarB);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Nullable
    public final synchronized com.google.android.libraries.navigation.internal.ol.e i() {
        return this.f7795l.u().f30065n;
    }

    @NonNull
    public final synchronized com.google.android.libraries.navigation.internal.aad.ak j(@Nullable com.google.android.libraries.navigation.internal.aad.ak akVar) {
        int i7;
        int height;
        az azVar;
        try {
            if (((com.google.android.libraries.navigation.internal.aad.v) akVar).f6121a <= 0 || ((com.google.android.libraries.navigation.internal.aad.v) akVar).f6122b <= 0) {
                akVar = k();
            }
            int width = akVar.getWidth();
            az azVar2 = this.f7790g;
            i7 = (width - azVar2.f7777b) - azVar2.f7779d;
            height = akVar.getHeight();
            azVar = this.f7790g;
        } catch (Throwable th) {
            throw th;
        }
        return new com.google.android.libraries.navigation.internal.aad.v(i7, (height - azVar.f7778c) - azVar.f7780e);
    }

    @NonNull
    public final synchronized com.google.android.libraries.navigation.internal.aad.ak k() {
        try {
            com.google.android.libraries.navigation.internal.oj.t tVar = this.f7795l;
            int iQ = tVar.q();
            int iP = tVar.p();
            if (iQ > 0 && iP > 0) {
                com.google.android.libraries.navigation.internal.aad.ak akVar = this.f7791h;
                if (akVar == null || ((com.google.android.libraries.navigation.internal.aad.v) akVar).f6121a != iQ || ((com.google.android.libraries.navigation.internal.aad.v) akVar).f6122b != iP) {
                    this.f7791h = new com.google.android.libraries.navigation.internal.aad.v(iQ, iP);
                }
                return this.f7791h;
            }
            return this.f7788e;
        } catch (Throwable th) {
            throw th;
        }
    }

    @NonNull
    public final synchronized dn l() {
        return m(k());
    }

    @NonNull
    public final synchronized dn m(com.google.android.libraries.navigation.internal.aad.ak akVar) {
        com.google.android.libraries.navigation.internal.oj.t tVar;
        com.google.android.libraries.geo.mapcore.api.model.r rVar;
        com.google.android.libraries.geo.mapcore.api.model.r rVar2;
        com.google.android.libraries.geo.mapcore.api.model.r rVar3;
        com.google.android.libraries.geo.mapcore.api.model.r rVar4;
        com.google.android.libraries.geo.mapcore.api.model.t tVar2;
        tVar = new com.google.android.libraries.navigation.internal.oj.t(this.f7795l);
        tVar.A(akVar.getWidth(), akVar.getHeight());
        float[] fArr = (float[]) f7785c.get();
        Arrays.fill(fArr, 0.0f);
        float f7 = this.f7790g.f7777b;
        int width = akVar.getWidth();
        az azVar = this.f7790g;
        com.google.android.libraries.geo.mapcore.api.model.l lVarH = com.google.android.libraries.navigation.internal.oj.j.h(tVar, f7, width - azVar.f7779d, azVar.f7778c, akVar.getHeight() - this.f7790g.f7780e, fArr);
        Object[] objArr = {this.f7795l.u()};
        if (lVarH == null) {
            throw new NullPointerException(String.format("Frustum is null at %s", objArr));
        }
        com.google.android.libraries.navigation.internal.aad.s.e(true, "Ground plane projection should have four vertices %s", 4);
        com.google.android.libraries.geo.mapcore.api.model.z[] zVarArr = (com.google.android.libraries.geo.mapcore.api.model.z[]) f7786d.get();
        Arrays.fill(zVarArr, (Object) null);
        zVarArr[0] = lVarH.j(0);
        zVarArr[1] = lVarH.j(1);
        zVarArr[2] = lVarH.j(2);
        zVarArr[3] = lVarH.j(3);
        com.google.android.libraries.geo.mapcore.api.model.bk bkVar = new com.google.android.libraries.geo.mapcore.api.model.bk(zVarArr);
        com.google.android.libraries.geo.mapcore.api.model.bj bjVar = new com.google.android.libraries.geo.mapcore.api.model.bj(com.google.android.libraries.geo.mapcore.api.model.h.a(bkVar.f3722a[0]), com.google.android.libraries.geo.mapcore.api.model.h.a(bkVar.f3722a[1]), com.google.android.libraries.geo.mapcore.api.model.h.a(bkVar.f3722a[3]), com.google.android.libraries.geo.mapcore.api.model.h.a(bkVar.f3722a[2]), com.google.android.libraries.geo.mapcore.api.model.h.b(bkVar.f3724c));
        rVar = bjVar.f3717a;
        rVar2 = bjVar.f3718b;
        rVar3 = bjVar.f3719c;
        rVar4 = bjVar.f3720d;
        tVar2 = bjVar.f3721e;
        return new dn(new gq(tVar), new VisibleRegion(com.google.android.libraries.navigation.internal.aak.f.d(rVar), com.google.android.libraries.navigation.internal.aak.f.d(rVar2), com.google.android.libraries.navigation.internal.aak.f.d(rVar3), com.google.android.libraries.navigation.internal.aak.f.d(rVar4), new LatLngBounds(com.google.android.libraries.navigation.internal.aak.f.d(tVar2.f3771a), com.google.android.libraries.navigation.internal.aak.f.d(tVar2.f3772b))));
    }

    @NonNull
    public final synchronized ac n() {
        try {
            az azVar = this.f7790g;
            int i7 = azVar.f7777b - azVar.f7779d;
            double d7 = azVar.f7778c - azVar.f7780e;
            double d8 = ((double) i7) / 2.0d;
            double d9 = d7 / 2.0d;
            ac acVar = this.f7793j;
            if (acVar == null || acVar.f7661a != d8 || acVar.f7662b != d9) {
                this.f7793j = new ac(d8, d9);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f7793j;
    }

    @NonNull
    public final synchronized ac o() {
        try {
            com.google.android.libraries.navigation.internal.aad.ak akVarK = k();
            double d7 = this.f7790g.f7777b;
            int width = akVarK.getWidth();
            az azVar = this.f7790g;
            int i7 = (width - azVar.f7777b) - azVar.f7779d;
            double d8 = azVar.f7778c;
            int height = akVarK.getHeight();
            az azVar2 = this.f7790g;
            double d9 = d7 + (((double) i7) / 2.0d);
            double d10 = d8 + (((double) ((height - azVar2.f7778c) - azVar2.f7780e)) / 2.0d);
            ac acVar = this.f7792i;
            if (acVar == null || acVar.f7661a != d9 || acVar.f7662b != d10) {
                this.f7792i = new ac(d9, d10);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f7792i;
    }

    @NonNull
    public final synchronized az p() {
        return this.f7790g;
    }

    public final synchronized void q(@NonNull be beVar) {
        synchronized (beVar) {
            com.google.android.libraries.navigation.internal.aad.s.k(beVar, "other");
            com.google.android.libraries.navigation.internal.aad.ak akVarK = beVar.k();
            w(akVarK.getWidth(), akVarK.getHeight());
            u(beVar.f(), beVar.i());
        }
    }

    public final synchronized void r(@NonNull az azVar) {
        com.google.android.libraries.navigation.internal.aad.s.k(azVar, "Cannot set null WindowPadding.");
        if (com.google.android.libraries.navigation.internal.aad.r.a(this.f7790g, azVar)) {
            return;
        }
        this.f7790g = azVar;
    }

    public final synchronized void s() {
        this.f7794k = true;
    }

    public final synchronized void t(@NonNull CameraPosition cameraPosition) {
        this.f7795l.z(com.google.android.libraries.navigation.internal.aak.f.f(cameraPosition));
    }

    public final synchronized void u(@NonNull CameraPosition cameraPosition, @Nullable com.google.android.libraries.navigation.internal.ol.e eVar) {
        this.f7795l.z(com.google.android.libraries.navigation.internal.aak.f.g(cameraPosition, eVar));
    }

    public final synchronized void v(Float f7) {
        this.f7796m = f7;
    }

    public final synchronized void w(int i7, int i8) {
        this.f7795l.A(i7, i8);
    }

    public final synchronized boolean x() {
        return this.f7794k;
    }
}
