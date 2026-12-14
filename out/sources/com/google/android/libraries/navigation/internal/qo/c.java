package com.google.android.libraries.navigation.internal.qo;

import com.google.android.libraries.geo.mapcore.api.model.bg;
import com.google.android.libraries.geo.mapcore.api.model.q;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.nz.e;
import com.google.android.libraries.navigation.internal.oj.j;
import com.google.android.libraries.navigation.internal.oj.t;
import com.google.android.libraries.navigation.internal.ol.d;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f33801a;

    public c(e eVar, int i7, int i8, float f7) {
        this.f33801a = new t(d.c(eVar), i7, i8, f7);
    }

    public final float a() {
        return this.f33801a.h();
    }

    public final float b() {
        return this.f33801a.l();
    }

    public final int c() {
        return this.f33801a.p();
    }

    public final int d() {
        return this.f33801a.q();
    }

    public final q e(float f7, float f8) {
        z zVarJ = j.j(this.f33801a, f7, f8, new float[8]);
        if (zVarJ != null) {
            return new q(zVarJ);
        }
        return null;
    }

    public final bg f(z zVar) {
        float[] fArr = new float[8];
        if (j.m(this.f33801a, zVar, fArr)) {
            return new bg(fArr[0], fArr[1]);
        }
        return null;
    }

    public final e g() {
        return d.b(this.f33801a.u());
    }

    public final c h(e eVar) {
        return new c(this.f33801a, eVar);
    }

    public c(t tVar) {
        this.f33801a = new t(tVar);
    }

    private c(t tVar, e eVar) {
        t tVar2 = new t(tVar);
        this.f33801a = tVar2;
        tVar2.z(d.c(eVar));
    }
}
