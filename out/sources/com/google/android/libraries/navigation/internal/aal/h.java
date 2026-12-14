package com.google.android.libraries.navigation.internal.aal;

import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: classes4.dex */
final class h implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.aad.ak f7835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f7836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ LatLngBounds f7837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f7838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ u f7839e;

    public h(u uVar, com.google.android.libraries.navigation.internal.aad.ak akVar, int i7, LatLngBounds latLngBounds, int i8) {
        this.f7835a = akVar;
        this.f7836b = i7;
        this.f7837c = latLngBounds;
        this.f7838d = i8;
        this.f7839e = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.bf
    public final void a(aw awVar) {
        boolean z6 = true;
        com.google.android.libraries.navigation.internal.aad.t.b(!this.f7839e.f7877e, "Camera moved during a cancellation");
        com.google.android.libraries.navigation.internal.aad.v vVar = (com.google.android.libraries.navigation.internal.aad.v) awVar.f(this.f7835a);
        int i7 = vVar.f6122b;
        int i8 = this.f7836b;
        if (i8 >= i7 / 2 && i8 >= vVar.f6121a / 2) {
            z6 = false;
        }
        com.google.android.libraries.navigation.internal.aad.t.a(z6, "Additional padding must be less than half the existing padded map view width or height: " + i8 + " vs " + vVar.f6121a + "x" + i7);
        u uVar = this.f7839e;
        uVar.C(awVar, "CAMERA_UPDATE_NEW_LATLNG_BOUNDS", uVar.z(this.f7837c, vVar.f6121a, vVar.f6122b, this.f7836b), this.f7838d, 3);
    }
}
