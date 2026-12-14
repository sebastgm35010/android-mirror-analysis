package com.google.android.libraries.navigation.internal.aal;

import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: classes4.dex */
final class i implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.aad.v f7840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f7841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ LatLngBounds f7842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f7843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ u f7844e;

    public i(u uVar, com.google.android.libraries.navigation.internal.aad.v vVar, int i7, LatLngBounds latLngBounds, int i8) {
        this.f7840a = vVar;
        this.f7841b = i7;
        this.f7842c = latLngBounds;
        this.f7843d = i8;
        this.f7844e = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.bf
    public final void a(aw awVar) {
        boolean z6 = true;
        com.google.android.libraries.navigation.internal.aad.t.b(!this.f7844e.f7877e, "Camera moved during a cancellation");
        com.google.android.libraries.navigation.internal.aad.v vVar = (com.google.android.libraries.navigation.internal.aad.v) awVar.f(this.f7840a);
        int i7 = vVar.f6122b;
        int i8 = this.f7841b;
        if (i8 >= i7 / 2 && i8 >= vVar.f6121a / 2) {
            z6 = false;
        }
        com.google.android.libraries.navigation.internal.aad.t.a(z6, "Additional camera padding must be less than half of the existing padded map view width or height: " + i8 + " vs " + vVar.f6121a + "x" + i7);
        u uVar = this.f7844e;
        uVar.C(awVar, "CAMERA_UPDATE_NEW_LATLNG_BOUNDS_WITH_DIMENSIONS", uVar.z(this.f7842c, vVar.f6121a, vVar.f6122b, this.f7841b), this.f7843d, 3);
    }
}
