package com.google.android.libraries.navigation.internal.aal;

import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes4.dex */
public final class au implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f7756a = "au";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f7757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f7759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f7760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f7761f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f7762g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f7763h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f7764i;

    public au(c cVar) {
        synchronized (this) {
            this.f7757b = cVar;
            this.f7758c = false;
            this.f7759d = 0.0f;
            this.f7760e = 0.0f;
            this.f7761f = 0.0f;
            this.f7762g = 0.0f;
            this.f7763h = 0.0f;
            this.f7764i = 0.0f;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final int a() {
        return 1;
    }

    public final synchronized void b(float f7, float f8, float f9, float f10, float f11, float f12) {
        this.f7759d += f7;
        this.f7760e += f8;
        this.f7761f += f11;
        this.f7762g += f12;
        if (f7 != 0.0f || f8 != 0.0f) {
            this.f7763h = f9;
            this.f7764i = f10;
        }
        this.f7758c = true;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final synchronized CameraPosition c(be beVar, long j7) {
        try {
            CameraPosition cameraPositionF = beVar.f();
            float f7 = this.f7763h;
            float f8 = this.f7764i;
            float f9 = this.f7761f;
            float f10 = this.f7762g;
            com.google.android.libraries.navigation.internal.aeo.d.t();
            float f11 = this.f7759d;
            float f12 = f11 * f11;
            float fMax = f11 < 0.0f ? Math.max(f11, f12 * f11 * 100.0f) : Math.min(f11, f12 * f11 * 100.0f);
            float f13 = this.f7760e;
            float f14 = f13 * f13;
            float fMax2 = f13 < 0.0f ? Math.max(f13, f14 * (-0.1f)) : Math.min(f13, f14 * 0.1f);
            this.f7759d = f11 - fMax;
            this.f7760e = f13 - fMax2;
            this.f7761f = 0.0f;
            this.f7762g = 0.0f;
            if (Math.abs(fMax) < 0.001d && Math.abs(fMax2) < 0.001d && f9 == 0.0f && f10 == 0.0f) {
                com.google.android.libraries.navigation.internal.aeo.d.t();
                this.f7758c = false;
                return null;
            }
            if (f9 != 0.0f || f10 != 0.0f) {
                LatLng latLngH = beVar.h(f9, f10, false);
                if (latLngH == null) {
                    com.google.android.libraries.navigation.internal.aad.p.f(f7756a, 3);
                }
                if (latLngH != null) {
                    CameraPosition.Builder builder = CameraPosition.builder(cameraPositionF);
                    builder.target(latLngH);
                    cameraPositionF = builder.build();
                }
            }
            if (fMax2 != 0.0f) {
                cameraPositionF = beVar.d(cameraPositionF, fMax2, new ac(f7, f8));
            }
            if (fMax != 0.0f) {
                return beVar.e(cameraPositionF, fMax, new ac(f7, f8), this.f7757b);
            }
            return cameraPositionF;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final CameraPosition d() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final /* synthetic */ com.google.android.libraries.navigation.internal.ol.e e() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final com.google.android.libraries.navigation.internal.aad.q f() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final void h(boolean z6) {
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final synchronized boolean i() {
        return !this.f7758c;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final boolean j() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final synchronized boolean k(CameraPosition cameraPosition, be beVar) {
        return true;
    }

    public final synchronized String toString() {
        return com.google.android.libraries.navigation.internal.aad.aj.f(this).e("isOngoing", this.f7758c).b("totalZoomBy", this.f7759d).b("totalRotateBy", this.f7760e).b("totalDeltaX", this.f7761f).b("totalDeltaY", this.f7762g).b("x", this.f7763h).b("y", this.f7764i).c("animationReason", 1).toString();
    }
}
