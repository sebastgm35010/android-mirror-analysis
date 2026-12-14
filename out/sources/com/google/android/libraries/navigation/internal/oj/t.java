package com.google.android.libraries.navigation.internal.oj;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends com.google.android.libraries.geo.mapcore.renderer.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f30015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f30016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f30017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ol.j f30018e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final o f30019k;

    public t(t tVar) {
        super(tVar);
        this.f30015b = tVar.f30015b;
        this.f30019k = new o();
        this.f30014a = tVar.f30014a;
        this.f30018e = tVar.f30018e;
        this.f30016c = tVar.f30016c;
    }

    public final o a() {
        x();
        return this.f30019k;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006f  */
    @Override // com.google.android.libraries.geo.mapcore.renderer.w
    public final void b(int i7, int i8) {
        Runnable runnable;
        n nVar;
        com.google.android.libraries.navigation.internal.ol.d dVar;
        boolean z6;
        com.google.android.libraries.geo.mapcore.renderer.x xVar = (com.google.android.libraries.geo.mapcore.renderer.x) this.f5171g.get();
        if (xVar.f5176b != i7 || xVar.f5177c != i8) {
            A(i7, i8);
        }
        x();
        a aVar = this.f30017d;
        if (aVar != null) {
            d(aVar.b());
            this.f30018e = aVar.a();
        }
        o oVar = this.f30019k;
        n nVar2 = oVar.f29964b;
        oVar.f29964b = oVar.f29965c;
        oVar.f29965c = nVar2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        nVar2.f29957a = u();
        nVar2.f29958b = q();
        nVar2.f29959c = p();
        nVar2.f29960d = v();
        nVar2.f29961e = this.f30014a;
        nVar2.f29962f = jElapsedRealtime;
        n nVar3 = oVar.f29964b;
        com.google.android.libraries.navigation.internal.ol.d dVar2 = nVar3.f29957a;
        if (dVar2 == null || (dVar = (nVar = oVar.f29965c).f29957a) == null) {
            oVar.f29971i = false;
        } else {
            if (nVar3.f29958b != nVar.f29958b || nVar3.f29959c != nVar.f29959c || dVar2.f30063l >= 0.001f || dVar.f30063l >= 0.001f || Math.abs(dVar2.f30062k - dVar.f30062k) >= 0.001f || Math.abs(dVar2.f30064m - dVar.f30064m) >= 0.001f) {
                z6 = false;
            } else {
                com.google.android.libraries.navigation.internal.ol.e eVar = dVar2.f30065n;
                com.google.android.libraries.navigation.internal.ol.e eVar2 = dVar.f30065n;
                if (Math.abs(eVar.f30069b - eVar2.f30069b) >= 1.0E-4f || Math.abs(eVar.f30070c - eVar2.f30070c) >= 1.0E-4f) {
                    z6 = false;
                } else {
                    z6 = true;
                }
            }
            oVar.f29971i = z6;
            boolean zM = j.m(this, dVar2.f30061j, oVar.f29963a);
            float[] fArr = oVar.f29963a;
            float f7 = fArr[0];
            float f8 = fArr[1];
            boolean zM2 = j.m(this, oVar.f29965c.f29957a.f30061j, fArr);
            float[] fArr2 = oVar.f29963a;
            float f9 = fArr2[0];
            float f10 = fArr2[1];
            oVar.f29966d = f9 - f7;
            oVar.f29967e = f10 - f8;
            n nVar4 = oVar.f29965c;
            float f11 = nVar4.f29957a.f30062k;
            n nVar5 = oVar.f29964b;
            float f12 = f11 - nVar5.f29957a.f30062k;
            long j7 = nVar4.f29962f - nVar5.f29962f;
            if (!zM || !zM2 || nVar4.f29961e == 0 || nVar5.f29961e == 0 || j7 <= 0) {
                oVar.f29970h = 0.0f;
                oVar.f29969g = 0.0f;
                oVar.f29968f = 0.0f;
            } else {
                float millis = TimeUnit.SECONDS.toMillis(1L) / j7;
                float f13 = oVar.f29966d * millis;
                float f14 = oVar.f29967e * millis;
                oVar.f29968f = o.a(f13, oVar.f29968f);
                oVar.f29969g = o.a(f14, oVar.f29969g);
                oVar.f29970h = o.a(f12 * millis, oVar.f29970h);
            }
        }
        com.google.android.libraries.geo.mapcore.renderer.x xVar2 = (com.google.android.libraries.geo.mapcore.renderer.x) this.f5171g.get();
        this.f5171g.set(com.google.android.libraries.geo.mapcore.renderer.w.w(xVar2.f5175a, i7, i8, xVar2.f5178d, xVar2.f5179e, xVar2.f5180f, xVar2.f5181g));
        if ((this.f30014a & 4) == 0 || (runnable = this.f5172h) == null) {
            return;
        }
        runnable.run();
    }

    public final void c(float[] fArr) {
        x();
        o oVar = this.f30019k;
        fArr[0] = oVar.f29968f;
        fArr[1] = oVar.f29969g;
        fArr[2] = oVar.f29970h;
    }

    public final void d(int i7) {
        if (this.f30014a == i7) {
            return;
        }
        this.f30014a = i7;
        Runnable runnable = this.f5172h;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void e() {
        Runnable runnable = this.f5172h;
        if (runnable != null) {
            runnable.run();
        } else {
            d(6);
        }
    }

    public final boolean f() {
        return (this.f30014a & 2) != 0;
    }

    public t(com.google.android.libraries.navigation.internal.ol.d dVar, int i7, int i8, float f7) {
        this(dVar, i7, i8, f7, null, new m(null, 65.0f), null);
    }

    public t(com.google.android.libraries.navigation.internal.ol.d dVar, int i7, int i8, float f7, Runnable runnable, m mVar, k kVar) {
        super(dVar, i7, i8, f7, runnable);
        this.f30019k = new o();
        this.f30016c = mVar;
        this.f30015b = kVar;
    }
}
