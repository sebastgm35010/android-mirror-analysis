package com.google.android.libraries.navigation.internal.aak;

import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes4.dex */
final class cm implements com.google.android.libraries.navigation.internal.aal.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LatLng f7380a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ double f7381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ double f7382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ co f7383d;

    public cm(co coVar, double d7, double d8) {
        this.f7381b = d7;
        this.f7382c = d8;
        this.f7383d = coVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.bf
    public final void a(com.google.android.libraries.navigation.internal.aal.aw awVar) {
        this.f7380a = co.e(awVar, this.f7381b, this.f7382c);
    }
}
