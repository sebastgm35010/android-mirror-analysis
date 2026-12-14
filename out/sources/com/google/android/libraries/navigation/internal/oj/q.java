package com.google.android.libraries.navigation.internal.oj;

import android.animation.TimeInterpolator;
import android.view.animation.Interpolator;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Interpolator f29999a = com.google.android.libraries.navigation.internal.j.b.f26776a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final s f30000m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final r f30001n;

    public q(com.google.android.libraries.navigation.internal.my.a aVar, t tVar) {
        super(aVar);
        s sVar = new s(new ab(), tVar);
        this.f30000m = sVar;
        this.f30001n = new r(f29999a, sVar.f30006c);
    }

    @Override // com.google.android.libraries.navigation.internal.oj.x, com.google.android.libraries.navigation.internal.ok.b
    public final boolean d() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.oj.x
    public final void f(TimeInterpolator timeInterpolator) {
        super.f(timeInterpolator);
        this.f30001n.f30002a = timeInterpolator;
        synchronized (this.f30033l) {
            this.f30028g.setInterpolator(this.f30001n);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.oj.x
    public final boolean m(com.google.android.libraries.navigation.internal.ol.d dVar, com.google.android.libraries.navigation.internal.ol.d dVar2) throws Throwable {
        synchronized (this.f30033l) {
            try {
                boolean zM = super.m(dVar, dVar2);
                f(f29999a);
                s sVar = this.f30000m;
                ar.q(dVar);
                ar.q(dVar2);
                m mVar = sVar.f30004a.f30016c;
                com.google.android.libraries.navigation.internal.ol.d dVarE = mVar.e(dVar);
                com.google.android.libraries.navigation.internal.ol.d dVarE2 = mVar.e(dVar2);
                sVar.f30009f = dVarE;
                sVar.f30010g = dVarE2;
                sVar.f30007d = sVar.f30004a.h();
                sVar.f30008e = sVar.f30004a.p();
                float fQ = sVar.f30004a.q();
                float f7 = dVarE.f30062k;
                float f8 = dVarE2.f30062k;
                float fMin = Math.min(f7, f8);
                float fMax = Math.max(f7, f8);
                float fA = sVar.a(f7);
                float fA2 = sVar.a(dVarE2.f30062k);
                sVar.f30013j = Math.min(fA, fA2);
                sVar.f30004a.h();
                float fL = sVar.f30004a.l();
                float fMax2 = Math.max(sVar.f30008e, fQ);
                ar.a(true);
                float f9 = fMax2 / (fL * 256.0f);
                com.google.android.libraries.geo.mapcore.api.model.z zVar = dVarE.f30061j;
                float f10 = f9 + f9;
                try {
                    float fH = zVar.h(dVarE2.f30061j.D(zVar)) / (1.0737418E9f / ((float) Math.pow(2.0d, fMin)));
                    z zVar2 = new z(fH, f10, fH > f10 ? com.google.android.libraries.navigation.internal.hp.l.b(fH) - com.google.android.libraries.navigation.internal.hp.l.b(f10) : 0.0f);
                    float fMin2 = Math.min(fMin, mVar.d(fMin - zVar2.f30038c, dVarE.f30061j));
                    float fA3 = sVar.a(fMin2);
                    sVar.f30012i = fA3 - sVar.f30013j;
                    ab abVar = sVar.f30006c;
                    float f11 = fA3 - fA;
                    float f12 = fA3 - fA2;
                    float f13 = f11 * 1.0E-6f;
                    ar.f(f13 >= 0.0f, "startValue of %s less than 0", Float.valueOf(f13));
                    float f14 = f12 * 1.0E-6f;
                    ar.f(f14 >= 0.0f, "endValue of %s less than 0", Float.valueOf(f14));
                    float fMax3 = Math.max(f13, f14);
                    if (fMax3 > 4.0f) {
                        f13 = (f13 * 4.0f) / fMax3;
                        f14 = (f14 * 4.0f) / fMax3;
                    }
                    abVar.f29911a = (float) (-Math.pow(f13, 0.5d));
                    abVar.f29912b = (float) Math.pow(f14, 0.5d);
                    abVar.f29913c = Math.max(f13, f14);
                    abVar.f29914d = abVar.a(1.0f);
                    sVar.f30011h = ((long) (Math.min(1.0f, ((zVar2.f30036a * 0.5f) / zVar2.f30037b) + (((fMax - fMin2) * 0.5f) / 4.0f)) * 1200.0f)) + 800;
                    p(this.f30000m.f30011h);
                    this.f30029h.setEvaluator(this.f30000m);
                    r(1, true);
                    r(2, true);
                    r(3, true);
                    r(4, true);
                    r(5, false);
                    return zM;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public final boolean n() {
        return super.s(1);
    }
}
