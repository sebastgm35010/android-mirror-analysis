package com.google.android.libraries.navigation.internal.oj;

import android.animation.TypeEvaluator;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class s implements TypeEvaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f30004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final aa f30005b = new aa();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ab f30006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f30007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ol.d f30009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ol.d f30010g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f30011h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f30012i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f30013j;

    public s(ab abVar, t tVar) {
        this.f30006c = abVar;
        ar.q(tVar);
        this.f30004a = tVar;
        this.f30007d = tVar.h();
        this.f30008e = tVar.p();
    }

    final float a(float f7) {
        float fL = this.f30008e / this.f30004a.l();
        com.google.android.libraries.navigation.internal.ol.d dVar = this.f30009f;
        ar.q(dVar);
        return (float) com.google.android.libraries.geo.mapcore.api.model.p.b(f7, dVar.f30060i.f3765a, this.f30007d, (int) fL);
    }

    @Override // android.animation.TypeEvaluator
    public final /* bridge */ /* synthetic */ Object evaluate(float f7, Object obj, Object obj2) {
        float fPow = 0.0f;
        if (f7 <= 0.0f) {
            com.google.android.libraries.navigation.internal.ol.d dVar = this.f30009f;
            ar.q(dVar);
            return Float.valueOf(dVar.f30062k);
        }
        if (f7 >= 1.0f) {
            com.google.android.libraries.navigation.internal.ol.d dVar2 = this.f30010g;
            ar.q(dVar2);
            return Float.valueOf(dVar2.f30062k);
        }
        ab abVar = this.f30006c;
        float f8 = abVar.f29913c;
        if (f8 != 0.0f) {
            float f9 = abVar.f29911a;
            fPow = (float) (1.0d - (Math.pow(f9 + ((abVar.f29912b - f9) * f7), 2.0d) / ((double) f8)));
        }
        float f10 = this.f30013j + (this.f30012i * fPow);
        float fL = this.f30008e / this.f30004a.l();
        com.google.android.libraries.navigation.internal.ol.d dVar3 = this.f30009f;
        ar.q(dVar3);
        double d7 = dVar3.f30060i.f3765a;
        double d8 = this.f30007d;
        if (d7 < -90.0d || d7 > 90.0d) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.geo.mapcore.api.model.p.f3760a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(783)).s("invalid latitude %s", Double.valueOf(d7));
        }
        double d9 = f10;
        return Float.valueOf((float) Math.max(0.0d, Math.log((((1.0d / Math.tan(Math.toRadians(d8) / 2.0d)) * (((double) ((int) fL)) / 2.0d)) * 6.283185307179586d) / ((d9 / (Math.cos(Math.toRadians(d7)) * 6371010.0d)) * 256.0d)) / com.google.android.libraries.geo.mapcore.api.model.p.f3761b));
    }
}
