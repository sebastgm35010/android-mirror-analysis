package com.google.android.libraries.navigation.internal.aal;

import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes4.dex */
public final class af implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f7678a = "af";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f7679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f7680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f7681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f7682e;

    public af(float f7, float f8) {
        synchronized (this) {
            this.f7679b = f7 * (-0.001f);
            this.f7680c = f8 * (-0.001f);
            this.f7681d = 0L;
            this.f7682e = false;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final int a() {
        return 1;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final synchronized CameraPosition c(be beVar, long j7) {
        if (i()) {
            return null;
        }
        if (!this.f7682e) {
            this.f7681d = j7;
            this.f7682e = true;
            return null;
        }
        long j8 = j7 - this.f7681d;
        this.f7681d = j7;
        float fExp = (float) Math.exp((-j8) * 0.006f);
        float f7 = this.f7679b;
        float f8 = (1.0f - fExp) / 0.006f;
        float f9 = this.f7680c;
        this.f7679b = f7 * fExp;
        this.f7680c = f9 * fExp;
        CameraPosition cameraPositionF = beVar.f();
        LatLng latLngH = beVar.h(f7 * f8, f8 * f9, false);
        if (latLngH != null) {
            CameraPosition.Builder builder = CameraPosition.builder(cameraPositionF);
            builder.target(latLngH);
            return builder.build();
        }
        if (com.google.android.libraries.navigation.internal.aad.p.f(f7678a, 3)) {
            String.valueOf(beVar);
        }
        this.f7679b = 0.0f;
        this.f7680c = 0.0f;
        return null;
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
        return Math.abs(this.f7679b) < 0.15f && Math.abs(this.f7680c) < 0.15f;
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
        return com.google.android.libraries.navigation.internal.aad.aj.f(this).b("velocityX", this.f7679b).b("velocityY", this.f7680c).c("animationReason", 1).toString();
    }
}
