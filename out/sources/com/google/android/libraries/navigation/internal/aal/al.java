package com.google.android.libraries.navigation.internal.aal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.navigation.internal.aaf.bt;

/* JADX INFO: loaded from: classes4.dex */
public final class al implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bt f7710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aaf.ac f7711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ol.d f7712c;

    public al(com.google.android.libraries.navigation.internal.aaf.ac acVar, bt btVar) {
        this.f7710a = btVar;
        this.f7711b = acVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final int a() {
        return 4;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final CameraPosition c(@NonNull be beVar, long j7) {
        CameraPosition cameraPositionC = this.f7711b.c();
        com.google.android.libraries.navigation.internal.ol.a aVar = new com.google.android.libraries.navigation.internal.ol.a();
        float f7 = cameraPositionC.bearing;
        aVar.f30043e = f7;
        aVar.f30042d = f7;
        aVar.f30041c = cameraPositionC.zoom;
        LatLng latLng = cameraPositionC.target;
        aVar.d(new com.google.android.libraries.geo.mapcore.api.model.r(latLng.latitude, latLng.longitude));
        this.f7712c = this.f7710a.b(j7, aVar);
        CameraPosition.Builder builder = CameraPosition.builder();
        builder.bearing(this.f7712c.f30064m);
        builder.tilt(this.f7712c.f30063l);
        builder.zoom(this.f7712c.f30062k);
        com.google.android.libraries.geo.mapcore.api.model.r rVar = this.f7712c.f30060i;
        builder.target(new LatLng(rVar.f3765a, rVar.f3766b));
        return builder.build();
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final CameraPosition d() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final com.google.android.libraries.navigation.internal.ol.e e() {
        return this.f7712c.f30065n;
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
    public final boolean i() {
        return this.f7710a.i() == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final boolean j() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final boolean k(@NonNull CameraPosition cameraPosition, @NonNull be beVar) {
        return true;
    }
}
