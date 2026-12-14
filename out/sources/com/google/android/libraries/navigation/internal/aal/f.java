package com.google.android.libraries.navigation.internal.aal;

import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: classes4.dex */
final class f implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    CameraPosition f7828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ LatLngBounds f7829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f7830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f7831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ u f7832e;

    public f(u uVar, LatLngBounds latLngBounds, int i7, int i8) {
        this.f7829b = latLngBounds;
        this.f7830c = i7;
        this.f7831d = i8;
        this.f7832e = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.bf
    public final void a(aw awVar) {
        this.f7828a = new CameraPosition(this.f7832e.f7876d.c(this.f7829b).a(), (float) this.f7832e.f7876d.b(this.f7829b, this.f7830c, this.f7831d, awVar.b()), 0.0f, 0.0f);
    }
}
