package com.google.android.libraries.navigation.internal.nu;

import com.google.android.libraries.geo.mapcore.api.model.bg;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final h f29514f = h.WORLD;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.z f29515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bg f29516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f29517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f29518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.z f29519e;

    public i() {
        com.google.android.libraries.geo.mapcore.api.model.z zVar = new com.google.android.libraries.geo.mapcore.api.model.z();
        h hVar = f29514f;
        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = new com.google.android.libraries.geo.mapcore.api.model.z();
        bg bgVar = new bg(1.0f, 1.0f);
        this.f29516b = bgVar;
        this.f29515a = new com.google.android.libraries.geo.mapcore.api.model.z(zVar);
        bgVar.p(1.0f, 1.0f);
        this.f29517c = hVar;
        this.f29518d = 0.0f;
        this.f29519e = new com.google.android.libraries.geo.mapcore.api.model.z(zVar2);
    }

    public final void a(i iVar) {
        this.f29515a.U(iVar.f29515a);
        this.f29516b.q(iVar.f29516b);
        this.f29517c = iVar.f29517c;
        this.f29518d = iVar.f29518d;
        this.f29519e.U(iVar.f29519e);
    }

    public final void b(com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        this.f29515a.U(zVar);
    }

    public final void c(float f7, com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        this.f29518d = f7;
        this.f29519e.U(zVar);
    }

    public final void d(float f7, h hVar) {
        this.f29516b.p(f7, f7);
        this.f29517c = hVar;
    }

    public final void e(double d7, double d8) {
        float f7 = (float) (d7 * com.google.android.libraries.geo.mapcore.api.model.z.f(d8));
        this.f29516b.p(f7, f7);
        this.f29517c = h.WORLD;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f29515a.equals(iVar.f29515a) && this.f29516b.equals(iVar.f29516b) && this.f29517c.equals(iVar.f29517c) && Float.compare(this.f29518d, iVar.f29518d) == 0 && this.f29519e.equals(iVar.f29519e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f29515a, this.f29516b, this.f29517c, Float.valueOf(this.f29518d), this.f29519e});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("position", this.f29515a);
        akVarB.g("scale", this.f29516b);
        akVarB.g("scaleType", this.f29517c);
        com.google.android.libraries.navigation.internal.ya.ak akVarB2 = akVarB.b("rotationDegrees", this.f29518d);
        akVarB2.g("rotationOrigin", this.f29519e);
        return akVarB2.toString();
    }
}
