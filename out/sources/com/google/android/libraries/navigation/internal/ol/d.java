package com.google.android.libraries.navigation.internal.ol;

import com.google.android.libraries.geo.mapcore.api.model.q;
import com.google.android.libraries.geo.mapcore.api.model.r;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f30052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f30053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f30054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f30055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f30056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f30057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f30058g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f30059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r f30060i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z f30061j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f30062k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f30063l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f30064m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final e f30065n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public q f30066o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private q f30067p;

    static {
        a aVar = new a();
        aVar.e(new z(0, 0));
        aVar.f30041c = 20.0f;
        aVar.f30042d = 0.0f;
        aVar.f30043e = 0.0f;
        aVar.f30044f = e.f30068a;
        f30052a = aVar.a();
        b.b();
        f30053b = 5;
        f30054c = 1;
        f30055d = 2;
        f30056e = 4;
        f30057f = 8;
        f30058g = 16;
        f30059h = 31;
    }

    public d(r rVar, float f7, float f8, float f9, e eVar) {
        ar.r(rVar, "Null camera target");
        ar.r(eVar, "Null camera lookAhead");
        if (f8 <= 0.0f) {
            f8 = 0.0f;
        } else if (f8 > 90.0f) {
            f8 = 90.0f;
        }
        this.f30060i = rVar;
        this.f30061j = com.google.android.libraries.geo.mapcore.api.model.h.c(rVar);
        this.f30062k = Math.max(2.0f, Math.min(f7, 21.0f));
        this.f30063l = f8 + 0.0f;
        this.f30064m = (((double) f9) <= 0.0d ? (f9 % 360.0f) + 360.0f : f9) % 360.0f;
        this.f30065n = e.e(eVar);
    }

    public static final com.google.android.libraries.navigation.internal.nz.e b(d dVar) {
        com.google.android.libraries.navigation.internal.nz.d dVarF = com.google.android.libraries.navigation.internal.nz.e.f();
        dVarF.g(dVar.f30060i);
        dVarF.i(dVar.f30062k);
        dVarF.h(dVar.f30063l);
        dVarF.e(dVar.f30064m);
        e eVar = dVar.f30065n;
        dVarF.f(com.google.android.libraries.navigation.internal.nz.f.c(eVar.f30069b, eVar.f30070c));
        return dVarF.j();
    }

    public static final d c(com.google.android.libraries.navigation.internal.nz.e eVar) {
        a aVar = new a();
        com.google.android.libraries.navigation.internal.nz.b bVar = (com.google.android.libraries.navigation.internal.nz.b) eVar;
        aVar.d(bVar.f29701a);
        aVar.f30041c = bVar.f29705e;
        aVar.f30042d = bVar.f29703c;
        aVar.f30043e = bVar.f29702b;
        com.google.android.libraries.navigation.internal.nz.c cVar = (com.google.android.libraries.navigation.internal.nz.c) bVar.f29704d;
        aVar.f30044f = new e(cVar.f29706a, cVar.f29707b);
        return aVar.a();
    }

    public final q a() {
        q qVar;
        if (this.f30067p == null) {
            double d7 = (90.0d - ((double) this.f30064m)) * 0.017453292519943295d;
            float fCos = (float) Math.cos(d7);
            float fSin = (float) Math.sin(d7);
            float f7 = this.f30063l;
            if (f7 == 0.0f) {
                qVar = new q(Math.round(fCos * 65536.0f), Math.round(fSin * 65536.0f));
            } else {
                double d8 = ((double) f7) * 0.017453292519943295d;
                float fCos2 = (float) Math.cos(d8);
                qVar = new q(Math.round(fCos * fCos2 * 65536.0f), Math.round(fSin * fCos2 * 65536.0f), Math.round(((float) Math.sin(d8)) * 65536.0f));
            }
            this.f30067p = qVar;
        }
        return this.f30067p;
    }

    public final Object d(int i7) {
        float f7;
        if (i7 == 0) {
            throw null;
        }
        int i8 = i7 - 1;
        if (i8 == 0) {
            return this.f30061j;
        }
        if (i8 == 1) {
            f7 = this.f30062k;
        } else if (i8 == 2) {
            f7 = this.f30063l;
        } else {
            if (i8 != 3) {
                return this.f30065n;
            }
            f7 = this.f30064m;
        }
        return Float.valueOf(f7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f30060i.equals(dVar.f30060i) && Float.floatToIntBits(this.f30062k) == Float.floatToIntBits(dVar.f30062k) && Float.floatToIntBits(this.f30063l) == Float.floatToIntBits(dVar.f30063l) && Float.floatToIntBits(this.f30064m) == Float.floatToIntBits(dVar.f30064m) && this.f30065n.equals(dVar.f30065n);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f30060i, Float.valueOf(this.f30062k), Float.valueOf(this.f30063l), Float.valueOf(this.f30064m), this.f30065n});
    }

    public final String toString() {
        ak akVarB = al.b(this);
        akVarB.g("target", this.f30060i);
        ak akVarB2 = akVarB.b("zoom", this.f30062k).b("tilt", this.f30063l).b("bearing", this.f30064m);
        akVarB2.g("lookAhead", this.f30065n);
        return akVarB2.toString();
    }
}
