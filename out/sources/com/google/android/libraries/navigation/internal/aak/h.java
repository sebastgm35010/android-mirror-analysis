package com.google.android.libraries.navigation.internal.aak;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.LatLng;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    com.google.android.libraries.navigation.internal.aaf.as f7533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    LatLng f7534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    Float f7535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    Float f7536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    Boolean f7537e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    Float f7538f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    Boolean f7539g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f7540h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f7541i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.nu.an f7542j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f7543k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f7544l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.nu.ap f7545m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.nu.y f7546n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.nw.h f7547o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.nu.j f7548p;

    public h(int i7, int i8, @NonNull com.google.android.libraries.navigation.internal.nu.ap apVar, @NonNull com.google.android.libraries.navigation.internal.nu.y yVar, @NonNull com.google.android.libraries.navigation.internal.nw.h hVar) {
        this.f7540h = i7;
        this.f7541i = i8;
        this.f7545m = apVar;
        com.google.android.libraries.navigation.internal.aad.s.k(yVar, "phoenixGoogleMap");
        this.f7546n = yVar;
        com.google.android.libraries.navigation.internal.aad.s.k(hVar, "clientRenderOpFactory");
        this.f7547o = hVar;
        this.f7544l = true;
        this.f7543k = true;
        this.f7548p = null;
        this.f7533a = null;
        this.f7534b = null;
        this.f7535c = null;
        this.f7536d = null;
        this.f7537e = null;
        this.f7538f = null;
        this.f7539g = null;
    }

    private final com.google.android.libraries.navigation.internal.nu.an j() {
        if (this.f7543k) {
            if (this.f7542j != null) {
                this.f7546n.e().k(this.f7542j);
            }
            this.f7542j = this.f7546n.e().n(this.f7533a.f6259b, f.f7530a.b(this.f7538f.floatValue()));
            this.f7543k = false;
        }
        return this.f7542j;
    }

    private final void k() {
        if (this.f7548p == null) {
            this.f7544l = true;
        } else if (this.f7539g.booleanValue()) {
            this.f7548p.o(this.f7545m);
        } else {
            this.f7548p.k();
        }
    }

    private final void l() {
        com.google.android.libraries.navigation.internal.nu.j jVar = this.f7548p;
        if (jVar == null) {
            this.f7544l = true;
            return;
        }
        com.google.android.libraries.navigation.internal.nu.i iVarC = jVar.c();
        float fFloatValue = this.f7535c.floatValue();
        com.google.android.libraries.geo.mapcore.api.model.r rVarE = f.e(this.f7534b);
        iVarC.f29518d = fFloatValue;
        iVarC.f29519e.U(com.google.android.libraries.geo.mapcore.api.model.z.z(rVarE));
        LatLng latLng = this.f7534b;
        iVarC.b(com.google.android.libraries.geo.mapcore.api.model.z.A(latLng.latitude, latLng.longitude));
        float fFloatValue2 = this.f7536d.floatValue() / this.f7533a.c().floatValue();
        Bitmap bitmap = this.f7533a.f6259b;
        iVarC.f29516b.p(bitmap.getWidth() * fFloatValue2, bitmap.getHeight() * fFloatValue2);
        iVarC.f29517c = com.google.android.libraries.navigation.internal.nu.h.PIXEL;
        this.f7548p.d(iVarC);
        this.f7548p.a(true != this.f7537e.booleanValue() ? 0.0f : 1.0f);
    }

    @Nullable
    public final com.google.android.libraries.navigation.internal.nu.j a() {
        com.google.android.libraries.navigation.internal.nu.j jVar;
        if (this.f7544l) {
            this.f7548p = null;
            com.google.android.libraries.navigation.internal.aaf.as asVar = this.f7533a;
            if (asVar != null && this.f7534b != null && this.f7535c != null && this.f7536d != null && this.f7537e != null && this.f7538f != null && this.f7539g != null) {
                if (asVar.a() != 3) {
                    this.f7544l = false;
                } else {
                    com.google.android.libraries.navigation.internal.nw.h hVar = this.f7547o;
                    LatLng latLng = this.f7534b;
                    this.f7548p = hVar.d(latLng.latitude, latLng.longitude, 4, 1.0f, true, j(), false, false, 1, this.f7540h, this.f7541i);
                    l();
                    k();
                    this.f7544l = false;
                }
            }
        } else if (this.f7543k && (jVar = this.f7548p) != null) {
            jVar.b(j());
        }
        return this.f7548p;
    }

    public final void b() {
        this.f7534b = null;
        this.f7535c = null;
        c();
    }

    public final void c() {
        this.f7548p = null;
        this.f7544l = false;
        if (this.f7542j != null) {
            this.f7546n.e().k(this.f7542j);
            this.f7542j = null;
            this.f7543k = true;
        }
    }

    public final void d(@NonNull com.google.android.libraries.navigation.internal.aaf.as asVar) {
        com.google.android.libraries.navigation.internal.aad.s.k(asVar, "capImpl");
        this.f7533a = asVar;
        this.f7544l = true;
        this.f7543k = true;
    }

    public final void e(boolean z6) {
        this.f7539g = Boolean.valueOf(z6);
        if (this.f7544l) {
            return;
        }
        k();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return com.google.android.libraries.navigation.internal.aad.r.a(this.f7533a, hVar.f7533a) && com.google.android.libraries.navigation.internal.aad.r.a(this.f7534b, hVar.f7534b) && com.google.android.libraries.navigation.internal.aad.r.a(this.f7535c, hVar.f7535c) && com.google.android.libraries.navigation.internal.aad.r.a(this.f7536d, hVar.f7536d) && com.google.android.libraries.navigation.internal.aad.r.a(this.f7538f, hVar.f7538f) && com.google.android.libraries.navigation.internal.aad.r.a(this.f7537e, hVar.f7537e) && com.google.android.libraries.navigation.internal.aad.r.a(Integer.valueOf(this.f7540h), Integer.valueOf(hVar.f7540h)) && com.google.android.libraries.navigation.internal.aad.r.a(Integer.valueOf(this.f7541i), Integer.valueOf(hVar.f7541i));
    }

    public final void f(@NonNull LatLng latLng, float f7) {
        com.google.android.libraries.navigation.internal.aad.s.k(latLng, "anchor");
        this.f7534b = latLng;
        com.google.android.libraries.navigation.internal.aad.s.i(f7, "rotation cannot be NaN");
        this.f7535c = Float.valueOf(f7);
        l();
    }

    public final void g(boolean z6) {
        this.f7537e = Boolean.valueOf(z6);
        l();
    }

    public final void h(float f7) {
        this.f7536d = Float.valueOf(f7);
        l();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7533a, this.f7534b, this.f7535c, this.f7536d, this.f7537e, this.f7538f, Integer.valueOf(this.f7540h), Integer.valueOf(this.f7541i)});
    }

    public final void i(float f7) {
        this.f7538f = Float.valueOf(f7);
        this.f7543k = true;
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.aad.aj ajVarF = com.google.android.libraries.navigation.internal.aad.aj.f(this);
        ajVarF.g("capImpl", this.f7533a);
        ajVarF.g("anchor", this.f7534b);
        ajVarF.g("rotationDegrees", this.f7535c);
        ajVarF.g("strokeWidthPx", this.f7536d);
        ajVarF.g("isVisible", this.f7537e);
        ajVarF.g("zIndex", this.f7538f);
        return ajVarF.c("zGrade", this.f7540h).c("zWithinGrade", this.f7541i).toString();
    }
}
